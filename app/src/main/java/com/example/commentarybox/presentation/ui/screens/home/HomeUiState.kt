package com.example.commentarybox.presentation.ui.screens.home

import com.example.commentarybox.presentation.ui.screens.home.UpcomingMatchUi

data class HomeUiState(
    val liveMatch: LiveMatchUi? = null,
    val upcomingMatches: List<UpcomingMatchUi> = emptyList(),
    val featureCards: List<HomeFeature> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)
