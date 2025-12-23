package com.example.commentarybox.presentation.ui.screens.player.comparison

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class PlayerComparisonViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(getInitialState())
    val uiState: StateFlow<PlayerComparisonUiState> = _uiState.asStateFlow()

    fun selectFormat(format: CricketFormat) {
        _uiState.value = _uiState.value.copy(selectedFormat = format)
    }

    private fun getInitialState() = PlayerComparisonUiState(
        playerOne = PlayerComparisonDummyData.kohli,
        playerTwo = PlayerComparisonDummyData.rohit,
        selectedFormat = CricketFormat.ODI,
        comparisonStats = PlayerComparisonDummyData.sampleStats
    )
}