package com.monetcarlos.monetsu.manager

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection

/** Only inset foreground content. Backdrops and edge blur must span the entire window. */
@Composable
internal fun Modifier.centeredSafeSides(): Modifier {
    val safe = WindowInsets.safeDrawing
    return windowInsetsPadding(remember(safe) { CenteredSafeSides(safe) })
}

// Read insets during layout so a rotation or a moving system bar takes effect in the same frame.
internal class CenteredSafeSides(private val safe: WindowInsets) : WindowInsets {
    override fun getLeft(density: Density, layoutDirection: LayoutDirection) =
        maxOf(safe.getLeft(density, layoutDirection), safe.getRight(density, layoutDirection))

    override fun getRight(density: Density, layoutDirection: LayoutDirection) = getLeft(density, layoutDirection)
    override fun getTop(density: Density) = 0
    override fun getBottom(density: Density) = 0
}
