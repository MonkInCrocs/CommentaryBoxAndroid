package com.commentarybox.official.presentation.ui.screens.team.favorite

data class FavoriteTeamUiState(
    val isLoading: Boolean = false,
    val team: TeamUi? = null,
    val error: String? = null
)
