package com.example.commentarybox.presentation.ui.screens.player.details

import com.example.commentarybox.domain.models.Team

data class TeamsUiState(
    val isLoading: Boolean = false,
    val teams: List<Team> = emptyList(),
    val error: String? = null
)