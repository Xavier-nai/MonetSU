package com.monetcarlos.monetsu.manager

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import com.kyant.shapes.RoundedRectangle
import com.monetcarlos.monetsu.manager.glass.*

@Composable
internal fun GlassPanel(
    modifier: Modifier = Modifier,
    opaque: Boolean = false,
    alert: Boolean = true,
    content: @Composable BoxScope.() -> Unit,
) {
    val dark = isSystemInDarkTheme()
    val radius = if (alert) 34.dp else 38.dp
    val shape = RoundedRectangle(radius)
    val surface = if (dark) Color(0xFF1C1C1E) else Color.White
    val tint = surface.copy(alpha = when {
        opaque -> 1f
        alert -> if (dark) .76f else .73f
        dark -> .69f
        else -> .56f
    })
    Box(modifier.fillMaxWidth().glassSurface(
            shape = shape,
            shadow = Shadow(radius = 18.dp, offset = DpOffset(0.dp, 6.dp),
                color = Color.Black.copy(if (alert) .16f else .11f)),
            effects = {
                vibrancy()
                blur(if (alert) 20.dp.toPx() else 28.dp.toPx())
                lens(12.dp.toPx(), 17.dp.toPx(), radius.toPx())
            },
            onDrawSurface = { drawRect(tint) }
        ).hdrOptionFill(LocalGlassHdr.current).drawWithCache {
            val edge = shape.createOutline(size, layoutDirection, this)
            val bright = Color.White.copy(if (dark) .26f else .8f)
            val sides = Color.Black.copy(if (dark) .30f else .18f)
            val light = Brush.verticalGradient(0f to bright, .20f to sides, .80f to sides, 1f to bright)
            val rim = Stroke(1.3.dp.toPx())
            onDrawBehind { drawOutline(edge, light, style = rim) }
        }, content = content)
}
