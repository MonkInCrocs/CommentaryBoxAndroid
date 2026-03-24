package com.commentarybox.official.presentation.ui.screens.home

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.commentarybox.official.domain.usecases.match.GetLiveMatchesUseCase
import com.commentarybox.official.domain.usecases.match.GetPreviousMatchesUseCase
import com.commentarybox.official.domain.usecases.match.GetUpcomingMatchesUseCase
import com.commentarybox.official.domain.utils.finishedWithinHours
import com.commentarybox.official.presentation.ui.mappers.toLiveMatchUi
import com.commentarybox.official.presentation.ui.mappers.toUpcomingMatchUi
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getLiveMatchesUseCase: GetLiveMatchesUseCase,
    private val getUpcomingMatchesUseCase: GetUpcomingMatchesUseCase,
    private val getPreviousMatchesUseCase: GetPreviousMatchesUseCase
) : ViewModel() {
    private val MAX_CAROUSEL_ITEMS = 3
    private val RECENT_FINISH_WINDOW_HOURS = 12
    private val _uiState = MutableStateFlow(HomeUiState(isLoading = true))
    val uiState: StateFlow<HomeUiState> = _uiState

    init {
        loadHomeData()
    }

    private fun loadHomeData() {
        viewModelScope.launch {
            try {
                val liveMatches = getLiveMatchesUseCase()
                val finishedMatches = getPreviousMatchesUseCase()
                val upcomingMatches = getUpcomingMatchesUseCase()

                val liveUi = liveMatches.map {
                    it.toLiveMatchUi(LiveSectionItemType.LIVE)
                }.take(MAX_CAROUSEL_ITEMS)

                Log.d("HOME_VM", "Live Matches Size: ${liveMatches.size}")
                Log.d("HOME_VM", "Upcoming Matches Size: ${upcomingMatches.size}")
                Log.d("HOME_VM", "Finished Matches Size: ${finishedMatches.size}")

                _uiState.value = HomeUiState(
                    liveMatches = liveUi,
                    upcomingMatches = upcomingMatches.take(MAX_CAROUSEL_ITEMS).map { it.toUpcomingMatchUi() },
                    isLoading = false
                )
            } catch (e: Exception) {
                Log.e("HOME_VM", "Error loading data", e)
                _uiState.value = _uiState.value.copy(isLoading = false, error = e.localizedMessage)
            }
        }
    }

}
