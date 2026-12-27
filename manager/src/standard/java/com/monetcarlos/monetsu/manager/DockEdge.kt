package com.monetcarlos.monetsu.manager

import androidx.compose.runtime.Composable

// Stock UIKit draws its own rim and has no LocalTabBarEdge.
@Composable
internal fun DockEdge(@Suppress("UNUSED_PARAMETER") dark: Boolean, content: @Composable () -> Unit) {
    content()
}
