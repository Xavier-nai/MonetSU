package com.monetcarlos.monetsu.manager

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Density
import com.monetcarlos.monetsu.manager.glass.DockSpec
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.monetcarlos.monetsu.manager.glass.progressiveEdgeBackdrop

/** Insets are scroll padding, so content continues to draw behind the blurred bars. */
@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun ScrollViewport(
    dock: (@Composable () -> Unit)? = null,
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

    BoxWithConstraints(
        Modifier.fillMaxSize().background(scene)
            .windowInsetsPadding(safeDrawing.only(WindowInsetsSides.Horizontal))
            .imePadding()
    ) {
        val scale = DockSpec.scale(maxWidth.value)
        val dockBottom = maxOf(navigation, (DockSpec.BottomGap * scale).dp)
        val listBottom = if (dockVisible) dockBottom + ((DockSpec.BarHeight + DockSpec.TopGap) * scale).dp
            else bottom + 18.dp
        Box(Modifier.matchParentSize().background(scene)) {
            content(top, listBottom)
        }
        Box(
            Modifier.align(Alignment.TopCenter).fillMaxWidth().height(top + 18.dp)
                .progressiveEdgeBackdrop(scene)
        )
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
                CompositionLocalProvider(LocalDensity provides dockDensity, content = dock)
            }
        }
    }
}
