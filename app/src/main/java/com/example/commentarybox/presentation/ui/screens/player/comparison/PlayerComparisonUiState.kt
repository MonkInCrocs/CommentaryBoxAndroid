package com.example.commentarybox.presentation.ui.screens.player.comparison

data class PlayerComparisonUiState(
    val playerOne: PlayerComparisonDisplay? = null,
    val playerTwo: PlayerComparisonDisplay? = null,

    // TEST | ODI | T20I
    val selectedFormat: CricketFormat = CricketFormat.ODI,

    // MAIN CHANGE: section-based stats
    val sections: List<ComparisonSectionUiModel> = emptyList(),

    val isLoading: Boolean = false,
    val error: String? = null
)
