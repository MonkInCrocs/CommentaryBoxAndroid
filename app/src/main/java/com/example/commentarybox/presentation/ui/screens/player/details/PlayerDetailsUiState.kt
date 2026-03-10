package com.example.commentarybox.presentation.ui.screens.player.details

import com.example.commentarybox.domain.models.Player

data class PlayerDetailsUiState(
    val isLoading: Boolean = false,
    val player: Player? = null,
    val errorMessage: String? = null,
    val selectedStatTab: String = "T20i"
)
