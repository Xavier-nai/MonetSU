package com.monetcarlos.monetsu.manager

import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.graphics.layer.GraphicsLayer
import androidx.compose.ui.graphics.layer.drawLayer
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInRoot
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import com.kyant.shapes.RoundedRectangle
import com.monetcarlos.monetsu.manager.glass.*

@Composable
internal fun GlassPanel(
    modifier: Modifier = Modifier,
    opaque: Boolean = false,
    alert: Boolean = true,
    source: GraphicsLayer? = null,
    content: @Composable BoxScope.() -> Unit,
) {
    val dark = isSystemInDarkTheme()
    val radius = if (alert) 34.dp else 38.dp
    val shape = RoundedRectangle(radius)
    val surface = paper()
    val tint = surface.copy(alpha = when {
        opaque -> 1f
        alert -> if (dark) .76f else .73f
        dark -> .69f
        else -> .56f
    })
    Box(modifier.fillMaxWidth()
        .outerGlassShadow(shape, Shadow(radius = 18.dp, offset = DpOffset(0.dp, 6.dp),
            color = Color.Black.copy(if (alert) .16f else .11f)))
        .clip(shape)
        .panelBackdrop(source, alert, radius, tint)
        .drawWithCache {
            val edge = shape.createOutline(size, layoutDirection, this)
            val bright = Color.White.copy(if (dark) .26f else .8f)
            val sides = Color.Black.copy(if (dark) .30f else .18f)
            val light = Brush.verticalGradient(0f to bright, .20f to sides, .80f to sides, 1f to bright)
            val rim = Stroke(1.3.dp.toPx())
            onDrawBehind { drawOutline(edge, light, style = rim) }
        }, content = content)
}

// A separate dialog window gets its blur from WindowManager. In the activity,
// filter an explicit crop of the page so the animated layer can't hide the backdrop.
@Composable
private fun Modifier.panelBackdrop(
    source: GraphicsLayer?, alert: Boolean, radius: Dp, tint: Color,
): Modifier {
    if (source == null) return background(tint)
    var origin by remember(source) { mutableStateOf(Offset.Zero) }
    return onGloballyPositioned { origin = it.positionInRoot() }.drawWithCache {
        val filters = GlassEffects(this)
        filters.prepare(size) {
            vibrancy()
            blur(if (alert) 20.dp.toPx() else 28.dp.toPx())
            lens(12.dp.toPx(), 17.dp.toPx(), radius.toPx())
        }
        val pad = filters.padding
        val bounds = IntSize((size.width + 2 * pad).toInt(), (size.height + 2 * pad).toInt())
        val layer = obtainGraphicsLayer()
        layer.renderEffect = filters.renderEffect?.asComposeRenderEffect()
        onDrawBehind {
            if (source.size == IntSize.Zero || !drawContext.canvas.nativeCanvas.isHardwareAccelerated) {
                drawRect(tint.copy(alpha = 1f))
                return@onDrawBehind
            }
            layer.record(size = bounds) {
                translate(pad - origin.x, pad - origin.y) { drawLayer(source) }
                drawRect(Color.Black, alpha = DIALOG_DIM)
            }
            translate(-pad, -pad) { drawLayer(layer) }
            drawRect(tint)
        }
    }
}
