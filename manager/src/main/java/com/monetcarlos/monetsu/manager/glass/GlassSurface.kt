package com.monetcarlos.monetsu.manager.glass

import android.graphics.ColorMatrix
import android.graphics.ColorMatrixColorFilter
import android.graphics.RenderEffect
import android.graphics.Shader
import android.os.Build
import androidx.compose.runtime.Composable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.draw.innerShadow
import androidx.compose.ui.geometry.isSpecified
import androidx.compose.ui.graphics.ClipOp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.GraphicsLayerScope
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.addOutline
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.shadow.Shadow
import com.kyant.backdrop.Backdrop
import com.kyant.backdrop.BackdropEffectScope
import com.kyant.backdrop.backdrops.rememberCanvasBackdrop
import com.kyant.backdrop.drawPlainBackdrop
import com.monetcarlos.monetsu.manager.paper
import kotlin.math.ceil

// Compose 1.10 uses explicit captures. Never read from a layer containing the control itself.
internal typealias GlassEffects = BackdropEffectScope
internal val LocalGlassBackground = staticCompositionLocalOf<Backdrop?> { null }

@Composable
internal fun solidGlassBackground(color: Color) = rememberCanvasBackdrop { drawRect(color) }

@Composable
internal fun currentGlassBackground(): Backdrop = LocalGlassBackground.current ?: solidGlassBackground(paper())

internal fun GlassEffects.vibrancy() {
    renderEffect = RenderEffect.createColorFilterEffect(vibrantColor)
}

internal fun GlassEffects.blur(radius: Float) {
    if (radius <= 0f) return
    padding = ceil(radius)
    val input = renderEffect
    renderEffect = if (input == null) {
        RenderEffect.createBlurEffect(radius, radius, Shader.TileMode.CLAMP)
    } else {
        RenderEffect.createBlurEffect(radius, radius, input, Shader.TileMode.CLAMP)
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
    backdrop: Backdrop,
    effects: (GlassEffects.() -> Unit)? = null,
    reflection: (() -> Float)? = null,
    shadow: Shadow? = null,
    inside: Shadow? = null,
    transform: (GraphicsLayerScope.() -> Unit)? = null,
    onDrawSurface: (DrawScope.() -> Unit)? = null
): Modifier {
    var result = this
    if (transform != null) result = result.graphicsLayer(block = transform)
    if (shadow != null) result = result.outerGlassShadow(shape, shadow)
    result = result.drawPlainBackdrop(
        backdrop = backdrop,
        shape = { shape },
        effects = {
            if (size.isSpecified && !size.isEmpty()) effects?.invoke(this)
        },
        onDrawSurface = onDrawSurface
    )
    if (inside != null) result = result.innerShadow(shape, inside)
    if (reflection != null && Build.VERSION.SDK_INT >= 33) {
        result = result.glassReflection(shape, reflection)
    }
    return result
}
