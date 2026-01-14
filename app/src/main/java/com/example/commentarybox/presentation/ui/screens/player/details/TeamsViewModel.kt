package com.example.commentarybox.presentation.ui.screens.player.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.commentarybox.domain.models.Team
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TeamsViewModel @Inject constructor(
    // TODO: Inject your DAO or API service here
    // private val teamsDao: TeamsDao
    // OR
    // private val apiService: ApiService
) : ViewModel() {

    private val _uiState = MutableStateFlow(TeamsUiState(isLoading = true))
    val uiState: StateFlow<TeamsUiState> = _uiState

    init {
        loadTeams(MatchFormat.IPL)
    }

    fun loadTeams(format: MatchFormat) {
        viewModelScope.launch {
            _uiState.value = TeamsUiState(isLoading = true)

            try {
                // TODO: Replace with actual database or API call
                // Example with DAO:
                // val teams = when (format) {
                //     MatchFormat.IPL -> teamsDao.getIplTeams()
                //     MatchFormat.TEST -> teamsDao.getTestTeams()
                //     MatchFormat.ODI -> teamsDao.getOdiTeams()
                //     MatchFormat.T20 -> teamsDao.getT20Teams()
                // }

                // Example with API:
                // val teams = apiService.getTeams(format.name)

                // For now, using mock data
                val teams = getMockTeamsForFormat(format)

                _uiState.value = TeamsUiState(
                    isLoading = false,
                    teams = teams
                )
            } catch (e: Exception) {
                _uiState.value = TeamsUiState(
                    isLoading = false,
                    error = e.message ?: "Failed to load teams"
                )
            }
        }
    }

    // Temporary - remove when you have actual data source
    private fun getMockTeamsForFormat(format: MatchFormat): List<Team> {
        return when (format) {
            MatchFormat.IPL -> iplTeams
            MatchFormat.TEST -> internationalTeams
            MatchFormat.ODI -> internationalTeams
            MatchFormat.T20 -> internationalTeams
        }
    }
}

// Temporary mock data
private val iplTeams = listOf(
    Team("csk", "Chennai Super Kings", "CSK", "", emptyList()),
    Team("dc", "Delhi Capitals", "DC", "", emptyList()),
    Team("gt", "Gujarat Titans", "GT", "", emptyList()),
    Team("kkr", "Kolkata Knight Riders", "KKR", "", emptyList()),
    Team("lsg", "Lucknow Super Giants", "LSG", "", emptyList()),
    Team("mi", "Mumbai Indians", "MI", "", emptyList()),
    Team("pkbs", "Punjab Kings", "PBKS", "", emptyList()),
    Team("rr", "Rajasthan Royals", "RR", "", emptyList()),
    Team("rcb", "Royal Challengers Bangalore", "RCB", "", emptyList()),
    Team("srh", "Sunrisers Hyderabad", "SRH", "", emptyList())
)

private val internationalTeams = listOf(
    Team("ind", "India", "IND", "", emptyList()),
    Team("aus", "Australia", "AUS", "", emptyList()),
    Team("eng", "England", "ENG", "", emptyList()),
    Team("pak", "Pakistan", "PAK", "", emptyList()),
    Team("sa", "South Africa", "SA", "", emptyList()),
    Team("nz", "New Zealand", "NZ", "", emptyList()),
    Team("wi", "West Indies", "WI", "", emptyList()),
    Team("sl", "Sri Lanka", "SL", "", emptyList()),
    Team("ban", "Bangladesh", "BAN", "", emptyList()),
    Team("afg", "Afghanistan", "AFG", "", emptyList())
)