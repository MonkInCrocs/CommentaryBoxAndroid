package com.example.commentarybox.presentation.ui.screens.challenges.home

data class MiniChallengesUiState(
    val challengeTypes: List<ChallengeTypeDisplay> = emptyList(),
    val todaysChallenge: TodaysChallengeDisplay? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)