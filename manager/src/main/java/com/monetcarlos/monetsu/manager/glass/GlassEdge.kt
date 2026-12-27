package com.monetcarlos.monetsu.manager.glass

import android.graphics.Bitmap
import android.graphics.BitmapShader
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.RuntimeShader
import android.graphics.Shader.TileMode
import android.os.Build
import android.util.LruCache
import androidx.annotation.RequiresApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.CacheDrawScope
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathOperation
import androidx.compose.ui.graphics.ShaderBrush
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.addOutline
import androidx.compose.ui.graphics.asAndroidPath
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.core.graphics.createBitmap
import com.kyant.shapes.Capsule
import kotlin.math.ceil

// Kesu 54:2273 and 54:2296 share a Fill + Shadow layer under Glass Effect.
internal fun glassShadow(light: Boolean) = Shadow(
    radius = 15.dp,
    offset = DpOffset(0.dp, 8.dp),
    color = Color.Black.copy(alpha = if (light) .02f else .04f)
)

private val reflectionColor = Color.White.copy(alpha = .25f)
internal val GlassCapsule = Capsule()
private val reflectionWidth = 1.5.dp

private object GlassReflection {
    private data class EdgeKey(val shape: Shape, val width: Int, val height: Int, val depthPx: Int)

    // Cache the unscaled outline. It moves with the Compose layer during a drag.
    private val edges = LruCache<EdgeKey, BitmapShader>(8)

    fun CacheDrawScope.edgeDepth(shape: Shape, depthPx: Int): BitmapShader {
        val key = EdgeKey(shape, size.width.toInt(), size.height.toInt(), depthPx)
        edges.get(key)?.let { return it }
        val outline = key.shape.createOutline(size, layoutDirection, this)
        val path = Path().apply { addOutline(outline) }.asAndroidPath()
        val bitmap = createBitmap(key.width, key.height, Bitmap.Config.ALPHA_8)
        val canvas = Canvas(bitmap)
        val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            blendMode = android.graphics.BlendMode.PLUS
        }
        // Each stroke extends one pixel farther inward. Additive coverage goes
        // from 255 on the outline to 0 at the inner limit of the reflection.
        for (i in 0 until key.depthPx) {
            paint.strokeWidth = 2f * i + 1f
            paint.alpha = (i + 1) * 255 / key.depthPx - i * 255 / key.depthPx
            canvas.drawPath(path, paint)
        }
        return BitmapShader(bitmap, TileMode.CLAMP, TileMode.CLAMP).also { edges.put(key, it) }
    }
}

// Directional white reflection at 90 degrees, with the original 3.5 falloff.
// The mask follows the actual continuous capsule, including its curved ends.
@RequiresApi(33)
internal fun Modifier.glassReflection(shape: Shape, opacity: () -> Float) = drawWithCache {
    if (size.minDimension < 1f) return@drawWithCache onDrawBehind {}
    val depthPx = ceil(reflectionWidth.toPx()).toInt()
    val mask = with(GlassReflection) { edgeDepth(shape, depthPx) }
    val shader = RuntimeShader(REFLECTION_MASK).apply {
        setInputShader("edge", mask)
        setFloatUniform("depthDp", depthPx / density)
        setFloatUniform("halfSize", size.width * .5f, size.height * .5f)
        setFloatUniform("strength", reflectionColor.alpha)
    }
    val brush = ShaderBrush(shader)
    onDrawBehind {
        val alpha = opacity().coerceIn(0f, 1f)
        if (alpha > 0f) drawRect(brush, alpha = alpha, blendMode = BlendMode.Plus)
    }
}

private const val REFLECTION_MASK = """
uniform shader edge;
uniform float2 halfSize;
uniform float depthDp;
uniform float strength;

half4 main(float2 coord) {
    float depth = (1.0 - edge.eval(coord).a) * depthDp;
    float mask = smoothstep(0.45, 0.72, depth) * (1.0 - smoothstep(0.80, 1.48, depth));
    float2 end = halfSize - min(halfSize.x, halfSize.y);
    float2 normal = max(abs(coord - halfSize) - end, 0.0);
    float vertical = normal.y / max(length(normal), 0.001);
    return half4(strength * pow(vertical, 3.5) * mask);
}
"""

internal enum class GlassFinish { Regular, Prominent, Pressed }

/**
 * Attach inside glassSurface, after the tint and before the label.
 * The backdrop clips to its capsule, so reserve the outer half dp for the rim.
 * All paths follow the same transform as the lens, including during drag.
 */
internal fun Modifier.glassEdge(
    light: Boolean,
    finish: GlassFinish = GlassFinish.Regular,
    shape: Shape = GlassCapsule,
    opacity: () -> Float = { 1f }
) = drawWithCache {
    val rim = .5.dp.toPx()
    if (size.minDimension <= 2.5.dp.toPx()) return@drawWithCache onDrawBehind {}
    val pressedLens = finish == GlassFinish.Pressed
    val prominent = finish == GlassFinish.Prominent

    fun capsule(inset: Float, dx: Float = 0f, dy: Float = 0f): Path {
        val bounds = Rect(Offset.Zero, size).deflate(inset).translate(Offset(dx, dy))
        // The switch thumbs keep their existing circular profile.
        if (pressedLens) {
            return Path().apply { addRoundRect(RoundRect(bounds, CornerRadius(bounds.minDimension / 2f))) }
        }
        val outline = shape.createOutline(bounds.size, layoutDirection, this@drawWithCache)
        return Path().apply {
            addOutline(outline)
            translate(bounds.topLeft)
        }
    }

    // Fill + Shadow: approximate linear burn with black coverage. The two
    // horizontally shifted shadows taper out before reaching the straight edges.
    val inside = capsule(rim)
    val outline = if (prominent) null else Path.combine(PathOperation.Difference, capsule(0f), inside)
    val shift = 1.25.dp.toPx()
    val shrink = rim + .75.dp.toPx()
    val sides = if (pressedLens) null else Path().apply {
        for (dx in listOf(-shift, shift)) {
            addPath(Path.combine(PathOperation.Difference, capsule(shrink, dx), inside))
        }
    }
    // The pressed switches specify a single #CCC inside stroke.
    val baseAlpha = when {
        pressedLens -> .20f
        light -> .10f
        else -> 89f / 255f
    }
    val sideAlpha = when {
        prominent -> 25f / 255f
        light -> 47f / (255f * (1f - baseAlpha))
        else -> 89f / 255f
    }

    // Only the dark regular material has inner shadows enabled in Figma.
    val regular = finish == GlassFinish.Regular
    val innerShadows = !regular || !light
    val shadeAlpha = if (regular) .04f else 12.5f / 255f
    val shade = if (!innerShadows) null else Brush.verticalGradient(
        0f to Color.Black.copy(alpha = shadeAlpha),
        .5f to Color.Black.copy(alpha = shadeAlpha * .32f),
        1f to Color.Transparent,
        startY = rim, endY = rim + 30.dp.toPx()
    )
    val glow = Color.White.copy(alpha = (if (light || pressedLens) 20f else 13f) / 255f)
    val band = ((if (regular) 6.dp else 10.dp).toPx() / size.height).coerceAtMost(.5f)
    val highlights = if (!innerShadows) null else Brush.verticalGradient(
        0f to glow, band * .5f to glow.copy(alpha = glow.alpha * .32f),
        band to Color.Transparent, 1f - band to Color.Transparent,
        1f - band * .5f to glow.copy(alpha = glow.alpha * .32f), 1f to glow
    )

    // Android 12 has no runtime shaders. Fade the reflection to zero at both ends.
    val fallback = if (regular && Build.VERSION.SDK_INT < 33) {
        val bright = reflectionColor
        Brush.verticalGradient(
            0f to bright, .15f to bright.copy(alpha = .07f),
            .32f to Color.Transparent, .68f to Color.Transparent,
            .85f to bright.copy(alpha = .07f), 1f to bright
        )
    } else null
    val specular = when {
        fallback != null -> Path.combine(PathOperation.Difference, inside, capsule(rim + .75.dp.toPx()))
        regular -> null
        else -> Path().apply {
            // Keep the original pressed switch and prominent button finishes.
            val inset = if (pressedLens) 1.dp.toPx() else rim
            val face = if (pressedLens) capsule(inset) else inside
            val offset = 3.dp.toPx()
            for (dy in listOf(-offset, offset)) {
                val cut = capsule(inset - 2.25.dp.toPx(), dy = dy)
                addPath(Path.combine(PathOperation.Difference, face, cut))
            }
        }
    }

    onDrawBehind {
        val strength = opacity().coerceIn(0f, 1f)
        if (strength == 0f) return@onDrawBehind
        if (outline != null) drawPath(outline, Color.Black, alpha = strength * baseAlpha)
        if (sides != null) drawPath(sides, Color.Black, alpha = strength * sideAlpha)
        if (shade != null && highlights != null) {
            drawPath(inside, shade, alpha = strength)
            drawPath(inside, highlights, alpha = strength, blendMode = BlendMode.Plus)
        }
        if (specular != null) {
            if (fallback != null) {
                drawPath(specular, fallback, alpha = strength, blendMode = BlendMode.Plus)
            } else {
                val intensity = if (pressedLens) 40f / 255f else .15f
                drawPath(specular, Color.White, alpha = strength * intensity, blendMode = BlendMode.Plus)
            }
        }
    }
}
