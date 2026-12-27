package com.monetcarlos.monetsu.manager

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.unit.Density
import com.monetcarlos.monetsu.manager.glass.DockSpec
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.monetcarlos.monetsu.manager.glass.progressiveEdgeBackdrop

internal class DockLayer(
    val source: Modifier,
    val draw: @Composable (Int, List<DockTab>, (Int) -> Unit) -> Unit,
)

/** Insets are scroll padding, so content continues to draw behind the blurred bars. */
@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun ScrollViewport(
    dock: (@Composable (DockLayer?) -> Unit)? = null,
    header: (@Composable () -> Unit)? = null,
    content: @Composable (top: Dp, bottom: Dp) -> Unit,
) {
    val scene = canvasColor()
    val safeDrawing = WindowInsets.safeDrawing.union(WindowInsets.systemBarsIgnoringVisibility)
    val top = safeDrawing.asPaddingValues().calculateTopPadding()
    val navigation = WindowInsets.navigationBarsIgnoringVisibility.union(WindowInsets.mandatorySystemGestures)
        .only(WindowInsetsSides.Bottom).asPaddingValues().calculateBottomPadding()
    val keyboard = WindowInsets.ime.asPaddingValues().calculateBottomPadding() > navigation
    val dockVisible = dock != null && !keyboard
    val bottom = if (keyboard) 0.dp else navigation
    var headerHeightPx by remember { mutableIntStateOf(0) }
    val headerHeight = if (header == null) 0.dp else with(LocalDensity.current) { headerHeightPx.toDp() }
    val topPadding = top + headerHeight

    BoxWithConstraints(
        Modifier.fillMaxSize().background(scene)
            .windowInsetsPadding(safeDrawing.only(WindowInsetsSides.Horizontal))
            .imePadding()
    ) {
        val layer = if (dockVisible) rememberDockLayer() else null
        val scale = DockSpec.scale(maxWidth.value)
        val dockBottom = maxOf(navigation, (DockSpec.BottomGap * scale).dp)
        val listBottom = if (dockVisible) dockBottom + ((DockSpec.BarHeight + DockSpec.TopGap) * scale).dp
            else bottom + 18.dp
        Box(Modifier.matchParentSize().then(layer?.source ?: Modifier).background(scene)) {
            content(topPadding, listBottom)
            // Attenuate saturated controls as they scroll behind the transparent bar.
            if (layer != null) {
                val fade = remember(scene) {
                    Brush.verticalGradient(0f to scene.copy(alpha = 0f),
                        .38f to scene.copy(alpha = .54f), 1f to scene.copy(alpha = .78f))
                }
                Box(Modifier.align(Alignment.BottomCenter).fillMaxWidth()
                    .height(listBottom + 12.dp).background(fade))
            }
        }
        Box(
            Modifier.align(Alignment.TopCenter).fillMaxWidth().height(topPadding + 18.dp)
                .progressiveEdgeBackdrop(scene)
        )
        if (header != null) {
            Box(
                Modifier.align(Alignment.TopCenter).fillMaxWidth()
                    .padding(top = top + 18.dp)
                    .onSizeChanged { headerHeightPx = it.height },
            ) { header() }
        }
        if (!keyboard && !dockVisible) {
            Box(
                Modifier.align(Alignment.BottomCenter).fillMaxWidth()
                    .height(bottom + 12.dp)
                    .progressiveEdgeBackdrop(scene, bottom = true)
            )
        }
        if (dockVisible && dock != null) {
            // Scale only the dock. Draw, layout, shader coordinates and pointer
            // hit testing all share the same density. System insets stay in window dp.
            val windowDensity = LocalDensity.current
            val dockDensity = remember(windowDensity, scale) {
                Density(windowDensity.density * scale, windowDensity.fontScale)
            }
            Box(Modifier.align(Alignment.BottomCenter).centeredSafeSides().padding(bottom = dockBottom)) {
                CompositionLocalProvider(LocalDensity provides dockDensity) { dock(layer) }
            }
        }
    }
}
