package com.commentarybox.official.presentation.ui.screens.challenges.gameplay

import android.util.Log
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.commentarybox.official.data.supabase.SupabaseClient
import com.commentarybox.official.domain.repository.ChallengesRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import io.github.jan.supabase.auth.auth
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MiniChallengeGameViewModel @Inject constructor(
    private val repository: ChallengesRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val category: String = savedStateHandle.get<String>("category") ?: ""

    private val _uiState = MutableStateFlow(MiniChallengeGameUiState(category = category))
    val uiState: StateFlow<MiniChallengeGameUiState> = _uiState.asStateFlow()

    init {
        loadQuestions()
    }

    private fun loadQuestions() {
        if (category.isBlank()) return
        
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, isGameFinished = false, error = null) }
            try {
                val questions = repository.getChallengesByCategory(category)
                _uiState.update { 
                    it.copy(
                        questions = questions.shuffled().take(10), // Take 10 random questions
                        isLoading = false,
                        currentQuestionIndex = 0,
                        score = 0,
                        selectedAnswerIndex = null,
                        isAnswerConfirmed = false,
                        isCorrect = null,
                        showFeedbackOverlay = false
                    )
                }
            } catch (e: Exception) {
                Log.e("GameVM", "Error loading questions", e)
                _uiState.update { it.copy(isLoading = false, error = e.localizedMessage) }
            }
        }
    }

    fun selectAnswer(index: Int) {
        if (_uiState.value.isAnswerConfirmed) return
        _uiState.update { it.copy(selectedAnswerIndex = index) }
    }

    fun confirmAnswer() {
        val currentState = _uiState.value
        val selectedIndex = currentState.selectedAnswerIndex ?: return
        val currentQuestion = currentState.questions.getOrNull(currentState.currentQuestionIndex) ?: return

        // Assuming options are constructed in the same order as UI: correct, B, C, D
        // However, the UI shuffles them. We need to handle comparison with the actual text.
        // Let's pass the actual option text from the UI or handle indices consistently.
        // For now, let's assume the UI passes index based on a stable list: [correct, B, C, D]
        // If UI shuffles, it must track which index maps to which option.
        
        // In MiniChallengeGameScreen, remember(question) { listOf(q.correct, q.B, q.C, q.D).shuffled() }
        // We'll pass the TEXT instead for safer comparison.
    }
    
    fun confirmAnswerWithText(selectedText: String) {
        val currentState = _uiState.value
        val currentQuestion = currentState.questions.getOrNull(currentState.currentQuestionIndex) ?: return
        
        val isCorrect = selectedText == currentQuestion.correctAnswer

        _uiState.update {
            it.copy(
                isAnswerConfirmed = true,
                isCorrect = isCorrect,
                score = if (isCorrect) it.score + 1 else it.score,
                showFeedbackOverlay = true
            )
        }
    }

    fun skipQuestion() {
        val currentState = _uiState.value
        if (currentState.isAnswerConfirmed) return
        
        moveToNext()
    }

    fun dismissFeedback() {
        _uiState.update { it.copy(showFeedbackOverlay = false) }
        moveToNext()
    }

    private fun moveToNext() {
        _uiState.update {
            val nextIndex = it.currentQuestionIndex + 1
            if (nextIndex < it.questions.size) {
                it.copy(
                    currentQuestionIndex = nextIndex,
                    selectedAnswerIndex = null,
                    isAnswerConfirmed = false,
                    isCorrect = null
                )
            } else {
                finishGame()
                it.copy(isGameFinished = true)
            }
        }
    }

    fun retakeQuiz() {
        loadQuestions()
    }

    private fun finishGame() {
        viewModelScope.launch {
            try {
                val user = SupabaseClient.client.auth.currentUserOrNull()
                Log.d("GameVM", "Finishing game. User ID: ${user?.id}")
                
                if (user != null) {
                    val finalScore = _uiState.value.score
                    Log.d("GameVM", "Final score to add: $finalScore for category: $category")
                    
                    // Fetch existing scores to make updates cumulative
                    val scores = repository.getUserScores(user.id)
                    val currentCategoryScore = scores.find { it.category == category }?.score ?: 0
                    Log.d("GameVM", "Current category score in DB: $currentCategoryScore")
                    
                    val profile = repository.getUserProfile(user.id)
                    val currentTotalScore = profile?.miniChallengeScore ?: 0
                    Log.d("GameVM", "Current total score in DB: $currentTotalScore")
                    
                    // Update category score (cumulative)
                    val newCategoryScore = currentCategoryScore + finalScore
                    Log.d("GameVM", "Updating category score to: $newCategoryScore")
                    repository.updateScore(user.id, category, newCategoryScore)
                    
                    // Update total score (cumulative)
                    val newTotalScore = currentTotalScore + finalScore
                    Log.d("GameVM", "Updating total score to: $newTotalScore")
                    repository.updateTotalScore(user.id, newTotalScore)
                    
                    Log.d("GameVM", "Score update completed successfully")
                } else {
                    Log.w("GameVM", "Cannot save score: No authenticated user")
                }
            } catch (e: Exception) {
                Log.e("GameVM", "Error saving final score: ${e.message}", e)
            }
        }
    }
}
