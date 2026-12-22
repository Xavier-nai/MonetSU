/*
 * Copyright 2025 Kyant
 * Licensed under the Apache License, Version 2.0.
 * See manager/src/main/assets/licenses/AndroidLiquidGlass.txt.
 * Adapted from Backdrop's refraction effect for Kesu's capsule controls.
 */
package com.monetcarlos.monetsu.manager.glass

import android.graphics.RenderEffect
import android.os.Build
import androidx.compose.ui.unit.dp

internal fun GlassEffects.capsuleLens(height: Float, amount: Float, dispersion: Float = .20f) {
    if (Build.VERSION.SDK_INT < 33 || height <= 0f || amount <= 0f) return
    padding = kotlin.math.ceil((padding - height).coerceAtLeast(0f))
    val shader = obtainRuntimeShader("KesuCapsuleLens", CAPSULE_LENS)
    shader.setFloatUniform("halfSize", size.width * .5f, size.height * .5f)
    shader.setFloatUniform("inset", padding)
    shader.setFloatUniform("height", height)
    shader.setFloatUniform("amount", amount)
    shader.setFloatUniform("dispersion", dispersion)
    shader.setFloatUniform("maxShift", 2.5.dp.toPx())
    val lens = RenderEffect.createRuntimeShaderEffect(shader, "content")
    renderEffect = renderEffect?.let { RenderEffect.createChainEffect(lens, it) } ?: lens
}

// The bar and sheet have no channel separation. The attached sheet can have
// different top and bottom radii even while its backdrop remains a single layer.
internal fun GlassEffects.lens(
    height: Float, amount: Float, top: Float = size.minDimension / 2f, bottom: Float = top
) {
    if (Build.VERSION.SDK_INT < 33 || height <= 0f) return
    padding = kotlin.math.ceil((padding - height).coerceAtLeast(0f))
    val shader = obtainRuntimeShader("RoundedLens", ROUNDED_LENS)
    shader.setFloatUniform("halfSize", size.width * .5f, size.height * .5f)
    shader.setFloatUniform("inset", padding)
    shader.setFloatUniform("radii", top, bottom)
    shader.setFloatUniform("height", height)
    shader.setFloatUniform("amount", amount)
    val lens = RenderEffect.createRuntimeShaderEffect(shader, "content")
    renderEffect = renderEffect?.let { RenderEffect.createChainEffect(lens, it) } ?: lens
}

private const val ROUNDED_LENS = """
uniform shader content;
uniform float2 halfSize;
uniform float inset;
uniform float2 radii;
uniform float height;
uniform float amount;

half4 main(float2 coord) {
    float2 p = coord - inset - halfSize;
    float limit = min(halfSize.x, halfSize.y);
    float r = min(p.y < 0.0 ? radii.x : radii.y, limit);
    float2 edge = abs(p) - halfSize;
    float2 q = edge + r;
    float dist = r - length(max(q, 0.0)) - min(max(q.x, q.y), 0.0);
    if (dist >= height) return content.eval(coord);
    float t = clamp(1.0 - dist / height, 0.0, 1.0);
    float2 normal = max(edge + min(1.5 * r, limit), 0.0);
    float len = length(normal);
    if (len > 0.0) normal /= len;
    else normal = edge.x > edge.y ? float2(1, 0) : float2(0, 1);
    float shift = amount * (1.0 - sqrt(1.0 - t * t));
    return content.eval(coord - sign(p) * normal * shift);
}
"""

private const val CAPSULE_LENS = """
uniform shader content;
uniform float2 halfSize;
uniform float inset;
uniform float height;
uniform float amount;
uniform float dispersion;
uniform float maxShift;

half4 main(float2 coord) {
    float2 p = coord - inset - halfSize;
    float radius = min(halfSize.x, halfSize.y);
    float2 line = halfSize - radius;
    float2 delta = p - clamp(p, -line, line);
    float len = length(delta);
    float inside = radius - len;
    if (inside >= height || len < 0.001) return content.eval(coord);

    float t = clamp(1.0 - inside / height, 0.0, 1.0);
    float d = amount * (1.0 - sqrt(1.0 - t * t));
    float2 normal = delta / len;
    float2 uv = coord - d * normal;
    float diagonal = (p.x * p.y) / max(1.0, halfSize.x * halfSize.y);
    float2 split = normal * clamp(d * diagonal * dispersion, -maxShift, maxShift);
    half4 center = content.eval(uv);
    half4 red = content.eval(uv - split);
    half4 blue = content.eval(uv + split);
    half alpha = max(center.a, max(red.a, blue.a));
    return half4(mix(center.rgb, half3(red.r, center.g, blue.b), 0.72), alpha);
}
"""
