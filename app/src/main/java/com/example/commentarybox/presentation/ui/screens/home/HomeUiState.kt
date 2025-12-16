package com.example.commentarybox.presentation.ui.screens.home

data class HomeUiState(
    val liveMatch: MatchSummary? = null,
    val upcomingMatches: List<MatchSummary> = emptyList(),
    val featureCards: List<HomeFeature> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)
