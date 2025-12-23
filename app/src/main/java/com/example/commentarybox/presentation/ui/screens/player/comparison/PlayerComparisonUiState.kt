package com.example.commentarybox.presentation.ui.screens.player.comparison

data class PlayerComparisonUiState(
    val playerOne: PlayerComparisonDisplay? = null,
    val playerTwo: PlayerComparisonDisplay? = null,
    val selectedFormat: CricketFormat = CricketFormat.ODI,
    val comparisonStats: List<ComparisonStatDisplay> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)