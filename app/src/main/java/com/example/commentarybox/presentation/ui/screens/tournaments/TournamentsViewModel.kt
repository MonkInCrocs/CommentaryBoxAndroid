package com.example.commentarybox.presentation.ui.screens.tournaments

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.commentarybox.domain.models.DBUpcomingMatch
import com.example.commentarybox.domain.models.PreviousMatch
import com.example.commentarybox.domain.usecases.match.GetPreviousMatchesUseCase
import com.example.commentarybox.domain.usecases.match.GetUpcomingMatchesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TournamentsViewModel @Inject constructor(
    private val getUpcomingMatchesUseCase: GetUpcomingMatchesUseCase,
    private val getPreviousMatchesUseCase: GetPreviousMatchesUseCase
) : ViewModel() {

    private val _upcomingMatches = MutableStateFlow<List<MatchUiModel>>(emptyList())
    val upcomingMatches: StateFlow<List<MatchUiModel>> = _upcomingMatches.asStateFlow()

    private val _previousMatches = MutableStateFlow<List<MatchUiModel>>(emptyList())
    val previousMatches: StateFlow<List<MatchUiModel>> = _previousMatches.asStateFlow()

    private val _pointsTables = MutableStateFlow<List<PointsTableSection>>(emptyList())
    val pointsTables: StateFlow<List<PointsTableSection>> = _pointsTables.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    init {
        loadData()
    }

    private fun loadData() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                Log.d("TournamentsVM", "Fetching matches...")
                val dbUpcoming = getUpcomingMatchesUseCase()
                val dbPrevious = getPreviousMatchesUseCase()

                Log.d("TournamentsVM", "Fetched ${dbUpcoming.size} upcoming and ${dbPrevious.size} previous matches")

                _upcomingMatches.value = dbUpcoming.map { it.toMatchUi() }
                _previousMatches.value = dbPrevious.map { it.toMatchUi() }

                // Mock points table for now
                _pointsTables.value = listOf(
                    PointsTableSection(
                        groupName = "Group A",
                        standings = listOf(
                            TeamStandingUiModel(1, "India", "IND", 4, 4, 0, 0, 8, "+1.137"),
                            TeamStandingUiModel(2, "USA", "USA", 4, 2, 1, 1, 5, "+0.127"),
                            TeamStandingUiModel(3, "Pakistan", "PAK", 4, 2, 2, 0, 4, "+0.131"),
                            TeamStandingUiModel(4, "Canada", "CAN", 4, 1, 3, 0, 2, "-0.493")
                        )
                    )
                )
            } catch (e: Exception) {
                Log.e("TournamentsVM", "Error loading data", e)
                _error.value = e.localizedMessage ?: e.javaClass.simpleName
            } finally {
                _isLoading.value = false
            }
        }
    }

    private fun DBUpcomingMatch.toMatchUi(): MatchUiModel {
        return MatchUiModel(
            matchId = matchId,
            matchNumber = 0,
            matchType = matchType ?: "T20",
            venue = venue?.name ?: "TBD",
            dateTime = startTimeString ?: "",
            team1 = TeamScoreUiModel(
                id = team1Id ?: 0,
                name = team1?.name ?: "",
                teamCode = team1?.teamCode ?: "",
                logoUrl = team1?.teamFlag ?: team1?.imagePath,
                runs = null,
                wickets = null,
                overs = null
            ),
            team2 = TeamScoreUiModel(
                id = team2Id ?: 0,
                name = team2?.name ?: "",
                teamCode = team2?.teamCode ?: "",
                logoUrl = team2?.teamFlag ?: team2?.imagePath,
                runs = null,
                wickets = null,
                overs = null
            ),
            resultText = status,
            status = MatchStatus.UPCOMING
        )
    }

    private fun PreviousMatch.toMatchUi(): MatchUiModel {
        return MatchUiModel(
            matchId = matchId,
            matchNumber = 0,
            matchType = matchType ?: "Unknown",
            venue = venue?.name ?: "TBD",
            dateTime = startTimeString ?: "",
            team1 = TeamScoreUiModel(
                id = team1Id ?: 0,
                name = team1?.name ?: "",
                teamCode = team1?.teamCode ?: "",
                logoUrl = team1?.teamFlag ?: team1?.imagePath,
                runs = team1Runs,
                wickets = team1Wickets,
                overs = team1Overs
            ),
            team2 = TeamScoreUiModel(
                id = team2Id ?: 0,
                name = team2?.name ?: "",
                teamCode = team2?.teamCode ?: "",
                logoUrl = team2?.teamFlag ?: team2?.imagePath,
                runs = team2Runs,
                wickets = team2Wickets,
                overs = team2Overs
            ),
            resultText = note,
            status = MatchStatus.COMPLETED
        )
    }
}
