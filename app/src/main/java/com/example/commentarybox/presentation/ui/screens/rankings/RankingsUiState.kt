package com.example.commentarybox.presentation.ui.screens.rankings

data class RankingsUiState(
    val teams: List<TeamRankingUi> = emptyList(),
    val players: List<PlayerRankingUi> = emptyList(),
    val selectedFormat: RankingFormat = RankingFormat.TEST,
    val isLoading: Boolean = false
)