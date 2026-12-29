// SPDX-FileCopyrightText: 2026 PSP-GLASS contributors
// SPDX-License-Identifier: GPL-2.0-or-later

package com.sbro.emucorea.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Reusable dark Liquid Glass panel for PSP-GLASS screens.
 *
 * This primitive deliberately uses layered translucent gradients and reflective
 * edges without adding a per-frame blur pass. Compose's regular blur modifier
 * blurs the composable itself, not the content behind it; true backdrop blur
 * needs a dedicated backdrop implementation and will be evaluated separately.
 */
@androidx.compose.runtime.Composable
fun GlassSurface(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(24.dp),
    tint: Color = GlassTintBlue,
    contentPadding: PaddingValues = PaddingValues(16.dp),
    elevation: Dp = 12.dp,
    contentAlignment: Alignment = Alignment.CenterStart,
    content: @androidx.compose.runtime.Composable BoxScope.() -> Unit
) {
    val fill = Brush.linearGradient(
        colors = listOf(
            GlassPanelTop.copy(alpha = 0.94f),
            GlassPanelMiddle.copy(alpha = 0.88f),
            GlassPanelBottom.copy(alpha = 0.92f)
        )
    )
    val edge = Brush.linearGradient(
        colors = listOf(
            GlassEdgeBright.copy(alpha = 0.78f),
            tint.copy(alpha = 0.36f),
            GlassEdgeDim.copy(alpha = 0.22f)
        )
    )

    Box(
        modifier = modifier
            .shadow(elevation = elevation, shape = shape, clip = false)
            .clip(shape)
            .background(fill, shape)
            .border(width = 1.dp, brush = edge, shape = shape),
    ) {
        Box(
            modifier = Modifier.padding(contentPadding),
            contentAlignment = contentAlignment,
            content = content
        )
    }
}

/** A compact glass chip surface for filters, tags and small status controls. */
@androidx.compose.runtime.Composable
fun GlassPillSurface(
    modifier: Modifier = Modifier,
    tint: Color = GlassTintBlue,
    content: @androidx.compose.runtime.Composable BoxScope.() -> Unit
) {
    GlassSurface(
        modifier = modifier,
        shape = RoundedCornerShape(50),
        tint = tint,
        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 7.dp),
        elevation = 5.dp,
        contentAlignment = Alignment.Center,
        content = content
    )
}
