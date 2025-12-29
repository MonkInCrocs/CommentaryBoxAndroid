package com.example.commentarybox.presentation.ui.screens.challenges.quiz

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class QuizViewModel @Inject constructor(
    private val savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _uiState = MutableStateFlow(QuizUiState())
    val uiState: StateFlow<QuizUiState> = _uiState.asStateFlow()

    init {
        loadQuestions()
    }

    private fun loadQuestions() {
        viewModelScope.launch {
            val challengeType = savedStateHandle.get<String>("challengeType") ?: "Famous Records"

            val questions = when (challengeType) {
                "Famous Records" -> QuizDummyData.famousRecordsQuestions
                "Player Nicknames" -> QuizDummyData.playerNicknamesQuestions
                else -> QuizDummyData.famousRecordsQuestions
            }

            _uiState.update {
                it.copy(
                    challengeName = challengeType,
                    questions = questions
                )
            }
        }
    }

    fun selectAnswer(answerIndex: Int) {
        _uiState.update {
            it.copy(selectedAnswerIndex = answerIndex)
        }
    }

    fun submitAnswer() {
        val currentState = _uiState.value
        val selectedIndex = currentState.selectedAnswerIndex ?: return

        val updatedAnswers = currentState.answeredQuestions +
                (currentState.currentQuestionIndex to selectedIndex)

        _uiState.update {
            it.copy(
                answeredQuestions = updatedAnswers,
                isSubmitted = true
            )
        }
    }

    fun nextQuestion() {
        val currentState = _uiState.value

        if (currentState.isLastQuestion) {
            calculateResult()
        } else {
            _uiState.update {
                it.copy(
                    currentQuestionIndex = it.currentQuestionIndex + 1,
                    selectedAnswerIndex = null,
                    isSubmitted = false
                )
            }
        }
    }

    private fun calculateResult() {
        val currentState = _uiState.value
        val totalQuestions = currentState.questions.size

        var correctCount = 0
        currentState.answeredQuestions.forEach { (questionIndex, selectedIndex) ->
            val question = currentState.questions[questionIndex]
            if (selectedIndex == question.correctAnswerIndex) {
                correctCount++
            }
        }

        val wrongCount = totalQuestions - correctCount
        val percentage = ((correctCount.toFloat() / totalQuestions) * 100).toInt()

        val result = QuizResultDisplay(
            totalQuestions = totalQuestions,
            correctAnswers = correctCount,
            wrongAnswers = wrongCount,
            scorePercentage = percentage
        )

        _uiState.update {
            it.copy(
                showResult = true,
                result = result
            )
        }
    }

    fun retryQuiz() {
        _uiState.update {
            QuizUiState(
                challengeName = it.challengeName,
                questions = it.questions
            )
        }
    }
}