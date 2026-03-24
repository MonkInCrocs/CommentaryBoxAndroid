package com.commentarybox.official.presentation.ui.screens.player.attributes



data class PlayerAttributesUiState(
    val playerOne: PlayerAttributeDisplay? = null,
    val playerTwo: PlayerAttributeDisplay? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)