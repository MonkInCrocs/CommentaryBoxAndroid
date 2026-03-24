package com.commentarybox.official.presentation.ui.screens.challenges.home

data class ChallengeTypeDisplay(
    val id: String,
    val name: String,
    val description: String,
    val iconRes: Int,
    val completedCount: Int = 0,
    val totalCount: Int = 10
)
