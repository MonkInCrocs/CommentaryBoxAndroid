package com.commentarybox.official.presentation.ui.screens.player.details

import com.commentarybox.official.domain.models.Player

data class PlayerListUiState(
    val teamName: String = "Kolkata Knight Riders",
    val players: List<Player> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)
