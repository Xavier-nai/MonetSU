/*
 * Copyright 2025 Kyant
 * Licensed under the Apache License, Version 2.0.
 * See manager/src/main/assets/licenses/AndroidLiquidGlass.txt.
 * Kesu adaptation: keep normal and selected artwork at the same tab centres.
 */
package com.monetcarlos.monetsu.manager.glass

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.ClipOp
import androidx.compose.ui.graphics.Matrix
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.addOutline
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp

// Use the very same capsule and transform as the glass, including its overhang.
// Clip the normal pass out as well, so an enlarged glyph has no dark copy behind it.
internal fun Modifier.tabAperture(
    geometry: DockGeometry,
    position: () -> Float,
    lift: () -> Float,
    selectedContent: Boolean
) = drawWithCache {
    val lensSize = Size(geometry.lensWidth.toFloat(), geometry.lensHeight.toFloat())
    val outline = Path().apply {
        addOutline(DockShape.createOutline(lensSize, layoutDirection, this@drawWithCache))
    }
    val aperture = Path()
    val transform = Matrix()
    val operation = if (selectedContent) ClipOp.Intersect else ClipOp.Difference
    onDrawWithContent {
        val progress = lift()
        transform.reset()
        transform.scale(geometry.lensScaleX(progress), geometry.lensScaleY(progress))
        aperture.rewind()
        aperture.addPath(outline)
        aperture.transform(transform)
        aperture.translate(Offset(geometry.lensLeft(position(), progress), geometry.lensTop(progress)))
        clipPath(aperture, operation) { this@onDrawWithContent.drawContent() }
    }
}

@Composable
internal fun RowScope.LiquidBottomTab(
    index: Int,
    geometry: DockGeometry,
    lift: () -> Float,
    selectedContent: Boolean,
    isSelected: Boolean,
    onClick: () -> Unit,
    content: @Composable ColumnScope.() -> Unit
) {
    // Only the normal pass accepts input. The lens copy is purely visual.
    val input = if (selectedContent) Modifier else Modifier
        .semantics { selected = isSelected }
        .clickable(interactionSource = null, indication = null, role = Role.Tab, onClick = onClick)
    Column(
        Modifier
            .weight(1f)
            .fillMaxHeight()
            .then(input)
            .graphicsLayer {
                val progress = lift()
                translationX = geometry.offset(index.toFloat(), progress) -
                    geometry.offset(index.toFloat(), 0f)
                val scale = if (selectedContent) geometry.contentScale(progress) else 1f
                scaleX = scale
                scaleY = scale
            },
        verticalArrangement = Arrangement.spacedBy(.5.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally,
        content = content
    )
}
