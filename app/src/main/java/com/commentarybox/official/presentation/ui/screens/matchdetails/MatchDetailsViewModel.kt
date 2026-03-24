package com.commentarybox.official.presentation.ui.screens.matchdetails

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.commentarybox.official.data.mapper.toMatchDetailsUi
import com.commentarybox.official.domain.models.DetailedMatchData
import com.commentarybox.official.domain.usecases.match.GetMatchDetailsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MatchDetailsViewModel @Inject constructor(
    private val getMatchDetailsUseCase: GetMatchDetailsUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<MatchDetailsUiState?>(null)
    val uiState: StateFlow<MatchDetailsUiState?> = _uiState

    private val _matchData = MutableStateFlow<DetailedMatchData?>(null)
    val matchData: StateFlow<DetailedMatchData?> = _matchData

    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading

    fun loadMatch(matchId: Int, isLive: Boolean = true, isUpcoming: Boolean = false) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val match = getMatchDetailsUseCase(matchId, isLive, isUpcoming)
                _matchData.value = match
                
                // Keep UI State for backward compatibility or refactor screen to use matchData directly
                val ui = match?.toMatchDetailsUi()
                _uiState.value = ui
                
                Log.d("MATCH_DETAILS", "Loaded match details for $matchId")
            } catch (e: Exception) {
                Log.e("MATCH_DETAILS", "Failed to load match details", e)
                _matchData.value = null
                _uiState.value = null
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun onTabSelected(tab: MatchTab) {
        _uiState.update { it?.copy(selectedTab = tab) }
    }
}

enum class MatchType {
    LIVE,
    PAST,
    UPCOMING
}
