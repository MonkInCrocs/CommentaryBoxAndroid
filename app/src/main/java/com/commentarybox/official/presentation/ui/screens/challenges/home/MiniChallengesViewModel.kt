package com.commentarybox.official.presentation.ui.screens.challenges.home

import android.util.Log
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
class MiniChallengesViewModel @Inject constructor(
    private val repository: ChallengesRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(MiniChallengesUiState(challengeTypes = ChallengesDummyData.challengeTypes))
    val uiState: StateFlow<MiniChallengesUiState> = _uiState.asStateFlow()

    init {
        loadData()
    }

    fun loadData() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            try {
                val user = SupabaseClient.client.auth.currentUserOrNull()
                if (user != null) {
                    // Ensure user profile exists in public.users table
                    val fullName = user.userMetadata?.get("full_name")?.toString()?.replace("\"", "")
                    SupabaseClient.upsertUserProfile(user.id, fullName)
                    
                    val profile = repository.getUserProfile(user.id)
                    val scores = repository.getUserScores(user.id)
                    
                    val updatedCategories = _uiState.value.challengeTypes.map { category ->
                        val score = scores.find { it.category == category.name }?.score ?: 0
                        category.copy(completedCount = score)
                    }

                    _uiState.update { 
                        it.copy(
                            userProfile = profile,
                            challengeTypes = updatedCategories,
                            isLoading = false
                        )
                    }
                } else {
                    // Fallback to dummy data for profile if not logged in for testing
                    _uiState.update { it.copy(isLoading = false) }
                }
            } catch (e: Exception) {
                Log.e("MiniChallengesVM", "Error loading data", e)
                _uiState.update { it.copy(isLoading = false, error = e.localizedMessage) }
            }
        }
    }
}