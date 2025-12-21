package com.example.commentarybox.presentation.ui.screens.player.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.commentarybox.domain.models.Player
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PlayerDetailsViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(PlayerDetailsUiState())
    val uiState: StateFlow<PlayerDetailsUiState> = _uiState

    fun loadPlayer(player: Player) {
        viewModelScope.launch {
            _uiState.value = PlayerDetailsUiState(isLoading = true)

            delay(300) // simulate loading

            _uiState.value = PlayerDetailsUiState(
                isLoading = false,
                player = player
            )
        }
    }
}
