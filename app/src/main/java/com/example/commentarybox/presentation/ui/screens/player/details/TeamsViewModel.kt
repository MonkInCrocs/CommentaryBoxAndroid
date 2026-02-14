package com.example.commentarybox.presentation.ui.screens.player.details

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.commentarybox.domain.models.Team
import com.example.commentarybox.domain.repository.TeamRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class TeamsViewModel @Inject constructor(
    private val teamRepository: TeamRepository
) : ViewModel() {

    private val TAG = "TeamsVM"

    init {
        Log.d(TAG, "TeamsViewModel created")
        loadTeams()
    }
    private val _uiState = MutableStateFlow(TeamsUiState(isLoading = true))
    val uiState: StateFlow<TeamsUiState> = _uiState

    init {
        loadTeams()
    }

    fun loadTeams() {
        viewModelScope.launch {
            Log.d(TAG, "loadTeams() called")

            _uiState.value = _uiState.value.copy(isLoading = true)

            try {
                // Fetch all teams from repository
                val teams = teamRepository.getAllTeams()
                Log.d(TAG, "Teams fetched from DB: ${teams.size}")


                _uiState.value = TeamsUiState(
                    isLoading = false,
                    teams = teams,
                    error = null
                )
            } catch (e: Exception) {
                Log.e(TAG, "Crash while fetching teams", e)
                _uiState.value = TeamsUiState(
                    isLoading = false,
                    teams = emptyList(),
                    error = e.message ?: "Failed to load teams"
                )
            }
        }
    }
}
