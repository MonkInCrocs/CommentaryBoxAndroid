package com.commentarybox.official.presentation.ui.screens.player.selection

data class PlayerSelectionUiState(
    val players: List<SelectablePlayer> = emptyList(),
    val searchQuery: String = "",
    val filteredPlayers: List<SelectablePlayer> = emptyList(),
    val selectedCount: Int = 0,
    val maxSelections: Int = 2,
    val isLoading: Boolean = false,
    val error: String? = null
)