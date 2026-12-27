package com.monetcarlos.monetsu.manager

import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import com.monetcarlos.monetsu.manager.glass.glassEdge
import com.monetcarlos.monetsu.manager.glass.glassReflection
import dev.lumaglass.ContinuousCapsuleShape
import dev.lumaglass.LocalTabBarEdge

@RequiresApi(33)
@Composable
internal fun DockEdge(dark: Boolean, content: @Composable () -> Unit) {
    // Record the button finish with the base, before the lens samples it.
    val edge = remember(dark) {
        val shape = ContinuousCapsuleShape
        Modifier.clip(shape).glassReflection(shape) { 1f }.glassEdge(!dark, shape = shape)
    }
    CompositionLocalProvider(LocalTabBarEdge provides edge, content = content)
}
