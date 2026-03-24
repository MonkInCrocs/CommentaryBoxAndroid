package com.commentarybox.official.presentation.ui.screens.player.details

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.commentarybox.official.domain.models.Team
import com.commentarybox.official.domain.repository.TeamRepository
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

    private val _uiState = MutableStateFlow(TeamsUiState(isLoading = true))
    val uiState: StateFlow<TeamsUiState> = _uiState

    init {
        Log.d(TAG, "TeamsViewModel created")
        loadTeams()
    }

    fun loadTeams(category: String? = null) {
        viewModelScope.launch {
            Log.d(TAG, "loadTeams() called with category: $category")

            _uiState.value = _uiState.value.copy(isLoading = true)

            try {
                val teams = when (category) {
                    "IPL" -> teamRepository.getTeamsByLeague(1)
                    "National" -> teamRepository.getNationalTeams()
                    else -> teamRepository.getAllTeams()
                }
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
