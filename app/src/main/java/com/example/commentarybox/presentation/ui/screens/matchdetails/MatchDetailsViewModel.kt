package com.example.commentarybox.presentation.ui.screens.matchdetails

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.commentarybox.data.mapper.toMatchDetailsUi
import com.example.commentarybox.domain.repository.MatchDetailsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MatchDetailsViewModel(
    private val matchId: String,
    private val matchType: MatchType,
    private val repository: MatchDetailsRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<MatchDetailsUiState?>(null)
    val uiState: StateFlow<MatchDetailsUiState?> = _uiState

    init {
        loadMatchDetails()
    }

    private fun loadMatchDetails() {
        viewModelScope.launch {

            val uiState = when (matchType) {

                MatchType.LIVE ->
                    repository.getLiveMatch(matchId)
                        ?.toMatchDetailsUi()

                MatchType.PAST ->
                    repository.getPastMatch(matchId)
                        ?.toMatchDetailsUi()

                MatchType.UPCOMING ->
                    repository.getUpcomingMatch(matchId)
                        ?.toMatchDetailsUi()
            }

            _uiState.value = uiState
        }
    }

    fun onTabSelected(tab: MatchTab) {
        _uiState.update { current ->
            current?.copy(selectedTab = tab)
        }
    }
}

/* ---------- Match Type ---------- */

enum class MatchType {
    LIVE,
    PAST,
    UPCOMING
}
