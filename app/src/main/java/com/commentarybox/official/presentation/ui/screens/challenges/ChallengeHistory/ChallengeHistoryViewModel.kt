package com.commentarybox.official.presentation.ui.screens.challenges.history

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class ChallengeHistoryViewModel @Inject constructor(
    // TODO: Inject repository when backend is ready
) : ViewModel() {

    private val _uiState = MutableStateFlow(getInitialState())
    val uiState: StateFlow<ChallengeHistoryUiState> = _uiState.asStateFlow()

    private fun getInitialState(): ChallengeHistoryUiState {
        // TODO: Fetch from backend
        return ChallengeHistoryUiState(
            selectedTab = HistoryTab.ALL,
            challenges = ChallengeHistoryDummyData.challenges,
            totalChallengesCompleted = 45,
            currentStreak = 7,
            longestStreak = 15,
            averageScore = 78
        )
    }

    fun selectTab(tab: HistoryTab) {
        _uiState.update {
            it.copy(
                selectedTab = tab,
                challenges = filterChallenges(tab)
            )
        }
    }

    private fun filterChallenges(tab: HistoryTab): List<ChallengeHistoryItem> {
        val allChallenges = ChallengeHistoryDummyData.challenges

        return when (tab) {
            HistoryTab.ALL -> allChallenges
            HistoryTab.MINI -> allChallenges.filter { it.type == ChallengeType.MINI }
            HistoryTab.DAILY -> allChallenges.filter { it.type == ChallengeType.DAILY }
        }
    }

    // TODO: Add function to load more challenges (pagination)
    // TODO: Add function to fetch challenge details by ID
}