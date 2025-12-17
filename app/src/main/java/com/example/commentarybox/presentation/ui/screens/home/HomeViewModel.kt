package com.example.commentarybox.presentation.ui.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.commentarybox.domain.usecases.match.GetLiveMatchUseCase
import com.example.commentarybox.domain.usecases.team.GetUpcomingMatchesUseCase
import com.example.commentarybox.presentation.ui.mappers.toLiveMatchUi
import com.example.commentarybox.presentation.ui.mappers.toUpcomingMatchUi
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getLiveMatchUseCase: GetLiveMatchUseCase,
    private val getUpcomingMatchesUseCase: GetUpcomingMatchesUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(HomeUiState(isLoading = true))
    val uiState: StateFlow<HomeUiState> = _uiState

    init {
        loadHomeData()
    }
    private fun loadHomeData() {
        viewModelScope.launch {
            val liveMatch = getLiveMatchUseCase()
            val upcomingMatches = getUpcomingMatchesUseCase()

            _uiState.value = HomeUiState(
                liveMatch = liveMatch?.toLiveMatchUi(),
                upcomingMatches = upcomingMatches.map { it.toUpcomingMatchUi() },
                featureCards = defaultFeatures(),
                isLoading = false
            )
        }
    }
    private fun defaultFeatures() = listOf(
        HomeFeature("Stats", "stats"),
        HomeFeature("Rankings", "rankings"),
        HomeFeature("Tournaments", "tournaments"),
        HomeFeature("Archive", "archive")
    )
}
