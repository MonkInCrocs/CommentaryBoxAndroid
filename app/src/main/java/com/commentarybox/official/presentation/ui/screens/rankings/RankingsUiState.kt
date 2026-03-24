package com.commentarybox.official.presentation.ui.screens.rankings

data class RankingsUiState(
    val teams: List<TeamRankingUi> = emptyList(),
    val selectedFormat: RankingFormat = RankingFormat.TEST,
    val isLoading: Boolean = false
)