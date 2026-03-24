package com.commentarybox.official.presentation.ui.common

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.painter.Painter

interface TeamLogoResolver {
    @Composable
    fun resolve(logoKey: String): Painter
}
