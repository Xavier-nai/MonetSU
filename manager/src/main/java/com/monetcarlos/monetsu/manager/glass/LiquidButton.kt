/*
 * Copyright 2025 Kyant
 * Licensed under the Apache License, Version 2.0.
 * See manager/src/main/assets/licenses/AndroidLiquidGlass.txt.
 * Kesu adaptation: namespace and disabled state.
 */
package com.monetcarlos.monetsu.manager.glass

import android.os.Build
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.isSpecified
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.compose.ui.util.lerp
import com.kyant.backdrop.Backdrop
import com.monetcarlos.monetsu.manager.canvasColor
import kotlin.math.tanh

@Composable
internal fun LiquidButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    backdrop: Backdrop = currentGlassBackground(),
    role: Role = Role.Button,
    surfaceColor: Color = Color.Unspecified,
    prominent: Boolean = false,
    content: @Composable RowScope.() -> Unit
) {
    val animationScope = rememberCoroutineScope()
    val darkTheme = isSystemInDarkTheme()
    val lightGlass = if (prominent || !surfaceColor.isSpecified || surfaceColor.alpha < .2f) !darkTheme
        else surfaceColor.luminance() > .5f

    val interactiveHighlight = remember(animationScope) {
        InteractiveHighlight(
            animationScope = animationScope
        )
    }

    Row(
        modifier
            .glassSurface(
                shape = GlassCapsule,
                backdrop = backdrop,
                effects = {
                    vibrancy()
                    blur(2.dp.toPx())
                    val depth = size.minDimension
                    val press = if (enabled) interactiveHighlight.pressProgress.coerceIn(0f, 1f) else 0f
                    // Use the button's own profile for both round icons and wide actions.
                    capsuleLens(depth * .18f, depth * lerp(.26f, .39f, press))
                    if (!surfaceColor.isSpecified || surfaceColor.alpha < .2f) {
                        playbackGlass(lightGlass)
                    }
                },
                reflection = { if (prominent) .72f else 1f },
                shadow = glassShadow(lightGlass),
                transform = if (enabled) {
                    {
                        val lift = interactiveHighlight.pressProgress * 3.dp.toPx()
                        val offset = interactiveHighlight.offset
                        translationX = lift * tanh(offset.x / size.width.coerceAtLeast(1f))
                        translationY = lift * tanh(offset.y / size.height.coerceAtLeast(1f))
                        scaleX = 1f + lift / size.width.coerceAtLeast(1f)
                        scaleY = 1f + lift / size.height.coerceAtLeast(1f)
                    }
                } else null,
                onDrawSurface = {
                    if (surfaceColor.isSpecified) {
                        drawRect(if (prominent) surfaceColor.copy(alpha = .94f) else surfaceColor)
                    } else if (Build.VERSION.SDK_INT < 33) {
                        drawRect(glassFallback(lightGlass))
                    }
                }
            )
            .glassEdge(lightGlass, if (prominent) GlassFinish.Prominent else GlassFinish.Regular)
            .hdrGlassHighlight(LocalGlassHdr.current)
            .clickable(
                enabled = enabled,
                interactionSource = null,
                indication = null,
                role = role,
                onClick = onClick
            )
            .then(
                if (enabled) {
                    Modifier
                        .then(
                            if (lightGlass && !prominent) interactiveHighlight.lightModifier
                            else interactiveHighlight.modifier
                        )
                        .then(interactiveHighlight.gestureModifier)
                } else {
                    Modifier
                }
            )
            .heightIn(min = 48.dp)
            .padding(horizontal = 10.dp),
        horizontalArrangement = Arrangement.spacedBy(4.dp, Alignment.CenterHorizontally),
        verticalAlignment = Alignment.CenterVertically,
        content = content
    )
}

@Composable
internal fun LiquidIconButton(label: String, onClick: () -> Unit, icon: @Composable () -> Unit) {
    LiquidButton(
        onClick = onClick,
        modifier = Modifier.size(48.dp).padding(2.dp).semantics { contentDescription = label },
        backdrop = solidGlassBackground(canvasColor())
    ) { icon() }
}
