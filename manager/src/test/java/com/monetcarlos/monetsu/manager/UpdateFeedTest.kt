package com.monetcarlos.monetsu.manager

import org.junit.Assert.*
import org.junit.Test

class UpdateFeedTest {
    @Test fun onlyForkReleaseLinks() {
        val release = requireNotNull(UpdateFeed.release("v28.1.0", "28.0.0"))
        assertTrue(release.newer)
        assertEquals("https://github.com/Xavier-nai/MonetSU/releases/tag/v28.1.0", release.pageUrl)
        assertEquals("https://github.com/Xavier-nai/MonetSU/releases/download/v28.1.0/MonestSU-v28.1.0-release.apk", release.apkUrl)
        assertNull(UpdateFeed.release("../other", "28.0.0"))
        assertFalse(requireNotNull(UpdateFeed.release("v28.0.0", "28.0.0")).newer)
    }

    @Test fun numericRevisionIsPartOfTheVersionAndAssetName() {
        val release = requireNotNull(UpdateFeed.release("v38.0.0-2", "28.0.0"))
        assertTrue(release.newer)
        assertEquals("38.0.0-2", release.version)
        assertEquals("https://github.com/Xavier-nai/MonetSU/releases/download/v38.0.0-2/MonestSU-v38.0.0-2-release.apk", release.apkUrl)
        assertTrue(requireNotNull(UpdateFeed.release("38.0.0-2", "38.0.0")).newer)
        assertTrue(requireNotNull(UpdateFeed.release("v38.0.0-10", "38.0.0-2")).newer)
        assertTrue(requireNotNull(UpdateFeed.release("v38.0.1", "38.0.0-2")).newer)
        assertFalse(requireNotNull(UpdateFeed.release("v38.0.0-2", "38.0.0-2")).newer)
        assertFalse(requireNotNull(UpdateFeed.release("v38.0.0", "38.0.0-2")).newer)
        assertNull(UpdateFeed.release("v38.0.0-2/other", "38.0.0-2"))
        assertNull(UpdateFeed.release("v38.0.0-beta", "38.0.0-2"))
    }

    @Test fun selectOnlyUnambiguousApk() {
        val apk = "MonestSU-v28.1.0-release.apk"
        assertEquals(apk, UpdateFeed.selectApk("28.1.0", listOf("plugin.apk", apk)))
        assertEquals("bond.apk", UpdateFeed.selectApk("28.1.0", listOf("bond.apk", "app-debug.apk", "compat.apk")))
        assertNull(UpdateFeed.selectApk("28.1.0", listOf("a.apk", "b.apk")))
        assertNull(UpdateFeed.selectApk("28.1.0", listOf("https://example.com/app.apk", "../other.apk")))
    }
}
