package com.commentarybox.official.presentation.ui.screens.challenges.home

import com.commentarybox.official.domain.models.UserProfile

data class MiniChallengesUiState(
    val userProfile: UserProfile? = null,
    val challengeTypes: List<ChallengeTypeDisplay> = emptyList(),
    val todaysChallenge: TodaysChallengeDisplay? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)