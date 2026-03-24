package com.commentarybox.official.presentation.ui.screens.player.attributes

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class PlayerAttributesViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(getInitialState())
    val uiState: StateFlow<PlayerAttributesUiState> = _uiState.asStateFlow()

    private fun getInitialState(): PlayerAttributesUiState {
        return PlayerAttributesUiState(
            playerOne = PlayerAttributeDummyData.kohli,
            playerTwo = PlayerAttributeDummyData.rohit
        )
    }
}

