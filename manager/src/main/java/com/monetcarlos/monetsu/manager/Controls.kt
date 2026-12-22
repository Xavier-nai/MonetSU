package com.monetcarlos.monetsu.manager

import androidx.annotation.DrawableRes
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.*
import androidx.compose.ui.platform.*
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.*
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.*
import com.kyant.shapes.RoundedRectangle
import com.monetcarlos.monetsu.manager.glass.*

@Composable internal fun ink() = colorResource(R.color.ink)
@Composable internal fun muted() = colorResource(R.color.muted)
@Composable internal fun accent() = colorResource(R.color.link)
@Composable internal fun paper() = colorResource(R.color.surface)
@Composable internal fun canvasColor() = colorResource(R.color.page)
internal val cardShape = RoundedRectangle(25.dp)

@Composable internal fun Label(value: String, size: Int = 16, color: Color = ink(),
    weight: FontWeight = FontWeight.Normal, modifier: Modifier = Modifier, lines: Int = Int.MAX_VALUE) =
    BasicText(value, modifier, style = TextStyle(color = color, fontSize = size.sp, lineHeight = (size * 1.36f).sp,
        fontWeight = weight), maxLines = lines, overflow = TextOverflow.Ellipsis)

@Composable internal fun Glyph(name: String, color: Color = ink(), side: Int = 23) {
    val context = LocalContext.current
    val glyph = remember(context,name) { StudioUi.Glyph(context, name, color.toArgb()) }
    val rtl = LocalLayoutDirection.current == LayoutDirection.Rtl
    Canvas(Modifier.size(side.dp)) {
        glyph.tint(color.toArgb())
        glyph.drawAt(drawContext.canvas.nativeCanvas, size.width, size.height, rtl)
    }
}

@Composable internal fun Tile(icon: String, color: Color) {
    Box(Modifier.size(36.dp).background(Brush.verticalGradient(listOf(lerp(color, Color.White, .19f),color)),
        RoundedCornerShape(11.dp)), contentAlignment = Alignment.Center) { Glyph(icon,Color.White,21) }
}

@Composable internal fun Block(modifier: Modifier = Modifier, content: @Composable ColumnScope.() -> Unit) {
    Column(
        modifier.fillMaxWidth().clip(cardShape).background(paper()),
        content = content,
    )
}

@Composable internal fun Rule() = Box(Modifier.padding(horizontal = 16.dp).fillMaxWidth().height(.6.dp)
    .background(colorResource(R.color.divider)))

@Composable
internal fun <T> FilterOptions(
    options: List<T>,
    selected: T,
    label: @Composable (T) -> String,
    onSelect: (T) -> Unit,
) {
    Row(
        Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()).selectableGroup(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        options.forEach { option ->
            val active = option == selected
            LiquidButton(
                onClick = { onSelect(option) },
                modifier = Modifier.semantics { this.selected = active },
                role = Role.RadioButton,
                prominent = active,
                surfaceColor = if (active) colorResource(R.color.primary_button) else ink().copy(.07f)
            ) {
                Label(label(option), 14, if (active) Color.White else ink(), FontWeight.Medium)
            }
        }
    }
}

@Composable
internal fun <T> SegmentedOptions(
    options: List<T>,
    selection: T,
    label: @Composable (T) -> String,
    onSelect: (T) -> Unit,
) {
    if (options.isEmpty()) return
    LiquidSegments(options.map { label(it) }, options.indexOf(selection).coerceAtLeast(0)) {
        onSelect(options[it])
    }
}

@Composable
internal fun StatusFilterButton(
    label: String,
    active: Boolean,
    description: String? = null,
    onClick: () -> Unit,
) {
    val color = if (active) accent() else ink()
    LiquidButton(
        onClick = onClick,
        modifier = Modifier.widthIn(max = 160.dp)
            .then(if (description != null) Modifier.semantics { contentDescription = description } else Modifier),
        surfaceColor = if (active) color.copy(.13f) else ink().copy(.07f)
    ) {
        Label(label, 13, color, FontWeight.Medium, Modifier.weight(1f, fill = false), lines = 2)
        Glyph("chevron_down", color, 14)
    }
}

@Composable
internal fun <T> ChoiceOptions(
    options: List<T>,
    selected: T,
    label: @Composable (T) -> String,
    onSelect: (T) -> Unit,
) {
    Column(Modifier.fillMaxWidth().selectableGroup()) {
        options.forEach { option ->
            val isSelected = option == selected
            Row(
                modifier = Modifier.fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .selectable(isSelected, role = Role.RadioButton) { onSelect(option) }
                    .padding(horizontal = 14.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Label(label(option), modifier = Modifier.weight(1f))
                if (isSelected) Glyph("check", accent(), 20)
            }
        }
    }
}

@Composable
internal fun Line(
    title: String,
    detail: String = "",
    click: () -> Unit
) {
    Row(
        Modifier.fillMaxWidth().clickable(onClick = click).padding(horizontal = 16.dp, vertical = 15.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Column(Modifier.weight(1f)) {
            Label(title,17,weight=FontWeight.Medium)
            if (detail.isNotBlank()) Label(detail,13,muted())
        }
        Glyph("chevron",colorResource(R.color.chevron),17)
    }
}

@Composable internal fun Action(text:String, modifier: Modifier=Modifier, primary:Boolean=false, danger:Boolean=false,
    solidBackdrop: Color = Color.Unspecified, click:()->Unit) {
    val preferred = primary && !danger
    val color = when {
        danger -> if (isSystemInDarkTheme()) Color(0xFFFF453A) else Color(0xFFFF3B30)
        preferred -> Color.White
        else -> ink()
    }
    LiquidButton(
        onClick = click,
        modifier = modifier,
        prominent = preferred,
        solidBackdrop = solidBackdrop,
        surfaceColor = if (preferred) colorResource(R.color.primary_button) else ink().copy(.07f),
    ) {
        BasicText(text, Modifier.padding(vertical = 8.dp), style = TextStyle(
            color = color, fontSize = 17.sp, lineHeight = 22.sp, textAlign = TextAlign.Center,
            fontWeight = if (preferred) FontWeight.SemiBold else FontWeight.Medium
        ))
    }
}

@Composable
internal fun GlassCloseButton(close: () -> Unit) {
    Action(stringResource(R.string.ms_close), Modifier.fillMaxWidth().heightIn(min = 48.dp),
        primary = true, click = close)
}

@Composable internal fun Switch(value:Boolean, title:String, toggle:(Boolean)->Unit) {
    val current = rememberUpdatedState(value)
    val act = rememberUpdatedState(toggle)
    val view = LocalView.current
    val change = remember(view) { { v:Boolean ->
        if (v != current.value) {
            view.performHapticFeedback(android.view.HapticFeedbackConstants.CLOCK_TICK)
            act.value(v)
        }
    } }
    LiquidToggle(checked = value, enabled = true, onCheckedChange = change, label = title)
}

internal enum class DockTab(
    val page: Int, val label: Int,
    @param:DrawableRes val icon: Int, @param:DrawableRes val filledIcon: Int,
) {
    HOME(0, R.string.ms_home, R.drawable.ic_tab_home, R.drawable.ic_tab_home_filled),
    TOOLS(3, R.string.ms_dock_tools, R.drawable.ic_tab_tools, R.drawable.ic_tab_tools_filled),
    SETTINGS(2, R.string.ms_settings, R.drawable.ic_tab_settings, R.drawable.ic_tab_settings_filled),
}

@Composable internal fun Dock(tab: Int, tabs: List<DockTab>, choose: (Int) -> Unit) {
    if (tabs.isEmpty()) return
    key(tabs) {
        LiquidBottomTabs(
            selectedTabIndex = tabs.indexOfFirst { it.page == tab }.coerceAtLeast(0),
            onTabSelected = { index -> tabs[index].page.takeIf { it != tab }?.let(choose) },
            tabsCount = tabs.size,
        ) { index, tint, inLens ->
            val item = tabs[index]
            Box(Modifier.height(28.dp), contentAlignment = Alignment.Center) {
                val icon = if (inLens) item.filledIcon else item.icon
                Image(painterResource(icon), null, Modifier.size(26.dp), colorFilter = ColorFilter.tint(tint))
            }
            BasicText(stringResource(item.label), maxLines = 1, overflow = TextOverflow.Ellipsis,
                style = TextStyle(color = tint, fontSize = 10.sp, lineHeight = 12.sp,
                    fontWeight = FontWeight.SemiBold, letterSpacing = (-.1).sp))
        }
    }
}

@Composable
internal fun PageBackButton(back: () -> Unit) {
    PageHeaderIconButton(stringResource(R.string.ms_back), "back", back)
}

@Composable
internal fun RefreshIconButton(onClick: () -> Unit) {
    PageHeaderIconButton(stringResource(R.string.ms_refresh), "refresh", onClick)
}

@Composable
private fun PageHeaderIconButton(label: String, icon: String, onClick: () -> Unit) {
    LiquidIconButton(label, onClick) {
        Glyph(icon)
    }
}

@Composable
internal fun Page(title: String, back: () -> Unit, content: @Composable ColumnScope.() -> Unit) {
    ScrollViewport { top, bottom ->
        Column(
            Modifier.fillMaxSize().verticalScroll(rememberScrollState())
                .padding(start = 18.dp, top = top + 18.dp, end = 18.dp, bottom = bottom),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            PageBackButton(back)
            Label(title, 32, weight = FontWeight.Bold)
            content()
        }
    }
}
