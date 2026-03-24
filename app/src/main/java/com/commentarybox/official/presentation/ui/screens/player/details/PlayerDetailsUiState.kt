package com.commentarybox.official.presentation.ui.screens.player.details

import com.commentarybox.official.domain.models.Player

data class PlayerDetailsUiState(
    val isLoading: Boolean = false,
    val player: Player? = null,
    val errorMessage: String? = null,
    val selectedStatTab: String = "T20i"
)
