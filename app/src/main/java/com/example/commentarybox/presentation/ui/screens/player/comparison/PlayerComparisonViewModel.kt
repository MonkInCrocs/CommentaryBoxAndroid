package com.example.commentarybox.presentation.ui.screens.player.comparison

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class PlayerComparisonViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(createInitialState())
    val uiState: StateFlow<PlayerComparisonUiState> = _uiState.asStateFlow()

    fun selectFormat(format: CricketFormat) {
        _uiState.value = _uiState.value.copy(
            selectedFormat = format,
            sections = buildSections(format)
        )
    }

    private fun createInitialState(): PlayerComparisonUiState {
        val defaultFormat = CricketFormat.ODI
        return PlayerComparisonUiState(
            playerOne = PlayerComparisonDummyData.kohli,
            playerTwo = PlayerComparisonDummyData.rohit,
            selectedFormat = defaultFormat,
            sections = buildSections(defaultFormat)
        )
    }

    /**
     * 🔥 Core logic: build role-specific sections
     */
    private fun buildSections(format: CricketFormat): List<ComparisonSectionUiModel> {
        // For now dummy data; later API + format logic goes here
        return listOf(
            PlayerComparisonDummyData.battingSection
            // Later:
            // bowlingSection
            // allRounderBattingSection
            // allRounderBowlingSection
        )
    }
}
