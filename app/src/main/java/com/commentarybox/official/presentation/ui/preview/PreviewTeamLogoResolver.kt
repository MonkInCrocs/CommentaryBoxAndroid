package com.commentarybox.official.presentation.ui.preview

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import com.commentarybox.official.presentation.ui.common.TeamLogoResolver

class PreviewTeamLogoResolver : TeamLogoResolver {

    @Composable
    override fun resolve(logoKey: String) =
        ColorPainter(Color.DarkGray)
}
