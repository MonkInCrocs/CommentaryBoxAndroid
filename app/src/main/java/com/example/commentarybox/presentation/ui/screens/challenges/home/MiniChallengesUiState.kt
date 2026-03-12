package com.example.commentarybox.presentation.ui.screens.challenges.home

import com.example.commentarybox.domain.models.UserProfile

data class MiniChallengesUiState(
    val userProfile: UserProfile? = null,
    val challengeTypes: List<ChallengeTypeDisplay> = emptyList(),
    val todaysChallenge: TodaysChallengeDisplay? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)