// presentation/ui/screens/team/favorite/FavoriteTeamViewModel.kt
package com.commentarybox.official.presentation.ui.screens.team.favorite

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.commentarybox.official.domain.usecases.match.GetPreviousMatchesUseCase
import com.commentarybox.official.domain.usecases.team.GetTeamUseCase
import com.commentarybox.official.domain.usecases.team.GetTeamPlayersUseCase
import com.commentarybox.official.domain.usecases.match.GetUpcomingMatchesUseCase
import com.commentarybox.official.presentation.ui.screens.team.favorite.toTeamUi
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FavoriteTeamViewModel @Inject constructor(
    private val getTeamUseCase: GetTeamUseCase,
    private val getTeamPlayersUseCase: GetTeamPlayersUseCase,
    private val getUpcomingMatchesUseCase: GetUpcomingMatchesUseCase,
    private val getPreviousMatchesUseCase: GetPreviousMatchesUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(FavoriteTeamUiState())
    val uiState: StateFlow<FavoriteTeamUiState> = _uiState.asStateFlow()

    init {
        loadFavoriteTeam()
    }

    fun loadFavoriteTeam(teamId: Int = 1001) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }

            try {
                // 1️⃣ Fetch domain data
                val team = getTeamUseCase(teamId)
                val players = getTeamPlayersUseCase(teamId)

                val upcomingMatches = getUpcomingMatchesUseCase()
                    .filter { it.team1Id == teamId || it.team2Id == teamId }

                val previousMatches = getPreviousMatchesUseCase()
                    .filter { it.team1Id == teamId || it.team2Id == teamId }

                // 2️⃣ Map to UI model
                val teamUi = team?.toTeamUi(
                    players = players,
                    upcomingMatches = upcomingMatches,
                    previousMatches = previousMatches
                )

                // 3️⃣ Update UI state
                _uiState.update {
                    it.copy(
                        team = teamUi,
                        isLoading = false
                    )
                }

            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = e.message ?: "Failed to load team data"
                    )
                }
            }
        }
    }

    fun retry() {
        loadFavoriteTeam()
    }
}