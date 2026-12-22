/*
 * Copyright 2025 Kyant
 * Licensed under the Apache License, Version 2.0.
 * See manager/src/main/assets/licenses/AndroidLiquidGlass.txt.
 * Source: Kyant0/AndroidLiquidGlass, catalog/components/LiquidBottomTabs.kt @ 28df770f.
 * Kesu adaptation: separate the floating bar, lifted glass and foreground symbols.
 */
package com.monetcarlos.monetsu.manager.glass

import android.graphics.ColorMatrixColorFilter
import android.graphics.RenderEffect
import android.os.Build
import android.os.SystemClock
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.kyant.backdrop.Backdrop
import com.kyant.backdrop.backdrops.layerBackdrop
import com.kyant.backdrop.backdrops.rememberCombinedBackdrop
import com.kyant.backdrop.backdrops.rememberLayerBackdrop
import com.kyant.shapes.Capsule
import kotlin.math.roundToInt
import kotlinx.coroutines.delay

private val DockBlurRadius = 5.dp
internal val DockShape = Capsule()
private val LensSpring = spring<Float>(dampingRatio = 1f, stiffness = LensStiffness, visibilityThreshold = .001f)

@Composable
internal fun LiquidBottomTabs(
    selectedTabIndex: Int,
    onTabSelected: (index: Int) -> Unit,
    tabsCount: Int,
    backdrop: Backdrop,
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.(index: Int, tint: Color) -> Unit
) {
    val bar = rememberLayerBackdrop()
    val glassAndPage = rememberCombinedBackdrop(backdrop, bar)
    val light = !isSystemInDarkTheme()
    val ink = if (light) Color(0xFF17171A) else Color(0xFFF5F5F5)
    val accent = if (light) Color(0xFF0B82F6) else Color(0xFF1396FC)
    val fallback = if (Build.VERSION.SDK_INT < 33) glassFallback(light) else Color.Transparent
    val restingEffect = remember(light) {
        RenderEffect.createColorFilterEffect(ColorMatrixColorFilter(dockSelectionMatrix(light)))
    }
    val dockShadow = remember(light) {
        Shadow(radius = 14.dp, offset = DpOffset(0.dp, 4.dp),
            color = Color.Black.copy(alpha = if (light) .055f else .18f))
    }

    BoxWithConstraints(modifier.height(64.dp), contentAlignment = Alignment.Center) {
        val density = LocalDensity.current
        val rtl = LocalLayoutDirection.current == LayoutDirection.Rtl
        val geometry = remember(constraints.maxWidth, density, tabsCount, rtl) {
            DockGeometry(constraints.maxWidth, density.density, tabsCount, rtl)
        }
        val warp = remember(geometry) {
            if (Build.VERSION.SDK_INT >= 33) DockContentWarp(geometry, density.density) else null
        }
        val select by rememberUpdatedState(onTabSelected)
        var tracking by remember(geometry) { mutableStateOf<Float?>(null) }
        var holdUntil by remember(geometry) { mutableLongStateOf(0L) }
        // A short tap still lifts the lens. Long drags can settle immediately on release.
        LaunchedEffect(holdUntil) {
            if (holdUntil > 0L) {
                delay(holdUntil - SystemClock.uptimeMillis())
                holdUntil = 0L
            }
        }
        val lift by animateFloatAsState(
            if (tracking != null || holdUntil > 0L) 1f else 0f, LensSpring, label = "Dock lift"
        )
        val visible = selectedTabIndex >= 0 || tracking != null
        val targetPosition = tracking ?: selectedTabIndex.coerceAtLeast(0).toFloat()
        val position by animateFloatAsState(targetPosition, LensSpring, label = "Dock position")
        val lens = Modifier
            .width(with(density) { geometry.lensWidth.toDp() })
            .height(56.dp)
            .graphicsLayer { translationX = geometry.offset(position, lift) }

        // Reserve real pixels for the lifted rim and shadow outside the 64 dp hit area.
        val margin = 36.dp
        val composite = Modifier.requiredSize(maxWidth + margin * 2, 64.dp + margin * 2)
            .graphicsLayer {
                renderEffect = if (Build.VERSION.SDK_INT >= 33 && lift > 0f)
                    warp?.effect(position, lift, size.width, size.height, composite = true) else null
            }
            .padding(margin)
        Box(composite, contentAlignment = Alignment.Center) {
            Box(Modifier.matchParentSize()
                .layerBackdrop(bar)
                .glassSurface(
                    shape = DockShape,
                    backdrop = backdrop,
                    effects = {
                        vibrancy()
                        blur(DockBlurRadius.toPx())
                        lens(24.dp.toPx(), 24.dp.toPx())
                        playbackGlass(light)
                    },
                    reflection = { 1f },
                    shadow = dockShadow,
                    transform = {
                        scaleX = geometry.barScaleX(lift)
                        scaleY = geometry.barScaleY(lift)
                    },
                    onDrawSurface = {
                        drawRect(fallback)
                        // On black, the whole bar rises from #202020 to #303030 together.
                        if (!light) drawRect(Color.White, alpha = (16f / 223f) * lift)
                    }
                )
                .glassEdge(light)
                .hdrGlassHighlight(LocalGlassHdr.current)
            )

            // The two lenses sample the bar below them, before either row of symbols.
            // Skip the resting capture entirely once the moving lens is up.
            if (visible && lift < 1f) {
                Box(lens.graphicsLayer { alpha = 1f - lift }
                    .glassSurface(DockShape, bar, effects = { renderEffect = restingEffect }))
            }
            if (visible && lift > 0f) {
                Box(lens
                    .glassSurface(
                        shape = DockShape,
                        backdrop = glassAndPage,
                        effects = { refractDockEdge(geometry, lift) },
                        reflection = { lift * (if (light) .25f else .75f) },
                        shadow = Shadow(radius = (4f + 4f * lift).dp, offset = DpOffset(0.dp, (1f + 3f * lift).dp),
                            color = Color.Black.copy(alpha = if (light) .075f else .25f),
                            alpha = lift),
                        // Keep the vertical offset fixed while the lens grows.
                        inside = Shadow(radius = 3.dp, offset = DpOffset(0.dp, (7f / geometry.lensScaleY(lift)).dp),
                            color = Color.Black, alpha = .06f * lift),
                        transform = {
                            scaleX = geometry.lensScaleX(lift)
                            scaleY = geometry.lensScaleY(lift)
                        }
                    )
                )
            }

            // Pointer coordinates stay in the unscaled bar. Keyboard and accessibility
            // activation continue to use the individual tabs' click actions.
            val gestures = Modifier
                .pointerInput(geometry) {
                    awaitEachGesture {
                        val down = awaitFirstDown(requireUnconsumed = false, pass = PointerEventPass.Initial)
                        val anchor = geometry.indexAt(down.position.x, lift)
                        holdUntil = down.uptimeMillis + LensHangMillis
                        tracking = anchor.toFloat()
                        down.consume()
                        try {
                            while (true) {
                                val event = awaitPointerEvent(PointerEventPass.Initial)
                                val change = event.changes.firstOrNull { it.id == down.id } ?: break
                                if (change.isConsumed) break
                                val delta = change.position.x - down.position.x
                                val target = geometry.dragPosition(anchor, delta, lift)
                                change.consume()
                                if (!change.pressed) {
                                    val margin = viewConfiguration.touchSlop
                                    if (change.position.x in -margin..(size.width + margin) &&
                                        change.position.y in -margin..(size.height + margin)) {
                                        select(target.roundToInt())
                                    }
                                    break
                                }
                                tracking = target
                            }
                        } finally {
                            tracking = null
                        }
                    }
                }

            // Two linked appearances, one layout and one set of accessible actions.
            // The visible boundary follows the animated lens even during a fast reversal.
            repeat(if (visible) 2 else 1) { pass ->
                val selectedContent = pass == 1
                val tint = if (selectedContent) accent else ink
                val projection = if (selectedContent && Build.VERSION.SDK_INT >= 33) {
                    Modifier.graphicsLayer {
                        renderEffect = warp?.effect(position, lift, size.width, size.height, composite = false)
                    }
                } else Modifier
                Row(Modifier.matchParentSize()
                    .then(if (selectedContent) Modifier.clearAndSetSemantics {} else gestures)
                    .then(if (visible) Modifier.tabAperture(geometry, { position }, { lift }, selectedContent) else Modifier)
                    .then(projection)
                    .padding(horizontal = 9.dp)
                ) {
                    repeat(tabsCount) { index ->
                        LiquidBottomTab(index, geometry, { lift }, selectedContent,
                            isSelected = index == selectedTabIndex, onClick = { select(index) }
                        ) { content(index, tint) }
                    }
                }
            }
        }
        // The rim belongs to the glass surface and is not a source for dispersion.
        if (visible) Box(lens.graphicsLayer {
            scaleX = geometry.lensScaleX(lift)
            scaleY = geometry.lensScaleY(lift)
        }.glassEdge(light) { lift }.hdrGlassHighlight(LocalGlassHdr.current) { lift })
    }
}
