package com.monetcarlos.monetsu.manager

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.spring
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.GraphicsLayerScope
import androidx.compose.ui.graphics.graphicsLayer

internal const val DIALOG_ENTRANCE_MS = 230

internal fun GraphicsLayerScope.applyDialogEntrance(visibility: Float) {
    val remaining = 1f - visibility
    scaleX = 1f - .12f * remaining
    scaleY = scaleX
    alpha = (visibility * 1.4f).coerceIn(0f, 1f)
}

@Composable
internal fun rememberDialogEntrance(): State<Float> {
    val entrance = remember { Animatable(0f) }
    LaunchedEffect(entrance) {
        entrance.animateTo(1f, spring(.86f, 242f))
    }
    return entrance.asState()
}

internal fun Modifier.dialogEntrance(entrance: State<Float>): Modifier = graphicsLayer {
    applyDialogEntrance(entrance.value)
}
