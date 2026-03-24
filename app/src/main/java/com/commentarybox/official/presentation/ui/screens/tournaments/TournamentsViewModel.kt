package com.commentarybox.official.presentation.ui.screens.tournaments

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.commentarybox.official.domain.models.DBUpcomingMatch
import com.commentarybox.official.domain.models.PreviousMatch
import com.commentarybox.official.domain.usecases.match.GetLeagueStandingsUseCase
import com.commentarybox.official.domain.usecases.match.GetPreviousMatchesUseCase
import com.commentarybox.official.domain.usecases.match.GetUpcomingMatchesUseCase
import com.commentarybox.official.domain.models.DBLeagueStanding
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import com.commentarybox.official.BuildConfig
import com.commentarybox.official.presentation.ui.screens.home.LiveSectionItemType
import com.commentarybox.official.presentation.ui.mappers.toLiveMatchUi
import javax.inject.Inject

@HiltViewModel
class TournamentsViewModel @Inject constructor(
    private val getUpcomingMatchesUseCase: GetUpcomingMatchesUseCase,
    private val getPreviousMatchesUseCase: GetPreviousMatchesUseCase,
    private val getLeagueStandingsUseCase: GetLeagueStandingsUseCase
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

                val dbStandings = getLeagueStandingsUseCase()
                val groupedStandings = dbStandings.groupBy { it.stageName ?: "Points Table" }
                    .map { (stageName, standings) ->
                        PointsTableSection(
                            groupName = stageName,
                            standings = standings.map { dbItem ->
                                TeamStandingUiModel(
                                    position = dbItem.position ?: 0,
                                    teamName = dbItem.team?.name ?: "Unknown",
                                    teamShortName = dbItem.team?.teamCode ?: "UNK",
                                    matches = dbItem.played ?: 0,
                                    wins = dbItem.won ?: 0,
                                    losses = dbItem.lost ?: 0,
                                    noResult = dbItem.noresult ?: 0,
                                    points = dbItem.points ?: 0,
                                    netRunRate = String.format("%.3f", dbItem.nettoRunRate ?: 0.0),
                                    logoUrl = (dbItem.team?.teamFlag ?: dbItem.team?.imagePath).toSupabaseLogoUrl()
                                )
                            }
                        )
                    }
                _pointsTables.value = groupedStandings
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

    private fun String?.toSupabaseLogoUrl(): String {
        if (this == null || this.isEmpty()) return ""
        if (this.startsWith("http")) return this
        return "${BuildConfig.SUPABASE_URL}/storage/v1/object/public/logos/$this"
    }
}
