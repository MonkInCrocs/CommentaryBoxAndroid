package com.example.commentarybox.presentation.ui.screens.insight.facts

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class InterestingFactsViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(getInitialState())
    val uiState: StateFlow<InterestingFactsUiState> = _uiState.asStateFlow()

    private fun getInitialState(): InterestingFactsUiState {
        return InterestingFactsUiState(
            facts = InterestingFactsDummyData.facts,
            currentFactIndex = 0
        )
    }

    fun updateCurrentIndex(index: Int) {
        _uiState.update { it.copy(currentFactIndex = index) }
    }
}