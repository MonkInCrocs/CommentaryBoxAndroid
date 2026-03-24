package com.commentarybox.official.presentation.ui.screens.player.details

import com.commentarybox.official.domain.models.Team

data class TeamsUiState(
    val isLoading: Boolean = false,
    val teams: List<Team> = emptyList(),
    val error: String? = null
)