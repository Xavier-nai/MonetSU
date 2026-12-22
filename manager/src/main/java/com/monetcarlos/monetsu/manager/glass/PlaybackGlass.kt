package com.monetcarlos.monetsu.manager.glass

import android.graphics.RenderEffect
import android.os.Build
import androidx.compose.ui.graphics.Color

private const val LightGlassOpacity = .40f
// The original fill transmits 0.75 × 0.75 × 0.8 of the backdrop luminance.
private const val LightFillStrength = LightGlassOpacity / .55f

internal fun glassFallback(light: Boolean): Color =
    if (light) Color(0xFFF2F2F2).copy(LightGlassOpacity) else Color(0xFF202020).copy(.72f)

// Regular glass on light and dark surfaces, shared by buttons and navigation.
internal fun GlassEffects.playbackGlass(lightTheme: Boolean) {
    if (Build.VERSION.SDK_INT < 33) return
    val shader = obtainRuntimeShader("PlaybackGlass", PLAYBACK_GLASS)
    shader.setFloatUniform("lightTheme", if (lightTheme) 1f else 0f)
    shader.setFloatUniform("fillStrength", LightFillStrength)
    shader.setFloatUniform("yBounds", padding, padding + size.height.coerceAtLeast(1f))
    val material = RenderEffect.createRuntimeShaderEffect(shader, "content")
    renderEffect = renderEffect?.let { RenderEffect.createChainEffect(material, it) } ?: material
}

private const val PLAYBACK_GLASS = """
uniform shader content;
uniform float lightTheme;
uniform float fillStrength;
uniform float2 yBounds;

half4 main(float2 coord) {
    half4 color = content.eval(coord);
    if (lightTheme > 0.5) {
        // Fill + Shadow: black and white at 25%, then #444 linear dodge at 60%.
        half3 fill = color.rgb * (0.75 * 0.75) + (0.25 + 0.60 * 68.0 / 255.0);
        // #F8F8F8 at 20% luminosity retains the hue of the sampled backdrop.
        float lum = dot(fill, half3(0.30, 0.59, 0.11));
        half3 tinted = fill + 0.20 * (248.0 / 255.0 - lum);
        // Reduce only the fill, keeping the original surface gradient.
        float slope = smoothstep(yBounds.x, yBounds.y, coord.y) - 0.5;
        color.rgb = mix(color.rgb, tinted, fillStrength) + slope * (6.0 / 255.0);
    } else {
        float luma = dot(color.rgb, half3(0.2126, 0.7152, 0.0722));
        float chroma = max(max(color.r, color.g), color.b) - min(min(color.r, color.g), color.b);
        float photo = smoothstep(0.08, 0.30, max(luma, chroma));
        float transmission = 0.83 - 0.54 * smoothstep(0.04, 0.80, luma);
        color.rgb = mix(half3(32.0 / 255.0), color.rgb * transmission + half3(0.102), photo);
    }
    return color;
}
"""
