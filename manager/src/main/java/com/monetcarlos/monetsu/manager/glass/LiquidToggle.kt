/*
 * Copyright 2025 Kyant
 * Licensed under the Apache License, Version 2.0.
 * See manager/src/main/assets/licenses/AndroidLiquidGlass.txt.
 * Kesu adaptation of the 1.0.6 catalog's LiquidToggle with a labeled, accessible row.
 */
package com.monetcarlos.monetsu.manager.glass

import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.draggable
import androidx.compose.foundation.gestures.rememberDraggableState
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.selection.toggleable
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.kyant.backdrop.backdrops.layerBackdrop
import com.kyant.backdrop.backdrops.rememberLayerBackdrop
import com.kyant.shapes.Capsule

@Composable
internal fun LiquidToggle(
    checked: Boolean,
    enabled: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    label: String,
) {
    val track = rememberLayerBackdrop()
    val dark = isSystemInDarkTheme()
    val accentColor = if (dark) Color(0xFF30D158) else Color(0xFF34C759)
    val trackColor = if (dark) Color(0xFF787880).copy(alpha = .36f)
        else Color(0xFF787878).copy(alpha = .2f)
    val rtl = LocalLayoutDirection.current == LayoutDirection.Rtl
    // DesignLibrary.Switch.preferredContentSize for the phone is 68 × 30.
    val dragWidth = with(LocalDensity.current) { 22.dp.toPx() }
    val target = if (checked) 1f else 0f
    val scope = rememberCoroutineScope()
    val animation = remember(scope) {
        DampedDragAnimation(
            animationScope = scope,
            initialValue = target,
            valueRange = 0f..1f,
            visibilityThreshold = .001f,
            initialScale = 1f,
            pressedScale = 1.30f,
        )
    }
    val interactions = remember { MutableInteractionSource() }
    val pressed by interactions.collectIsPressedAsState()
    var dragging by remember { mutableStateOf(false) }
    var fraction by remember { mutableFloatStateOf(target) }
    val dragState = rememberDraggableState { distance ->
        fraction = (fraction + distance / dragWidth).coerceIn(0f, 1f)
        animation.updateValue(fraction)
    }
    // A permission change can fail or wait for confirmation. Always settle on the reported state.
    LaunchedEffect(target, dragging) {
        if (!dragging && animation.targetValue != target) animation.animateToValue(target)
    }
    LaunchedEffect(pressed, dragging) {
        if (pressed || dragging) animation.press() else animation.release()
    }

    Row(
        Modifier.heightIn(min = 48.dp)
            .toggleable(
                value = checked,
                interactionSource = interactions,
                indication = null,
                enabled = enabled,
                role = Role.Switch,
                onValueChange = onCheckedChange,
            )
            .semantics { contentDescription = label },
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            Modifier.heightIn(min = 48.dp)
                .draggable(
                    state = dragState,
                    orientation = Orientation.Horizontal,
                    enabled = enabled,
                    reverseDirection = rtl,
                    onDragStarted = {
                        fraction = animation.value
                        dragging = true
                    },
                    onDragStopped = {
                        dragging = false
                        val selected = fraction >= .5f
                        onCheckedChange(selected)
                    },
                )
                .alpha(if (enabled) 1f else .48f),
            contentAlignment = Alignment.CenterStart,
        ) {
            Box(
                Modifier
                    .layerBackdrop(track)
                    .clip(Capsule())
                    .drawBehind { drawRect(lerp(trackColor, accentColor, animation.value)) }
                    .size(68.dp, 30.dp)
            )
            Box(
                Modifier
                    .graphicsLayer {
                        val position = 2.dp.toPx() + dragWidth * (if (dragging) fraction else animation.value)
                        translationX = if (rtl) -position else position
                    }
                    .controlLens(animation, ControlMaterial.Switch, Color.White, track)
                    .size(42.dp, 26.dp)
            )
        }
    }
}
