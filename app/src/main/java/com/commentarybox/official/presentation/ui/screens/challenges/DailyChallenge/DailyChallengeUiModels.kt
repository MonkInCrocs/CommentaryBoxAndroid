package com.commentarybox.official.presentation.ui.screens.challenges.daily

data class DailyChallengeQuestion(
    val id: String,
    val questionText: String,
    val options: List<String>,
    val correctAnswerIndex: Int,
    val category: String,
    val explanation: String = ""
)

data class DailyChallengeUiState(
    val question: DailyChallengeQuestion? = null,
    val selectedAnswerIndex: Int? = null,
    val currentStreak: Int = 0,
    val longestStreak: Int = 0,
    val hasAttempted: Boolean = false,
    val showResult: Boolean = false,
    val isCorrect: Boolean = false,
    val streakContinued: Boolean = false,
    val streakBroken: Boolean = false,
    val dateText: String = "",
    val nextChallengeIn: String = "23:59:45"
)