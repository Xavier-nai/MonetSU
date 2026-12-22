package com.monetcarlos.monetsu.manager.glass

import android.graphics.RenderEffect
import android.graphics.RuntimeShader
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.ui.graphics.asComposeRenderEffect
import androidx.compose.ui.util.lerp
import kotlin.math.PI
import kotlin.math.ceil
import kotlin.math.round
import kotlin.math.roundToInt

// Large lens. Compose uses stiffness for a unit mass, so k = (2π / response)².
internal const val LensHangMillis = 220L
private const val Frequency = 2.0 * PI / 0.25
internal val LensStiffness = (Frequency * Frequency).toFloat()
internal const val LiftedContentScale = 1.16f

// UIKitCore 24B156, _UILiquidLensView. Each warpSDF has its
// own height and displacement amount. Both have curvature 1 and angle 0.
internal enum class DockWarp(val heightDp: Float, private val amount: Float) {
    Artwork(11.2f, -17.5f),
    Backdrop(36f, 9f);

    // This port uses 0.5 as neutral, with extrema at ±amount / 2.
    fun shiftPx(density: Float, lift: Float) =
        .5f * amount * density * lift.coerceIn(0f, 1f)
}

/** Figma's 402-point iPhone tab bar. The glass extends four points
 * beyond the 54-point selection. Reserve the rest for the safe area. */
internal object DockSpec {
    const val BarHeight = 62f
    const val LensHeight = 54f
    const val RowInset = 10f
    const val SelectionOverhang = 6f
    const val BottomGap = 21f
    const val TopGap = 12f

    // Two tabs measure 188, three measure 274. Extend the same step to a single tab.
    fun width(tabs: Int) = 16f + 86f * tabs

    // Keep a 49.6 dp touch target on compact screens and cap growth in landscape.
    fun scale(availableWidthDp: Float) = (availableWidthDp / 402f).coerceIn(.8f, 1.1f)
}

/** All dimensions are in px. The label centres and glass share this space. */
internal class DockGeometry(
    private val width: Int,
    private val density: Float,
    private val count: Int,
    rtl: Boolean
) {
    private val direction = if (rtl) -1f else 1f
    private val middle = (count - 1) / 2f
    private val pitch = (width - 2f * DockSpec.RowInset * density) / count
    val lensWidth = (pitch + 2f * DockSpec.SelectionOverhang * density).roundToInt()
    val lensHeight = (DockSpec.LensHeight * density).roundToInt()
    val barHeight = (DockSpec.BarHeight * density).roundToInt()

    // The bar spreads slightly while the lens rises past its top and bottom.
    fun barScaleX(lift: Float) = 1f + 16f * density * lift / width
    fun barScaleY(lift: Float) = 1f + 2f * density * lift / barHeight
    fun lensScaleX(lift: Float) = 1f + 21f * density * lift / lensWidth
    fun lensScaleY(lift: Float) = 1f + 19f * density * lift / lensHeight

    // At full lift the sample crosses the bar when d = overhang + shift * (1 - d / height).
    // Ramp the displacement up to this crossing so the bar meets the lens at its rim.
    val crossingPx: Float = run {
        val overhang = (lensHeight * lensScaleY(1f) - barHeight * barScaleY(1f)) * .5f
        val shift = DockWarp.Backdrop.shiftPx(density, 1f)
        (overhang + shift) / (1f + shift / (DockWarp.Backdrop.heightDp * density))
    }

    fun offset(index: Float, lift: Float) =
        direction * (index - middle) * (pitch + 16f * density * lift / count)

    fun contentScale(lift: Float) = lerp(1f, LiftedContentScale, lift)

    fun indexAt(x: Float, lift: Float): Int =
        (middle + direction * (x - width / 2f) / (pitch + 16f * density * lift / count))
            .roundToInt().coerceIn(0, count - 1)

    fun dragPosition(anchor: Int, delta: Float, lift: Float): Float =
        (anchor + direction * delta / (pitch + 16f * density * lift / count))
            .coerceIn(0f, count - 1f)

    // Box aligns the unscaled lens on integer pixels, then scales about its centre.
    fun lensLeft(position: Float, lift: Float) =
        ((width - lensWidth) * .5f).roundToInt() + offset(position, lift) -
            (lensScaleX(lift) - 1f) * lensWidth * .5f

    fun lensTop(lift: Float) =
        ((barHeight - lensHeight) * .5f).roundToInt() - (lensScaleY(lift) - 1f) * lensHeight * .5f
}

// Resting tab background, iPhone OS 27.2.1 (24B156). In YCbCr, remap only
// luminance to [black, white] and scale both chroma channels around neutral.
// The zero hue rotation leaves those axes unchanged. Android offsets use 0..255.
internal fun dockSelectionMatrix(light: Boolean): FloatArray {
    val black = if (light) -.20f else -.07f
    val white = if (light) .93f else .80f
    val saturation = 1.2f
    val y = floatArrayOf(.2126f, .7152f, .0722f)
    val cb = floatArrayOf(-.1146f, -.3854f, .5f)
    val cr = floatArrayOf(.5f, -.4542f, -.0458f)
    val matrix = FloatArray(20)
    fun channel(row: Int, fromCb: Float, fromCr: Float) {
        for (i in 0..2) {
            val value = (white - black) * y[i] + saturation * (fromCb * cb[i] + fromCr * cr[i])
            matrix[row * 5 + i] = round(value * 10000f) / 10000f
        }
        matrix[row * 5 + 4] = black * 255f
    }
    channel(0, 0f, 1.5748f)
    channel(1, -.1873f, -.4681f)
    channel(2, 1.8556f, 0f)
    matrix[18] = 1f
    return matrix
}

// The lifted lens samples outward past its own outline. Give the shader real
// page pixels there instead of clamping the glass to the edge of its texture.
internal fun GlassEffects.refractDockEdge(geometry: DockGeometry, lift: Float) {
    if (Build.VERSION.SDK_INT < 33 || lift <= 0f) return
    val shift = DockWarp.Backdrop.shiftPx(density, lift)
    padding = ceil(shift)
    val shader = obtainRuntimeShader("DockEdgeRefraction", DOCK_EDGE_REFRACTION)
    shader.setFloatUniform("halfSize", size.width * .5f, size.height * .5f)
    shader.setFloatUniform("stretch", geometry.lensScaleX(lift), geometry.lensScaleY(lift))
    shader.setFloatUniform("inset", padding)
    shader.setFloatUniform("lift", lift)
    shader.setFloatUniform("depth", DockWarp.Backdrop.heightDp * density)
    shader.setFloatUniform("crossing", geometry.crossingPx)
    shader.setFloatUniform("shift", shift)
    renderEffect = RenderEffect.createRuntimeShaderEffect(shader, "content")
}

// A fit to the moving dial-pad dots in the 3x recording (1.24–2.16 s).
// The displacement peaks at the rim and goes flat at the edge of the clear core.
internal const val ArtworkCurve = 1.38f

@RequiresApi(33)
internal class DockContentWarp(private val geometry: DockGeometry, private val density: Float) {
    private fun lensShader(source: String) = RuntimeShader(source).apply {
        setFloatUniform("radius", geometry.lensHeight * .5f)
        setFloatUniform("straight", (geometry.lensWidth - geometry.lensHeight).coerceAtLeast(0) * .5f)
        setFloatUniform("edge", DockWarp.Artwork.heightDp * density)
    }
    private val artwork = lensShader(CONTENT_WARP)
    private val spectrum = lensShader(DOCK_SPECTRUM)

    fun effect(
        position: Float, lift: Float, width: Float, height: Float, composite: Boolean
    ): androidx.compose.ui.graphics.RenderEffect? {
        if (lift <= 0f) return null
        val shader = if (composite) spectrum else artwork
        // Pixel measurements below come from the 3x phone capture.
        shader.setFloatUniform("pixel", density * lift / 3f)
        if (!composite) shader.setFloatUniform("shift", DockWarp.Artwork.shiftPx(density, lift))
        with(geometry) {
            shader.setFloatUniform("centre", width * .5f + offset(position, lift), height * .5f)
            shader.setFloatUniform("stretch", lensScaleX(lift), lensScaleY(lift))
        }
        return RenderEffect.createRuntimeShaderEffect(shader, "content").asComposeRenderEffect()
    }
}

// The backdrop is drawn before the lens is scaled, while the glyphs are
// drawn in the final row. Transform the distance gradient by the inverse
// scale so both passes use the same normal and depth in screen pixels.
private const val LENS_SURFACE = """
uniform float2 stretch;

float3 surface(float2 p, float straight, float radius) {
    float2 delta = p - float2(clamp(p.x, -straight, straight), 0.0);
    float len = length(delta);
    if (len < 0.001) return float3(0.0, 0.0, radius * stretch.y);
    float2 gradient = delta / (len * stretch);
    return float3(gradient, radius - len) / length(gradient);
}
"""

private const val LENS_IN_ROW = LENS_SURFACE + """
uniform shader content;
uniform float2 centre;
uniform float radius;
uniform float straight;
uniform float edge;
uniform float pixel;
"""

private const val CONTENT_WARP = LENS_IN_ROW + """
uniform float shift;

half4 main(float2 coord) {
    float3 lens = surface((coord - centre) / stretch, straight, radius);
    if (lens.z >= edge) return content.eval(coord);
    float t = max(0.0, lens.z / edge);
    float bend = (1.0 - t) * (1.0 - t) * (1.0 + $ArtworkCurve * t);
    float2 uv = coord + lens.xy * (shift * bend);
    // In the recording, fine strokes fan out and soften in the final
    // few pixels. Sample the glyph here, before the aperture cuts it.
    float spread = pixel * (1.0 - t) * (1.0 + 2.0 * (1.0 - smoothstep(0.0, 0.25, t)));
    float2 stepX = float2(spread, spread);
    float2 stepY = float2(-spread, spread);
    return (content.eval(uv + stepX) + content.eval(uv - stepX) +
            content.eval(uv + stepY) + content.eval(uv - stepY)) * 0.25;
}
"""

// Measure colour separation on the finished pixels. An uncovered, dark
// glyph just outside the aperture can contribute to the blue channel inside.
private const val DOCK_SPECTRUM = LENS_IN_ROW + """

half3 sampleAt(float2 uv, half3 base) {
    half4 c = content.eval(uv);
    return c.rgb + base * (1.0 - c.a);
}

half4 main(float2 coord) {
    half4 base = content.eval(coord);
    float3 lens = surface((coord - centre) / stretch, straight, radius);
    if (lens.z <= 0.0 || lens.z >= edge) return base;
    // The blue falloff reaches about 4 px at the side and 9 px on the
    // upper right arc at 3x. Mirror the direction on the opposite arc.
    float side = lens.x * lens.x;
    float angle = -2.0 * lens.x * lens.y;
    float t = lens.z / edge;
    float2 ray = pixel * lens.xy * (1.0 - t * t);
    float2 offset = ray * (4.0 * side + 7.0 * angle);
    half3 outward = (sampleAt(coord + offset * 0.5, base.rgb)
                   + sampleAt(coord + offset, base.rgb)
                   + sampleAt(coord + offset * 1.5, base.rgb)) / 3.0;
    // Registration of the moving strokes against the centred icon gives
    // about 4 px of tangential red/green separation at the side. Its
    // direction reverses beyond the shoulder. cos(3a) keeps the arc smooth.
    float2 tangent = float2(-lens.y, lens.x);
    float arc = lens.x * (1.0 - 4.0 * lens.y * lens.y);
    float2 spread = tangent * pixel * (1.0 - t);
    float2 redUV = coord + spread * (4.0 * arc);
    half red = 0.5 * (sampleAt(redUV - spread * 2.0, base.rgb).r + sampleAt(redUV + spread * 2.0, base.rgb).r);
    half3 colour = half3(red, base.g, outward.b);
    return half4(mix(base.rgb, min(colour, half3(base.a)), smoothstep(0.0, 0.10, t)), base.a);
}
"""

private const val DOCK_EDGE_REFRACTION = LENS_SURFACE + """
uniform shader content;
uniform float2 halfSize;
uniform float inset;
uniform float lift;
uniform float depth;
uniform float crossing;
uniform float shift;

half4 main(float2 coord) {
    float2 p = coord - inset - halfSize;
    float radius = min(halfSize.x, halfSize.y);
    float3 lens = surface(p, halfSize.x - radius, radius);
    if (lens.z >= depth) return half4(0.0);
    float t = clamp(lens.z / depth, 0.0, 1.0);
    float entry = clamp(lens.z / crossing, 0.0, 1.0);
    float2 ray = lens.xy / stretch * (shift * (1.0 - t));
    float2 uv = coord + ray * entry;
    return content.eval(uv) * lift * (1.0 - smoothstep(0.75, 1.0, t));
}
"""
