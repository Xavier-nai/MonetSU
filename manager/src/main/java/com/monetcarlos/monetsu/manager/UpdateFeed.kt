package com.monetcarlos.monetsu.manager

import org.json.JSONObject
import java.io.IOException
import java.net.HttpURLConnection
import java.net.URI

internal object UpdateFeed {
    const val REPO = "Xavier-nai/MonetSU"
    const val PROJECT = "https://github.com/$REPO"
    private const val RELEASES = "$PROJECT/releases"
    private const val LATEST_API = "https://api.github.com/repos/$REPO/releases/latest"
    private val tagPattern = Regex("v?([0-9]{1,6})\\.([0-9]{1,6})\\.([0-9]{1,6})(?:-([0-9]{1,6}))?")
    private val redirects = setOf(301, 302, 303, 307, 308)
    internal const val AUTO = "check_updates_automatically"
    internal const val DAY_MS = 24 * 60 * 60 * 1000L

    data class Release(val tag: String, val version: String, val notes: String, val newer: Boolean,
                       val asset: String? = null) {
        val pageUrl get() = "$RELEASES/tag/$tag"
        val apkUrl get() = "$RELEASES/download/$tag/" + (asset ?: "MonestSU-v$version-release.apk")
    }

    internal fun selectApk(version: String, names: List<String>): String? {
        val candidates = names.filter {
            it.matches(Regex("[A-Za-z0-9_+.~-]+[.]apk")) && !it.contains("debug", ignoreCase = true) &&
                !it.contains("compat", ignoreCase = true)
        }
        return candidates.firstOrNull { it == "MonestSU-v$version-release.apk" } ?: candidates.singleOrNull()
    }

    class MissingApk(val version: String) : IOException("Release $version does not have a public APK")

    fun check(installed: String): Release? {
        val info = try {
            checkApi(installed)
        } catch (error: IOException) {
            if (error is MissingApk) throw error
            checkPublic(installed)
        } ?: return null
        if (info.newer) verifyApk(info)
        return info
    }

    private fun checkApi(installed: String): Release? =
        request(URI.create(LATEST_API), "application/json", api = true) { connection, code ->
            if (code == 404) return@request null
            if (code != 200) throw IOException("Release API returned HTTP $code")
            val bytes = connection.inputStream.use { stream ->
                val output = java.io.ByteArrayOutputStream()
                val chunk = ByteArray(8192)
                var total = 0
                while (true) {
                    val read = stream.read(chunk)
                    if (read == -1) break
                    total += read
                    if (total > 256 * 1024) throw IOException("Release response exceeded the size limit")
                    output.write(chunk, 0, read)
                }
                output.toByteArray()
            }
            val release = JSONObject(bytes.toString(Charsets.UTF_8))
            if (release.optBoolean("draft") || release.optBoolean("prerelease")) return@request null
            val info = release(release.getString("tag_name"), installed, release.optString("body"))
                ?: throw IOException("Invalid release tag")
            if (!info.newer) return@request info
            val assets = release.optJSONArray("assets") ?: throw MissingApk(info.version)
            val names = (0 until assets.length()).mapNotNull { i ->
                assets.optJSONObject(i)?.takeIf { it.optString("state") == "uploaded" }?.optString("name")
            }
            info.copy(asset = selectApk(info.version, names) ?: throw MissingApk(info.version))
        }

    private fun checkPublic(installed: String): Release? {
        val address = URI.create("$RELEASES/latest")
        val tag = request(address, "text/html") { connection, code ->
            if (code == 404) return@request null
            val path = sameOriginRedirect(address, connection, code)
            val prefix = "/$REPO/releases/tag/"
            if (path == "/$REPO/releases") return@request null
            if (!path.startsWith(prefix)) throw IOException("Unexpected public release path")
            path.removePrefix(prefix)
        } ?: return null
        return release(tag, installed)
    }

    private fun verifyApk(info: Release) {
        val asset = URI.create(info.apkUrl)
        request(asset, "*/*", method = "HEAD") { connection, code ->
            if (code == 404) throw MissingApk(info.version)
            if (code == 200 && connection.contentType?.substringBefore(';') in
                setOf("application/vnd.android.package-archive", "application/octet-stream")
            ) return@request
            val download = redirectTarget(asset, connection, code)
            if (download.scheme != "https" || download.rawAuthority != "release-assets.githubusercontent.com" ||
                !download.rawPath.startsWith("/github-production-release-asset/") || download.rawFragment != null
            ) throw IOException("Unexpected GitHub attachment")
        }
    }

    private fun sameOriginRedirect(address: URI, connection: HttpURLConnection, code: Int): String {
        val target = redirectTarget(address, connection, code)
        if (target.scheme != "https" || target.rawAuthority != "github.com" ||
            target.rawQuery != null || target.rawFragment != null
        ) throw IOException("Unexpected update redirect")
        return target.rawPath
    }

    private fun redirectTarget(address: URI, connection: HttpURLConnection, code: Int): URI {
        if (code !in redirects) throw IOException("Unexpected release HTTP status $code")
        return address.resolve(connection.getHeaderField("Location") ?: throw IOException("Missing redirect"))
    }

    private fun <T> request(
        address: URI,
        accept: String,
        method: String = "GET",
        api: Boolean = false,
        read: (HttpURLConnection, Int) -> T,
    ): T {
        val prefs = MonetSUSettings.getPreferences()
        val cooldownKey = "bond_update_retry_until_${if (api) "api" else "public"}"
        val now = System.currentTimeMillis()
        if (now < prefs.getLong(cooldownKey, 0L)) throw IOException("Release endpoint is in its retry interval")

        val connection = address.toURL().openConnection() as HttpURLConnection
        return try {
            connection.connectTimeout = 7000
            connection.readTimeout = 8000
            connection.instanceFollowRedirects = false
            connection.requestMethod = method
            connection.setRequestProperty("Accept", accept)
            val code = connection.responseCode
            if (code == 403 || code == 429 || (code == 503 && connection.getHeaderField("Retry-After") != null)) {
                val receivedAt = System.currentTimeMillis()
                val retryAfter = connection.getHeaderField("Retry-After")?.trim()?.toLongOrNull()
                    ?.takeIf { it >= 0 && it < (Long.MAX_VALUE - receivedAt) / 1000L }
                    ?.let { receivedAt + it * 1000L }
                    ?: connection.getHeaderFieldDate("Retry-After", 0L)
                val resetAt = connection.getHeaderField("X-RateLimit-Reset")?.trim()?.toLongOrNull()
                    ?.takeIf { it in 1..Long.MAX_VALUE / 1000L }?.times(1000L) ?: 0L
                val retryAt = maxOf(receivedAt + 60_000L, retryAfter, resetAt)
                prefs.edit().putLong(cooldownKey, retryAt).apply()
                throw IOException("Release endpoint rate limited or unavailable (HTTP $code)")
            }
            read(connection, code)
        } finally {
            connection.disconnect()
        }
    }

    internal fun release(tag: String, installed: String, notes: String = ""): Release? {
        val latest = tagPattern.matchEntire(tag)?.groupValues?.drop(1) ?: return null
        val current = tagPattern.matchEntire(installed)?.groupValues?.drop(1) ?: throw IOException("Unexpected installed version")
        val newer = latest.zip(current).firstNotNullOfOrNull { (available, own) ->
            (available.toIntOrNull() ?: 0).compareTo(own.toIntOrNull() ?: 0).takeIf { it != 0 }
        }?.let { it > 0 } ?: false
        return Release(tag, tag.removePrefix("v"), notes.trim().take(1500), newer)
    }
}
