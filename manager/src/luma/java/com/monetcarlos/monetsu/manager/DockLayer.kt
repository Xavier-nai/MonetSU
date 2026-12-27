package com.monetcarlos.monetsu.manager

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.monetcarlos.monetsu.manager.glass.DockSpec
import dev.lumaglass.glassSource
import dev.lumaglass.rememberGlassBackdrop
import dev.lumaglass.uikit.UITab
import dev.lumaglass.uikit.UITabBar
import dev.lumaglass.uikit.UITabBarColors

@Composable
internal fun rememberDockLayer(): DockLayer? =
    if (Build.VERSION.SDK_INT >= 33) rememberLumaDock() else null

@RequiresApi(33)
@Composable
private fun rememberLumaDock(): DockLayer {
    val backdrop = rememberGlassBackdrop()
    val source = Modifier.glassSource(backdrop)
    return remember(source, backdrop) {
        DockLayer(source) { tab, tabs, choose ->
            key(tabs) {
                val dark = isSystemInDarkTheme()
                val colors = UITabBarColors.standard(dark)
                val selected = AccentPreference.color?.let { accent() } ?: colors.selectedIcon
                DockEdge(dark) {
                    UITabBar(
                        backdrop = backdrop,
                        items = tabs.map { item ->
                            UITab(stringResource(item.label)) { tint ->
                                Image(painterResource(item.icon), null, Modifier.size(24.dp),
                                    colorFilter = ColorFilter.tint(tint))
                            }
                        },
                        selectedIndex = tabs.indexOfFirst { it.page == tab }.coerceAtLeast(0),
                        onSelect = { index -> choose(tabs[index].page) },
                        modifier = Modifier.width(DockSpec.width(tabs.size).dp),
                        dark = dark,
                        colors = colors.copy(selectedIcon = selected, selectedTitle = selected),
                        selectedIcon = { index, tint ->
                            Image(painterResource(tabs[index].filledIcon), null, Modifier.size(24.dp),
                                colorFilter = ColorFilter.tint(tint))
                        },
                    )
                }
            }
        }
    }
}
