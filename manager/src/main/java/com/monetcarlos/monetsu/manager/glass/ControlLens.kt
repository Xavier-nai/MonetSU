package com.monetcarlos.monetsu.manager.glass

import android.graphics.RenderEffect
import android.graphics.RuntimeShader
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asComposeRenderEffect
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.util.lerp
import com.kyant.backdrop.Backdrop
import com.kyant.shapes.Capsule
import kotlin.math.abs
import kotlin.math.ceil
import kotlin.math.roundToInt

// UIKitCore 24B156. _UISwitchDesignLibraryKnobView leaves the lens at
// style 0 (slider). UISegmentedControl sets style 1 (control) and supplies
// liftedContentView. Only the latter has a second warp for label pixels.
// DesignLibrary 24B156, CalistogaGlass default. SliderSpecModifier scales
// the inner refraction and zeroes the backdrop's chromatic displacement.
internal enum class ControlMaterial(
    val depthRatio: Float,
    val amountRatio: Float,
    val aberrationRatio: Float
) {
    Segment(.10f, -.15f, 1f / 19f),
    Switch(.10f * 1.8f, -.15f * 2f, 0f);

    // Spec.Refraction ranges are in points, independent of display density.
    fun innerDepthPx(height: Float, density: Float) = (depthRatio * height).coerceAtMost(20f * density)
    fun innerShiftPx(height: Float, density: Float) = (amountRatio * height).coerceAtLeast(-60f * density)

    // Kesu keeps its layout and the original damped stretch in both axes.
    internal fun scaleX(width: Float, height: Float, scale: Float, velocity: Float): Float {
        val stretch = scale / (1f - (abs(velocity) / 50f * .75f).coerceAtMost(.2f))
        return if (this == Segment) lerp(1f, stretch, height / width.coerceAtLeast(1f)) else stretch
    }
}

private fun DampedDragAnimation.verticalStretch() =
    scaleY * (1f - (abs(velocity) / 50f * .25f).coerceAtMost(.2f))

private object LensAppearance {
    val shape = Capsule()
    val shadow = Shadow(radius = 6.dp, offset = DpOffset(0.dp, 2.5.dp),
        color = Color.Black.copy(alpha = .12f))
}

// The unlifted displacement and blur belong to the hidden glass layer.
// The resting selection remains sharp. The UIKit SDF map is neutral at .5.
internal fun backdropShiftPx(density: Float, lift: Float) =
    lerp(.5f * 50f * density, DockWarp.Backdrop.shiftPx(density, 1f), lift)
internal fun backdropBlur(lift: Float) = 6f * (1f - lift)
internal fun contentOpacity(lift: Float) = (lift * 4f).coerceIn(0f, 1f)

@Composable
internal fun Modifier.controlLens(
    motion: DampedDragAnimation,
    material: ControlMaterial,
    restingColor: Color,
    track: Backdrop,
): Modifier = this.glassSurface(
    shape = LensAppearance.shape,
    backdrop = track,
    effects = {
        val lift = motion.pressProgress.coerceIn(0f, 1f)
        if (lift > 0f) {
            blur(backdropBlur(lift).dp.toPx())
            if (Build.VERSION.SDK_INT >= 33) {
                belowGlassWarp(material, lift,
                    material.scaleX(size.width, size.height, motion.scaleX, motion.velocity),
                    motion.verticalStretch())
            }
        }
    },
    onDrawSurface = { drawRect(restingColor, alpha = 1f - motion.pressProgress.coerceIn(0f, 1f)) },
    transform = {
        scaleX = material.scaleX(size.width, size.height, motion.scaleX, motion.velocity)
        scaleY = motion.verticalStretch()
    },
    shadow = LensAppearance.shadow,
    inside = run {
        val lift = motion.pressProgress.coerceIn(0f, 1f)
        if (lift <= 0f || Build.VERSION.SDK_INT < 33) null else Shadow(
            radius = 3.dp, offset = DpOffset(0.dp, (7f / motion.verticalStretch()).dp),
            color = Color.Black, alpha = .06f * lift
        )
    },
    reflection = { motion.pressProgress }
).hdrGlassHighlight(LocalGlassHdr.current) { motion.pressProgress }.then(
    // Android 12 and 12L cannot run AGSL. Keep Kesu's existing pressed edge.
    if (Build.VERSION.SDK_INT < 33) {
        Modifier.glassEdge(!isSystemInDarkTheme(), GlassFinish.Pressed) { motion.pressProgress }
    } else Modifier
)

@RequiresApi(33)
private fun GlassEffects.belowGlassWarp(
    material: ControlMaterial, lift: Float, scaleX: Float, scaleY: Float
) {
    val shift = backdropShiftPx(density, lift)
    val height = size.height * scaleY
    val spread = height * material.aberrationRatio
    // Include the real surface beyond the rail when sampling near its edge.
    padding = maxOf(padding, ceil((shift + spread) / minOf(scaleX, scaleY)))
    val shader = obtainRuntimeShader("KesuControlBelowGlass", BELOW_GLASS)
    shader.setFloatUniform("centre", size.width * .5f + padding, size.height * .5f + padding)
    shader.setFloatUniform("halfSize", size.width * .5f, size.height * .5f)
    shader.setFloatUniform("stretch", scaleX, scaleY)
    shader.setFloatUniform("depth", DockWarp.Backdrop.heightDp * density)
    shader.setFloatUniform("shift", shift)
    shader.setFloatUniform("innerDepth", material.innerDepthPx(height, density))
    shader.setFloatUniform("innerShift", material.innerShiftPx(height, density))
    // Spec.backdropLensing has a -15 degree angle and a -0.2 .. 0 edge interval.
    shader.setFloatUniform("spread", spread)
    shader.setFloatUniform("edgeWidth", .2f * height)
    shader.setFloatUniform("angle", -0.2617994f)
    val effect = RenderEffect.createRuntimeShaderEffect(shader, "content")
    renderEffect = renderEffect?.let { RenderEffect.createChainEffect(effect, it) } ?: effect
}

// Keep a single selectable row in the accessibility tree. The GPU samples
// its live glyphs at the moving lens. No text is redrawn over the refraction.
@Composable
internal fun Modifier.liftedSegmentContent(
    motion: DampedDragAnimation, count: Int, rtl: Boolean
): Modifier {
    if (Build.VERSION.SDK_INT < 33) return this
    val shader = remember { RuntimeShader(LIFTED_CONTENT) }
    return this.graphicsLayer {
        val lift = motion.pressProgress.coerceIn(0f, 1f)
        if (lift <= 0f) {
            renderEffect = null
            return@graphicsLayer
        }
        val width = (size.width / count).roundToInt().toFloat().coerceAtLeast(1f)
        val height = (size.height - 2 * 4.dp.roundToPx()).coerceAtLeast(1f)
        val center = width * (motion.value + .5f)
        shader.setFloatUniform("centre", if (rtl) size.width - center else center, size.height * .5f)
        shader.setFloatUniform("halfSize", width * .5f, height * .5f)
        shader.setFloatUniform("stretch",
            ControlMaterial.Segment.scaleX(width, height, motion.scaleX, motion.velocity),
            motion.verticalStretch())
        shader.setFloatUniform("depth", DockWarp.Artwork.heightDp * density)
        shader.setFloatUniform("shift", DockWarp.Artwork.shiftPx(density, lift))
        shader.setFloatUniform("opacity", contentOpacity(lift))
        renderEffect = RenderEffect.createRuntimeShaderEffect(shader, "content").asComposeRenderEffect()
    }
}

// Android approximation of the two warpSDF passes. Calculate the normal
// after stretching so the end caps share the same optical depth as the sides.
private const val LENS = """
uniform shader content;
uniform float2 centre;
uniform float2 halfSize;
uniform float2 stretch;
uniform float depth;
uniform float shift;

float3 lensSurface(float2 p) {
    float r = min(halfSize.x, halfSize.y);
    float2 line = halfSize - r;
    float2 delta = p - clamp(p, -line, line);
    float len = length(delta);
    if (len < .001) return float3(0.0, 0.0, r * stretch.y);
    float2 gradient = delta / (len * stretch);
    return float3(gradient, r - len) / length(gradient);
}
"""

private const val BELOW_GLASS = LENS + """
uniform float innerDepth;
uniform float innerShift;
uniform float spread;
uniform float edgeWidth;
uniform float angle;

half4 main(float2 coord) {
    float3 lens = lensSurface(coord - centre);
    float d = max(0.0, lens.z);
    // Cap the SDF ramp where the two normals meet in a short control.
    float ramp = min(depth, min(halfSize.x * stretch.x, halfSize.y * stretch.y));
    float warp = shift * max(0.0, 1.0 - d / max(ramp, .001));
    float edge = clamp(1.0 - d / max(innerDepth, .001), 0.0, 1.0);
    float refraction = innerShift * (1.0 - sqrt(1.0 - edge * edge));
    float2 uv = coord + lens.xy / stretch * (warp + refraction);
    half4 base = content.eval(uv);
    if (spread == 0.0 || d >= edgeWidth) return base;

    // Approximate the material's aberration by separating backdrop samples.
    // The independently warped labels keep their original colour.
    float2 tangent = float2(-lens.y, lens.x);
    float2 ray = lens.xy * cos(angle) + tangent * sin(angle);
    float2 delta = ray / stretch * (spread * (1.0 - d / edgeWidth));
    // Keep the refracted brightness at the centre sample. Offset only
    // red-green and blue-green differences so a grey step stays grey.
    half4 outer = content.eval(uv + delta);
    half4 inner = content.eval(uv - delta);
    half2 chroma = half2(outer.r - outer.g, inner.b - inner.g);
    // Premultiplied samples blend back to the centre as coverage falls.
    half2 rb = base.rb + chroma * base.a - (base.rb - base.gg) * half2(outer.a, inner.a);
    rb = clamp(rb, half2(0.0), half2(base.a));
    return half4(rb.x, base.g, rb.y, base.a);
}
"""

private const val LIFTED_CONTENT = LENS + """
uniform float opacity;

half4 main(float2 coord) {
    float3 lens = lensSurface((coord - centre) / stretch);
    half4 base = content.eval(coord);
    if (lens.z <= 0.0 || lens.z >= depth) return base;
    float t = lens.z / depth;
    float2 uv = coord + lens.xy * (shift * (1.0 - t));
    return mix(base, content.eval(uv), opacity);
}
"""
