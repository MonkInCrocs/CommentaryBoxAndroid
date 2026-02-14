package com.example.commentarybox.presentation.ui.screens.challenges.home

data class MiniChallengesUiState(
    val challengeTypes: List<ChallengeTypeDisplay> = emptyList(),
    val todaysChallenge: TodaysChallengeDisplay? = null,
    val totalChallengesCompleted: Int = 0,
    val dailyStreak: Int = 0,
    val averageScore: Int = 0,
    val isLoading: Boolean = false,
    val error: String? = null
)