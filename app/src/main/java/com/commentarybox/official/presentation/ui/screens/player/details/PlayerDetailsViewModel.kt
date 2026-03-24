package com.commentarybox.official.presentation.ui.screens.player.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.commentarybox.official.domain.models.Player
import com.commentarybox.official.domain.usecases.player.GetPlayerDetailsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PlayerDetailsViewModel @Inject constructor(
    private val getPlayerDetailsUseCase: GetPlayerDetailsUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(PlayerDetailsUiState())
    val uiState: StateFlow<PlayerDetailsUiState> = _uiState.asStateFlow()

    /**
     * Load player by ID (fetch from Supabase)
     */
    fun loadPlayer(playerId: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }

            try {
                val id = playerId.toInt()
                val player = getPlayerDetailsUseCase(id)
                _uiState.update {
                    it.copy(
                        player = player,
                        isLoading = false,
                        errorMessage = null
                    )
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = e.message ?: "Failed to load player details"
                    )
                }
            }
        }
    }
    fun updateTab(tab: String) {
        _uiState.update { it.copy(selectedStatTab = tab) }
    }
    /**
     * Load player directly from Player object
     */
    fun loadPlayer(player: Player) {
        _uiState.update {
            it.copy(
                player = player,
                isLoading = false,
                errorMessage = null
            )
        }
    }
}