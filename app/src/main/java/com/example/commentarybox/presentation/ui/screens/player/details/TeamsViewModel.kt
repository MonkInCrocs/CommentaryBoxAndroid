package com.example.commentarybox.presentation.ui.screens.player.details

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

    private val _uiState = MutableStateFlow(TeamsUiState(isLoading = true))
    val uiState: StateFlow<TeamsUiState> = _uiState

    init {
        loadTeams()
    }

    fun loadTeams() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)

            try {
                // Fetch all teams from repository
                val teams = teamRepository.getAllTeams()

                _uiState.value = TeamsUiState(
                    isLoading = false,
                    teams = teams,
                    error = null
                )
            } catch (e: Exception) {
                _uiState.value = TeamsUiState(
                    isLoading = false,
                    teams = emptyList(),
                    error = e.message ?: "Failed to load teams"
                )
            }
        }
    }
}
