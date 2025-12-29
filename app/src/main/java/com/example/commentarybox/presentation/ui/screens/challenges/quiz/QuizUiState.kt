package com.example.commentarybox.presentation.ui.screens.challenges.quiz

data class QuizUiState(
    val challengeName: String = "",
    val questions: List<QuizQuestionDisplay> = emptyList(),
    val currentQuestionIndex: Int = 0,
    val selectedAnswerIndex: Int? = null,
    val answeredQuestions: Map<Int, Int> = emptyMap(),
    val isSubmitted: Boolean = false,
    val showResult: Boolean = false,
    val result: QuizResultDisplay? = null,
    val isLoading: Boolean = false,
    val error: String? = null
) {
    val currentQuestion: QuizQuestionDisplay?
        get() = questions.getOrNull(currentQuestionIndex)

    val progress: Float
        get() = if (questions.isEmpty()) 0f else (currentQuestionIndex + 1).toFloat() / questions.size

    val progressText: String
        get() = "Question ${currentQuestionIndex + 1}/${questions.size}"

    val isLastQuestion: Boolean
        get() = currentQuestionIndex == questions.size - 1

    val canSubmit: Boolean
        get() = selectedAnswerIndex != null
}