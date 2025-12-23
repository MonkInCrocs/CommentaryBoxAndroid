package com.example.commentarybox.presentation.ui.screens.player.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class PlayerListViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(PlayerListUiState())
    val uiState: StateFlow<PlayerListUiState> = _uiState.asStateFlow()

    init {
        loadPlayers()
    }

    private fun loadPlayers() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }

            try {
                // Simulate network delay
                kotlinx.coroutines.delay(500)

                // Load players - Replace with actual repository call
                val players = getSamplePlayers()

                _uiState.update {
                    it.copy(
                        players = players,
                        isLoading = false,
                        errorMessage = null
                    )
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = e.message ?: "Failed to load players"
                    )
                }
            }
        }
    }

    fun refreshPlayers() {
        loadPlayers()
    }

    fun filterPlayersByRole(role: String) {
        viewModelScope.launch {
            val allPlayers = getSamplePlayers()
            val filteredPlayers = if (role.isEmpty() || role == "All") {
                allPlayers
            } else {
                allPlayers.filter { it.role.equals(role, ignoreCase = true) }
            }

            _uiState.update {
                it.copy(players = filteredPlayers)
            }
        }
    }

    fun searchPlayers(query: String) {
        viewModelScope.launch {
            val allPlayers = getSamplePlayers()
            val searchResults = if (query.isEmpty()) {
                allPlayers
            } else {
                allPlayers.filter {
                    it.name.contains(query, ignoreCase = true) ||
                            it.role.contains(query, ignoreCase = true)
                }
            }

            _uiState.update {
                it.copy(players = searchResults)
            }
        }
    }
}