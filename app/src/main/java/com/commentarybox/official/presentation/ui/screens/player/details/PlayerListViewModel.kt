package com.commentarybox.official.presentation.ui.screens.player.details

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
import com.commentarybox.official.domain.repository.PlayerRepository

@HiltViewModel
class PlayerListViewModel @Inject constructor(
    private val repository: PlayerRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(PlayerListUiState())
    val uiState = _uiState.asStateFlow()

    fun loadPlayers(teamId: String) {
        val id = teamId.toIntOrNull() ?: return
        
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }

            try {
                val players = repository.getPlayersByTeam(id)
                _uiState.update {
                    it.copy(
                        players = players,
                        isLoading = false
                    )
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = e.message
                    )
                }
            }
        }
    }
}