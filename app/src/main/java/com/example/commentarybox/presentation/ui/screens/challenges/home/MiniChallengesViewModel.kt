package com.example.commentarybox.presentation.ui.screens.challenges.home

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class MiniChallengesViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(getInitialState())
    val uiState: StateFlow<MiniChallengesUiState> = _uiState.asStateFlow()

    private fun getInitialState(): MiniChallengesUiState {
        return MiniChallengesUiState(
            challengeTypes = ChallengesDummyData.challengeTypes,
            todaysChallenge = ChallengesDummyData.todaysChallenge
        )
    }
}