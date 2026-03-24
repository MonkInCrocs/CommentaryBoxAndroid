package com.commentarybox.official.presentation.ui.screens.challenges.quiz

data class QuizUiState(
    val challengeName: String = "",
    val questions: List<QuizQuestionDisplay> = emptyList(),
    val currentQuestionIndex: Int = 0,
    val selectedAnswerIndex: Int? = null,
    val answeredQuestions: List<Int> = emptyList(),
    val isSubmitted: Boolean = false,
    val showResult: Boolean = false,
    val result: QuizResultDisplay? = null
) {
    val currentQuestion: QuizQuestionDisplay?
        get() = questions.getOrNull(currentQuestionIndex)

    val totalQuestions: Int
        get() = questions.size

    val progressText: String
        get() = "Question ${currentQuestionIndex + 1} of $totalQuestions"

    val progress: Float
        get() = if (totalQuestions > 0) {
            (currentQuestionIndex + 1).toFloat() / totalQuestions
        } else 0f

    val canSubmit: Boolean
        get() = selectedAnswerIndex != null && !isSubmitted

    val isLastQuestion: Boolean
        get() = currentQuestionIndex == totalQuestions - 1

    val correctAnswers: Int
        get() = answeredQuestions.count { it == questions.getOrNull(answeredQuestions.indexOf(it))?.correctAnswerIndex }

    val currentScore: Int
        get() = correctAnswers * 10 // 10 points per correct answer
}