package com.monetcarlos.monetsu.manager.glass

import android.graphics.ColorMatrix
import android.graphics.ColorMatrixColorFilter
import android.graphics.RenderEffect
import android.graphics.RuntimeShader
import android.graphics.Shader
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.draw.innerShadow
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.geometry.isSpecified
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.isSpecified
import androidx.compose.ui.graphics.layer.drawLayer
import androidx.compose.ui.graphics.ClipOp
import androidx.compose.ui.graphics.GraphicsLayerScope
import androidx.compose.ui.graphics.LayerOutsets
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.addOutline
import androidx.compose.ui.graphics.asComposeRenderEffect
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Density
import kotlin.math.ceil

/** Per-surface Android filters. Compose owns capture, placement and invalidation. */
internal class GlassEffects(density: Density) : Density by density {
    var size: Size = Size.Zero
        private set
    var padding = 0f
    var renderEffect: RenderEffect? = null
    private val shaders = mutableMapOf<String, RuntimeShader>()

    @RequiresApi(33)
    fun obtainRuntimeShader(key: String, source: String): RuntimeShader =
        shaders.getOrPut(key) { RuntimeShader(source) }

    fun vibrancy() {
        renderEffect = RenderEffect.createColorFilterEffect(vibrantColor)
    }

    fun blur(radius: Float) {
        if (radius <= 0f) return
        padding = ceil(radius)
        val input = renderEffect
        renderEffect = if (input == null) {
            RenderEffect.createBlurEffect(radius, radius, Shader.TileMode.CLAMP)
        } else {
            RenderEffect.createBlurEffect(radius, radius, input, Shader.TileMode.CLAMP)
        }
    }

    fun prepare(bounds: Size, block: GlassEffects.() -> Unit) {
        size = bounds
        padding = 0f
        renderEffect = null
        if (size.isSpecified && !size.isEmpty()) block()
    }

    fun configure(layer: GraphicsLayerScope, block: GlassEffects.() -> Unit) {
        prepare(layer.size, block)
        // Android shaders use pixel coordinates relative to the expanded buffer.
        layer.outsets = if (padding > 0f) LayerOutsets(padding.toDp()) else LayerOutsets.Zero
        layer.backdropRenderEffect = renderEffect?.asComposeRenderEffect()
    }
}

private val vibrantColor by lazy {
    ColorMatrixColorFilter(ColorMatrix().apply { setSaturation(1.5f) })
}

// A normal dropShadow fills the shape before the backdrop is sampled. For glass
// that darkens the entire face. Draw Compose's shadow only outside the finished layer.
internal fun Modifier.outerGlassShadow(shape: Shape, shadow: Shadow) = drawWithCache {
    val painter = obtainShadowContext().createDropShadowPainter(shape, shadow)
    val outline = shape.createOutline(size, layoutDirection, this)
    val face = Path().apply { addOutline(outline) }
    onDrawWithContent {
        drawContent()
        if (shadow.alpha > 0f) clipPath(face, ClipOp.Difference) {
            with(painter) { draw(size) }
        }
    }
}

/** Only the pixels behind the layer are filtered. Labels and highlights stay sharp. */
@Composable
internal fun Modifier.glassSurface(
    shape: Shape,
    effects: (GlassEffects.() -> Unit)? = null,
    reflection: (() -> Float)? = null,
    shadow: Shadow? = null,
    inside: Shadow? = null,
    transform: (GraphicsLayerScope.() -> Unit)? = null,
    solidBackdrop: Color = Color.Unspecified,
    onDrawSurface: (DrawScope.() -> Unit)? = null
): Modifier {
    val density = LocalDensity.current
    val filters = remember(density) { GlassEffects(density) }
    var result = this
    if (transform != null) result = result.graphicsLayer(block = transform)
    if (shadow != null) result = result.outerGlassShadow(shape, shadow)
    result = result.graphicsLayer {
        this.shape = shape
        clip = true
        if (effects != null && !solidBackdrop.isSpecified) filters.configure(this, effects)
    }
    if (effects != null && solidBackdrop.isSpecified) {
        // A uniform card has no moving detail to sample. Filter its own pixels
        // in isolation so unrelated window redraws cannot darken the button.
        result = result.drawWithCache {
            val layer = obtainGraphicsLayer()
            filters.prepare(size, effects)
            layer.renderEffect = filters.renderEffect?.asComposeRenderEffect()
            layer.record { drawRect(solidBackdrop) }
            onDrawBehind { drawLayer(layer) }
        }
    }
    if (onDrawSurface != null) result = result.drawBehind(onDrawSurface)
    if (inside != null) result = result.innerShadow(shape, inside)
    if (reflection != null && Build.VERSION.SDK_INT >= 33) {
        result = result.glassReflection(shape, reflection)
    }
    return result
}
