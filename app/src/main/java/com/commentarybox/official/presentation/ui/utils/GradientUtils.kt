package com.commentarybox.official.presentation.ui.utils

import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.CompositingStrategy
import androidx.compose.ui.graphics.drawscope.ContentDrawScope
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.geometry.Size
import com.commentarybox.official.R
import com.commentarybox.official.presentation.ui.theme.AppLightBlue
import com.commentarybox.official.presentation.ui.theme.AppYellow

/**
 * Randomly generates a linear gradient brush based on AppYellow and AppLightBlue.
 * Excludes [R.raw.asset_20] (CB Logo) as requested.
 */
fun randomSVGGradient(iconRes: Int, size: Size): Brush? {
    if (iconRes == R.raw.asset_20) return null

    val colors = listOf(AppYellow, AppLightBlue).shuffled()
    
    // Define potential start and end points for the gradient (normalized)
    val startPoints = listOf(
        Offset(0f, 0f),      // TopLeading
        Offset(0.5f, 0f),    // Top
        Offset(0f, 0.5f),    // Leading
        Offset(1f, 0f)       // TopTrailing
    )
    
    val endPoints = listOf(
        Offset(1f, 1f),      // BottomTrailing
        Offset(0.5f, 1f),    // Bottom
        Offset(1f, 0.5f),    // Trailing
        Offset(0f, 1f)       // BottomLeading
    )

    val start = startPoints.random()
    val end = endPoints.random()

    return Brush.linearGradient(
        colors = colors,
        start = Offset(start.x * size.width, start.y * size.height),
        end = Offset(end.x * size.width, end.y * size.height)
    )
}

/**
 * A modifier that applies a random gradient to the content (SVG) if it's not the excluded asset.
 * Uses Offscreen compositing strategy to ensure BlendMode.SrcIn works as a mask.
 */
fun Modifier.svgGradient(iconRes: Int): Modifier {
    return this
        .graphicsLayer(compositingStrategy = CompositingStrategy.Offscreen)
        .drawWithContent {
            val gradient = randomSVGGradient(iconRes, size)
            if (gradient != null) {
                drawContent()
                drawRect(
                    brush = gradient,
                    blendMode = BlendMode.SrcIn
                )
            } else {
                drawContent()
            }
        }
}
