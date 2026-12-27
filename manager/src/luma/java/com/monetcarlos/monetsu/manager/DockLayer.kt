package com.monetcarlos.monetsu.manager

import android.graphics.RenderEffect
import android.graphics.RuntimeShader
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.LayerOutsets
import androidx.compose.ui.graphics.asComposeRenderEffect
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.monetcarlos.monetsu.manager.glass.DockSpec
import dev.lumaglass.glassSource
import dev.lumaglass.rememberGlassBackdrop
import dev.lumaglass.uikit.UITab
import dev.lumaglass.uikit.UITabBar
import dev.lumaglass.uikit.UITabBarColors

@Composable
internal fun rememberDockLayer(): DockLayer? =
    if (Build.VERSION.SDK_INT >= 33) rememberLumaDock() else null

@RequiresApi(33)
@Composable
private fun rememberLumaDock(): DockLayer {
    val backdrop = rememberGlassBackdrop()
    val source = Modifier.glassSource(backdrop)
    return remember(source, backdrop) {
        DockLayer(source) { tab, tabs, choose ->
            key(tabs) {
                val dark = isSystemInDarkTheme()
                val colors = UITabBarColors.standard(dark)
                val selected = AccentPreference.color?.let { accent() } ?: colors.selectedIcon
                UITabBar(
                    backdrop = backdrop,
                    items = tabs.map { item ->
                        UITab(stringResource(item.label)) { tint ->
                            Image(painterResource(item.icon), null, Modifier.size(24.dp),
                                colorFilter = ColorFilter.tint(tint))
                        }
                    },
                    selectedIndex = tabs.indexOfFirst { it.page == tab }.coerceAtLeast(0),
                    onSelect = { index -> choose(tabs[index].page) },
                    modifier = Modifier.width(DockSpec.width(tabs.size).dp).dockGlassTone(dark, selected),
                    dark = dark,
                    colors = colors.copy(selectedIcon = selected, selectedTitle = selected),
                    selectedIcon = { index, tint ->
                        Image(painterResource(tabs[index].filledIcon), null, Modifier.size(24.dp),
                            colorFilter = ColorFilter.tint(tint))
                    },
                )
            }
        }
    }
}

// The reference iPhone tab bar uses Regular Small glass. LumaGlass 0.9.0
// exposes only the composited Clock bar, so adapt its neutral tones here.
@RequiresApi(33)
@Composable
private fun Modifier.dockGlassTone(dark: Boolean, selected: Color): Modifier {
    val page = canvasColor()
    val density = LocalDensity.current.density
    val effect = remember(dark, selected, page, density) {
        // Regular Small, active and non-prominent. Work in 8-bit sRGB units.
        val y = (page.red * .30f + page.green * .59f + page.blue * .11f) * 255f
        val surface = if (dark) {
            y * .83f + 153f * .17f
        } else {
            val fill = y * .75f * .75f + 255f * .25f + 68f * .60f
            fill * .80f + 248f * .20f
        }
        val shader = RuntimeShader(DockTone).apply {
            // Measured neutral platter and resting lens levels on the app's page colors.
            // The reference selection uses Linear Burn (#ededed) or Linear Dodge (#121212).
            if (dark) setFloatUniform("levels", 31f, 9f, surface, surface + 18f)
            else setFloatUniform("levels", 182f, 154f, surface, surface - 18f)
            setFloatUniform("probe", density)
            setFloatUniform("accent", selected.red, selected.green, selected.blue)
        }
        RenderEffect.createRuntimeShaderEffect(shader, "dock").asComposeRenderEffect()
    }
    return graphicsLayer {
        // Allow the lifted lens, spring overshoot and shadow outside the touch bounds.
        outsets = LayerOutsets(24.dp)
        renderEffect = effect
    }
}

private const val DockTone = """
uniform shader dock;
uniform float4 levels;
uniform float3 accent;
uniform float probe;

float luma(float3 c) {
    return dot(c, float3(0.2126, 0.7152, 0.0722)) * 255.0;
}

half4 main(float2 p) {
    half4 pixel = dock.eval(p);
    bool dark = levels.w > levels.z;
    if (pixel.a < 0.01 || (dark && pixel.a < 0.999)) return pixel;
    float3 rgb = pixel.rgb / pixel.a;
    float chroma = max(rgb.r, max(rgb.g, rgb.b)) - min(rgb.r, min(rgb.g, rgb.b));
    // Estimate how much of the resting lens is present. A raised lens samples
    // the platter again, so the selection tint follows the glass as it lifts.
    float value = luma(rgb);
    // Scrolling a dark card under the dock raises the sampled lens by up to
    // 12 levels. Keep that range on the selected side of the transition.
    float lensMax = levels.y + (dark ? 12.0 : 0.0);
    float lens = 1.0 - smoothstep(lensMax, levels.x, value);
    // Restrict the grade to the two fill ranges. Preserve specular peaks
    // and black refraction even when the lens extends beyond the platter.
    float coverage = smoothstep(max(0.0, levels.y - 30.0), levels.y, value) *
                     (1.0 - smoothstep(levels.x, levels.x + 42.0, value));
    if (dark && value < levels.x) {
        // A dark resting selection is nearly flat. The raised lens rim has
        // sharp changes over a single dp, even where its luminance matches.
        float2 dx = float2(probe, 0.0);
        float2 dy = dx.yx;
        float left = luma(dock.eval(p - dx).rgb);
        float right = luma(dock.eval(p + dx).rgb);
        float up = luma(dock.eval(p - dy).rgb);
        float down = luma(dock.eval(p + dy).rgb);
        float low = min(min(left, right), min(up, down));
        // Look for a local minimum, not a one-way gradient at the pill edge.
        float rim = max(min(left, right), min(up, down)) - value;
        coverage *= smoothstep(3.0, 8.0, low) * (1.0 - smoothstep(3.0, 11.0, rim));
    }
    float correction = mix(levels.z - levels.x, levels.w - levels.y, lens);
    float neutral = (1.0 - smoothstep(0.16, 0.60, chroma)) *
                    smoothstep(0.01, 0.09, distance(rgb, accent));
    if (pixel.a >= 0.999) rgb += neutral * coverage * (correction / 255.0);

    // Near-white glass has little headroom. Keep the original specular crest
    // white and shade its inner falloff instead of flattening both into the fill.
    if (!dark && value > levels.x) {
        float2 dy = float2(0.0, probe);
        float edge = 1.0 - min(dock.eval(p - dy * 1.35).a, dock.eval(p + dy * 1.35).a);
        float shoulder = 1.0 - min(dock.eval(p - dy * 5.0).a, dock.eval(p + dy * 5.0).a);
        float excess = value - levels.x;
        float gloss = smoothstep(0.05, 0.85, edge) * smoothstep(4.0, 20.0, excess);
        // Only shade the brightened base. The lifted lens already has falloff.
        float falloff = smoothstep(0.0, 10.0, excess) * (1.0 - smoothstep(12.0, 22.0, excess));
        rgb -= neutral * shoulder * falloff * (18.0 / 255.0);
        rgb = mix(rgb, float3(1.0), neutral * gloss);
    }
    return half4(clamp(rgb, 0.0, 1.0) * pixel.a, pixel.a);
}
"""
