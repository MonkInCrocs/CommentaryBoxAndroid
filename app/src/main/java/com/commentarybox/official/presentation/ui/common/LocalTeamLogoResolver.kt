package com.commentarybox.official.presentation.ui.common

import androidx.compose.runtime.compositionLocalOf

val LocalTeamLogoResolver = compositionLocalOf<TeamLogoResolver> {
    error("TeamLogoResolver not provided")
}
