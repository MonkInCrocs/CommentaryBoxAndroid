package com.example.commentarybox.presentation.ui.screens.player.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import android.util.Log

@HiltViewModel
class PlayerListViewModel @Inject constructor(
    // add dependencies here if needed
) : ViewModel() {
    private val TAG = "PlayerListVM"

    private val _uiState = MutableStateFlow(PlayerListUiState())
    val uiState: StateFlow<PlayerListUiState> = _uiState.asStateFlow()

    init {
        Log.d(TAG, "ViewModel created")
        loadPlayers()
    }

    private fun loadPlayers() {
        viewModelScope.launch {
            Log.d(TAG, "loadPlayers() called")

            _uiState.update { it.copy(isLoading = true) }

            try {
                Log.d(TAG, "Before delay")
                kotlinx.coroutines.delay(500)
                Log.d(TAG, "After delay")

                Log.d(TAG, "Calling getSamplePlayers()")
                val players = getSamplePlayers()
                Log.d(TAG, "Players fetched: ${players.size}")

                _uiState.update {
                    it.copy(
                        players = players,
                        isLoading = false,
                        errorMessage = null
                    )
                }
                Log.d(TAG, "UI State updated successfully")

            } catch (e: Exception) {
                Log.e(TAG, "Crash inside loadPlayers()", e)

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