package com.monetcarlos.monetsu.manager

import androidx.compose.runtime.Composable
import com.monetcarlos.monetsu.manager.glass.LiquidToggle

@Composable
internal fun GlassSwitch(checked: Boolean, title: String, optimistic: Boolean, onChange: (Boolean) -> Unit) {
    LiquidToggle(checked, enabled = true, onCheckedChange = onChange, label = title, optimistic = optimistic)
}

@Composable
internal fun GlassSegments(labels: List<String>, index: Int, onChange: (Int) -> Unit) {
    LiquidSegments(labels, index, onChange)
}
