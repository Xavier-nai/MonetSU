package com.monetcarlos.monetsu.manager

import android.view.WindowManager
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.DialogWindowProvider
import com.kyant.backdrop.Backdrop
import com.kyant.backdrop.backdrops.layerBackdrop
import com.kyant.backdrop.backdrops.rememberLayerBackdrop
import com.kyant.shapes.RoundedRectangle
import com.monetcarlos.monetsu.manager.glass.*

/** Separate dialog windows cannot read the activity's Compose layers. */
@Composable
private fun windowBackdrop(): Backdrop {
    val window = (LocalView.current.parent as? DialogWindowProvider)?.window
    val radius = with(LocalDensity.current) { 20.dp.roundToPx() }
    DisposableEffect(window, radius) {
        if (window != null) {
            window.setDimAmount(.32f)
            window.addFlags(WindowManager.LayoutParams.FLAG_BLUR_BEHIND)
            window.attributes = window.attributes.apply { blurBehindRadius = radius }
        }
        onDispose { window?.clearFlags(WindowManager.LayoutParams.FLAG_BLUR_BEHIND) }
    }
    return solidGlassBackground(Color.Transparent)
}

@Composable
internal fun GlassPanel(
    modifier: Modifier = Modifier,
    backdrop: Backdrop = windowBackdrop(),
    alert: Boolean = true,
    content: @Composable BoxScope.() -> Unit,
) {
    val dark = isSystemInDarkTheme()
    val radius = if (alert) 34.dp else 38.dp
    val shape = RoundedRectangle(radius)
    val surface = if (dark) Color(0xFF1C1C1E) else Color.White
    val tint = surface.copy(alpha = when {
        alert -> if (dark) .76f else .73f
        dark -> .69f
        else -> .56f
    })
    val panel = rememberLayerBackdrop()
    Box(modifier.fillMaxWidth().outerGlassShadow(shape,
        Shadow(radius = 18.dp, offset = DpOffset(0.dp, 6.dp),
            color = Color.Black.copy(if (alert) .16f else .11f))).clip(shape)) {
        // Capture only the finished material. Buttons can sample it without recording themselves.
        Box(Modifier.matchParentSize().layerBackdrop(panel).glassSurface(
            shape = shape,
            backdrop = backdrop,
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
        })
        CompositionLocalProvider(LocalGlassBackground provides panel) { content() }
    }
}
