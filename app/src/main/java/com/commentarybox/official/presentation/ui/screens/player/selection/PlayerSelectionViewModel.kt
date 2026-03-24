package com.commentarybox.official.presentation.ui.screens.player.selection

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class PlayerSelectionViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(getInitialState())
    val uiState: StateFlow<PlayerSelectionUiState> = _uiState.asStateFlow()

    private fun getInitialState(): PlayerSelectionUiState {
        val players = PlayerSelectionDummyData.players
        return PlayerSelectionUiState(
            players = players,
            filteredPlayers = players,
            selectedCount = players.count { it.isSelected }
        )
    }

    fun onSearchQueryChange(query: String) {
        _uiState.update { state ->
            val filtered = if (query.isBlank()) {
                state.players
            } else {
                state.players.filter {
                    it.name.contains(query, ignoreCase = true) ||
                            it.country.contains(query, ignoreCase = true)
                }
            }
            state.copy(
                searchQuery = query,
                filteredPlayers = filtered
            )
        }
    }

    fun onPlayerToggle(playerId: String) {
        _uiState.update { state ->
            val updatedPlayers = state.players.map { player ->
                if (player.id == playerId) {
                    // Check if we can select more
                    if (!player.isSelected && state.selectedCount >= state.maxSelections) {
                        return@map player // Can't select more
                    }
                    player.copy(isSelected = !player.isSelected)
                } else {
                    player
                }
            }

            val newSelectedCount = updatedPlayers.count { it.isSelected }

            state.copy(
                players = updatedPlayers,
                filteredPlayers = updatedPlayers.filter { player ->
                    player.name.contains(state.searchQuery, ignoreCase = true) ||
                            player.country.contains(state.searchQuery, ignoreCase = true)
                },
                selectedCount = newSelectedCount
            )
        }
    }
}