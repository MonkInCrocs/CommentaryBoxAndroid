package com.commentarybox.official.presentation.ui.screens.insight

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class InsightCentreViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(getInitialState())
    val uiState: StateFlow<InsightCentreUiState> = _uiState.asStateFlow()

    private fun getInitialState(): InsightCentreUiState {
        return InsightCentreUiState(
            selectedTab = InsightTab.ALL,
            venues = InsightDummyData.venues,
            rules = InsightDummyData.rules,
            matchBasics = InsightDummyData.matchBasics
        )
    }

    fun selectTab(tab: InsightTab) {
        _uiState.update { it.copy(selectedTab = tab) }
    }
}