package com.commentarybox.official.presentation.ui.screens.challenges.gameplay

import com.commentarybox.official.domain.models.MiniChallenge

data class MiniChallengeGameUiState(
    val category: String = "",
    val questions: List<MiniChallenge> = emptyList(),
    val currentQuestionIndex: Int = 0,
    val selectedAnswerIndex: Int? = null,
    val isAnswerConfirmed: Boolean = false,
    val isCorrect: Boolean? = null,
    val score: Int = 0,
    val isGameFinished: Boolean = false,
    val isLoading: Boolean = false,
    val error: String? = null,
    val showFeedbackOverlay: Boolean = false
)
