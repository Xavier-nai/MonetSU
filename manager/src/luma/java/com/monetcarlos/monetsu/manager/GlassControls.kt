package com.monetcarlos.monetsu.manager

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.layout
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.offset
import com.monetcarlos.monetsu.manager.glass.LiquidToggle
import dev.lumaglass.ContinuousCapsuleShape
import dev.lumaglass.GlassBackdrop
import dev.lumaglass.glassSource
import dev.lumaglass.rememberGlassBackdrop
import dev.lumaglass.uikit.UISegmentedControl
import dev.lumaglass.uikit.UISwitch

@Composable
internal fun GlassSwitch(checked: Boolean, title: String, optimistic: Boolean, onChange: (Boolean) -> Unit) {
    if (Build.VERSION.SDK_INT >= 33) {
        // The 28 dp switch is centered inside a 48 dp touch target.
        ControlSurface(paper(), railInset = 10.dp) { backdrop ->
            UISwitch(
                backdrop = backdrop,
                checked = checked,
                onCheckedChange = onChange,
                modifier = Modifier.semantics { contentDescription = title },
                dark = isSystemInDarkTheme(),
            )
        }
    } else {
        LiquidToggle(checked, enabled = true, onCheckedChange = onChange, label = title, optimistic = optimistic)
    }
}

@Composable
internal fun GlassSegments(labels: List<String>, index: Int, onChange: (Int) -> Unit) {
    if (Build.VERSION.SDK_INT >= 33) {
        ControlSurface(canvasColor()) { backdrop ->
            UISegmentedControl(backdrop, labels, index, onChange, dark = isSystemInDarkTheme())
        }
    } else {
        LiquidSegments(labels, index, onChange)
    }
}

@RequiresApi(33)
@Composable
private fun ControlSurface(
    color: Color,
    railInset: Dp = 0.dp,
    content: @Composable (GlassBackdrop) -> Unit,
) {
    // A raised lens samples beyond the rail. Record opaque pixels around it, but
    // only paint inside the rail. Never sample the dock layer containing this lens.
    val backdrop = rememberGlassBackdrop()
    Box {
        Box(
            Modifier.matchParentSize()
                .padding(vertical = railInset)
                .clip(ContinuousCapsuleShape)
                .layout { measurable, constraints ->
                    val pad = 24.dp.roundToPx()
                    val surface = measurable.measure(constraints.offset(pad * 2, pad * 2))
                    layout(constraints.maxWidth, constraints.maxHeight) {
                        surface.place(-pad, -pad)
                    }
                }
                .glassSource(backdrop)
                .background(color)
        )
        content(backdrop)
    }
}
