package com.example.commentarybox.presentation.ui.screens.home

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.commentarybox.domain.usecases.match.GetLiveMatchesUseCase
import com.example.commentarybox.domain.usecases.match.GetPreviousMatchesUseCase
import com.example.commentarybox.domain.usecases.match.GetUpcomingMatchesUseCase
import com.example.commentarybox.domain.utils.finishedWithinHours
import com.example.commentarybox.presentation.ui.mappers.toLiveMatchUi
import com.example.commentarybox.presentation.ui.mappers.toUpcomingMatchUi
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getLiveMatchesUseCase: GetLiveMatchesUseCase,
    private val getUpcomingMatchesUseCase: GetUpcomingMatchesUseCase,
    private val getPreviousMatchesUseCase: GetPreviousMatchesUseCase
) : ViewModel() {
    private val MAX_CAROUSEL_ITEMS = 5
    private val RECENT_FINISH_WINDOW_HOURS = 12
    private val _uiState = MutableStateFlow(HomeUiState(isLoading = true))
    val uiState: StateFlow<HomeUiState> = _uiState
    init {
        loadHomeData()
    }
    private fun loadHomeData() {
        viewModelScope.launch {
            val liveMatches = getLiveMatchesUseCase()
            val finishedMatches = getPreviousMatchesUseCase()
            val upcomingMatches = getUpcomingMatchesUseCase()
            val recentFinished = finishedMatches
                .filter { it.finishedWithinHours(RECENT_FINISH_WINDOW_HOURS) }
                .ifEmpty {
                    finishedMatches
                        .sortedByDescending { it.startTime }
                        .take(3) // fallback
                }
            val liveUi = liveMatches.map {
                it.toLiveMatchUi(LiveSectionItemType.LIVE)
            }

            val recentUi = recentFinished.map {
                it.toLiveMatchUi(LiveSectionItemType.RECENTLY_FINISHED)
            }
            val liveSectionItems =
                (liveUi + recentUi)
                    .sortedWith(compareByDescending<LiveMatchUi> {
                            it.sectionType == LiveSectionItemType.LIVE
                        }.thenByDescending { it.startTime }
                    )
                    .take(MAX_CAROUSEL_ITEMS)
            Log.d("HOME_VM", "Live Matches Size: ${liveMatches.size}")
            Log.d("HOME_VM", "Upcoming Matches Size: ${upcomingMatches.size}")
            Log.d("HOME_VM", "Finished Matches Size: ${finishedMatches.size}")
            Log.d("HOME_VM", "Recent Finished Matches Size: ${recentFinished.size}")
            _uiState.value = HomeUiState(
                liveMatches = liveSectionItems,
                upcomingMatches = upcomingMatches.take(MAX_CAROUSEL_ITEMS).map { it.toUpcomingMatchUi() },
                featureCards = defaultFeatures(),
                isLoading = false
            )
        }
    }
    private fun defaultFeatures() = listOf(
        HomeFeature("Stats", "stats"),
        HomeFeature("Rankings", "rankings"),
        HomeFeature("Player Details", "teams"),
        HomeFeature("Archive", "archive"),
        HomeFeature("Teams", "teams")
    )
}
