package com.commentarybox.official.presentation.ui.screens.profile

import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.Color

data class ProfileUiState(
    val fullName: String = "",
    val email: String = "",
    val score: Int = 0,
    val isLoading: Boolean = false,
    val isSignedOut: Boolean = false
)

data class ProfileOption(
    val title: String,
    val icon: ImageVector? = null,
    val textColor: Color = Color.White,
    val iconColor: Color = Color(0xFF2A9D61),
    val onClick: () -> Unit = {}
)
