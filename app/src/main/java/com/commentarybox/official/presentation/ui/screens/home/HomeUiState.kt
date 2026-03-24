package com.commentarybox.official.presentation.ui.screens.home

data class HomeUiState(
    val liveMatches: List<LiveMatchUi> = emptyList(),
    val upcomingMatches: List<UpcomingMatchUi> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)
