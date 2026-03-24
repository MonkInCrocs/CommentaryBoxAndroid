package com.commentarybox.official.presentation.ui.screens.challenges.daily

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.text.SimpleDateFormat
import java.util.*
import javax.inject.Inject

@HiltViewModel
class DailyChallengeViewModel @Inject constructor(
    // TODO: Inject repository when backend is ready
) : ViewModel() {

    private val _uiState = MutableStateFlow(getInitialState())
    val uiState: StateFlow<DailyChallengeUiState> = _uiState.asStateFlow()

    private fun getInitialState(): DailyChallengeUiState {
        // TODO: Fetch from backend
        val hasAttemptedToday = false // Check from backend

        return if (hasAttemptedToday) {
            // User already completed today
            DailyChallengeUiState(
                hasAttempted = true,
                isCorrect = true, // Get from backend
                currentStreak = 7, // Get from backend
                nextChallengeIn = "23:59:45",
                dateText = getCurrentDateText()
            )
        } else {
            // Show today's question
            DailyChallengeUiState(
                question = getDailyQuestion(),
                currentStreak = 7, // Get from backend
                longestStreak = 15, // Get from backend
                dateText = getCurrentDateText()
            )
        }
    }

    private fun getDailyQuestion(): DailyChallengeQuestion {
        // TODO: Fetch from backend based on current date
        return DailyChallengeQuestion(
            id = "daily-2026-01-10",
            questionText = "Who holds the record for fastest Test century?",
            options = listOf(
                "Brendon McCullum - 54 balls",
                "Viv Richards - 56 balls",
                "Adam Gilchrist - 57 balls",
                "Shahid Afridi - 60 balls"
            ),
            correctAnswerIndex = 0,
            category = "Records",
            explanation = "Brendon McCullum scored his century in just 54 balls against Pakistan in 2016"
        )
    }

    private fun getCurrentDateText(): String {
        val dateFormat = SimpleDateFormat("MMMM dd, yyyy", Locale.getDefault())
        return dateFormat.format(Date())
    }

    fun selectAnswer(answerIndex: Int) {
        _uiState.update {
            it.copy(selectedAnswerIndex = answerIndex)
        }
    }

    fun submitAnswer() {
        val currentState = _uiState.value
        val selectedIndex = currentState.selectedAnswerIndex ?: return
        val question = currentState.question ?: return

        val isCorrect = selectedIndex == question.correctAnswerIndex

        // TODO: Submit to backend

        // Update streak
        val newStreak = if (isCorrect) currentState.currentStreak + 1 else 0
        val newLongestStreak = maxOf(currentState.longestStreak, newStreak)

        _uiState.update {
            it.copy(
                showResult = true,
                isCorrect = isCorrect,
                currentStreak = newStreak,
                longestStreak = newLongestStreak,
                streakContinued = isCorrect,
                streakBroken = !isCorrect && currentState.currentStreak > 0
            )
        }
    }
}