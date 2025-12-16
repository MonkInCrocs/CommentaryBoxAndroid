package com.example.commentarybox.presentation.ui.screens.team.favorite

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.commentarybox.domain.models.Match
import com.example.commentarybox.domain.models.Player
import com.example.commentarybox.domain.models.Team
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class FavoriteTeamUiState(
    val team: Team? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)

class FavoriteTeamViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(FavoriteTeamUiState())
    val uiState: StateFlow<FavoriteTeamUiState> = _uiState.asStateFlow()

    init {
        loadFavoriteTeam()
    }

    fun loadFavoriteTeam(teamId: String = "csk") {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }

            try {
                // Simulate API call
                delay(1000)

                val team = fetchTeam(teamId)
                val players = getSamplePlayers(teamId)
                val upcomingMatches = getSampleUpcomingMatches(teamId)
                val previousMatches = getSamplePreviousMatches(teamId)

                _uiState.update {
                    it.copy(
                        team = team.copy(
                            players = getSamplePlayers(teamId),
                            upcomingMatches = getSampleUpcomingMatches(teamId),
                            previousMatches = getSamplePreviousMatches(teamId)
                        ),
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

    private fun fetchTeam(teamId: String): Team {
        return when (teamId) {
            "csk" -> Team(
                id = "csk",
                name = "Chennai Super Kings",
                shortName = "CSK",
                logoUrl = "https://example.com/csk_logo.png"
            )
            "kkr" -> Team(
                id = "kkr",
                name = "Kolkata Knight Riders",
                shortName = "KKR",
                logoUrl = "https://example.com/kkr_logo.png"
            )
            "mi" -> Team(
                id = "mi",
                name = "Mumbai Indians",
                shortName = "MI",
                logoUrl = "https://example.com/mi_logo.png"
            )
            "rcb" -> Team(
                id = "rcb",
                name = "Royal Challengers Bangalore",
                shortName = "RCB",
                logoUrl = "https://example.com/rcb_logo.png"
            )
            else -> throw IllegalArgumentException("Unknown team ID: $teamId")
        }
    }

    private fun getSamplePlayers(teamId: String): List<Player> {
        return when (teamId) {
            "csk" -> listOf(
                Player(
                    id = "player_1",
                    name = "MS Dhoni",
                    role = "Wicket-Keeper Batter",
                    photoUrl = "https://example.com/dhoni.png",
                    teamId = "csk",
                    battingStyle = "Right-hand",
                    bowlingStyle = "Right-arm medium",
                    matchesPlayed = 250,
                    runs = 5000,
                    wickets = 0,
                    nationality = "India"
                ),
                Player(
                    id = "player_2",
                    name = "Ravindra Jadeja",
                    role = "All-Rounder",
                    photoUrl = "https://example.com/jadeja.png",
                    teamId = "csk",
                    battingStyle = "Left-hand",
                    bowlingStyle = "Left-arm orthodox",
                    matchesPlayed = 220,
                    runs = 2800,
                    wickets = 145,
                    nationality = "India"
                ),
                Player(
                    id = "player_3",
                    name = "Ruturaj Gaikwad",
                    role = "Batter",
                    photoUrl = "https://example.com/ruturaj.png",
                    teamId = "csk",
                    battingStyle = "Right-hand",
                    bowlingStyle = "Right-arm off break",
                    matchesPlayed = 85,
                    runs = 2456,
                    wickets = 2,
                    nationality = "India"
                ),
                Player(
                    id = "player_4",
                    name = "Deepak Chahar",
                    role = "Bowler",
                    photoUrl = "https://example.com/chahar.png",
                    teamId = "csk",
                    battingStyle = "Right-hand",
                    bowlingStyle = "Right-arm medium-fast",
                    matchesPlayed = 95,
                    runs = 345,
                    wickets = 89,
                    nationality = "India"
                ),
                Player(
                    id = "player_5",
                    name = "Shivam Dube",
                    role = "All-Rounder",
                    photoUrl = "https://example.com/dube.png",
                    teamId = "csk",
                    battingStyle = "Left-hand",
                    bowlingStyle = "Right-arm medium",
                    matchesPlayed = 78,
                    runs = 1234,
                    wickets = 23,
                    nationality = "India"
                ),
                Player(
                    id = "player_6",
                    name = "Matheesha Pathirana",
                    role = "Bowler",
                    photoUrl = "https://example.com/pathirana.png",
                    teamId = "csk",
                    battingStyle = "Right-hand",
                    bowlingStyle = "Right-arm fast",
                    matchesPlayed = 34,
                    runs = 45,
                    wickets = 56,
                    nationality = "Sri Lanka"
                )
            )
            "kkr" -> listOf(
                Player(
                    id = "player_7",
                    name = "Shreyas Iyer",
                    role = "Batter",
                    photoUrl = "https://example.com/iyer.png",
                    teamId = "kkr",
                    battingStyle = "Right-hand",
                    bowlingStyle = "Right-arm off break",
                    matchesPlayed = 115,
                    runs = 3567,
                    wickets = 5,
                    nationality = "India"
                ),
                Player(
                    id = "player_8",
                    name = "Andre Russell",
                    role = "All-Rounder",
                    photoUrl = "https://example.com/russell.png",
                    teamId = "kkr",
                    battingStyle = "Right-hand",
                    bowlingStyle = "Right-arm fast",
                    matchesPlayed = 145,
                    runs = 2345,
                    wickets = 78,
                    nationality = "West Indies"
                ),
                Player(
                    id = "player_9",
                    name = "Sunil Narine",
                    role = "All-Rounder",
                    photoUrl = "https://example.com/narine.png",
                    teamId = "kkr",
                    battingStyle = "Left-hand",
                    bowlingStyle = "Right-arm off break",
                    matchesPlayed = 165,
                    runs = 1234,
                    wickets = 187,
                    nationality = "West Indies"
                ),
                Player(
                    id = "player_10",
                    name = "Varun Chakravarthy",
                    role = "Bowler",
                    photoUrl = "https://example.com/varun.png",
                    teamId = "kkr",
                    battingStyle = "Right-hand",
                    bowlingStyle = "Right-arm leg break",
                    matchesPlayed = 67,
                    runs = 89,
                    wickets = 95,
                    nationality = "India"
                )
            )
            else -> emptyList()
        }
    }

    private fun getSampleUpcomingMatches(teamId: String): List<Match> {
        val teamShort = teamId.uppercase()
        return listOf(
            Match(
                id = "match_1",
                teamA = when (teamId) {
                    "csk" -> "Chennai Super Kings"
                    "kkr" -> "Kolkata Knight Riders"
                    "mi" -> "Mumbai Indians"
                    "rcb" -> "Royal Challengers Bangalore"
                    else -> "Team"
                },
                teamB = "Royal Challengers Bangalore",
                scoreA = "",
                scoreB = "",
                teamALogo = "https://example.com/${teamId}_logo.png",
                teamBLogo = "https://example.com/rcb_logo.png",
                isUpcoming = true,
                date = "15 Dec 2024",
                venue = "M. A. Chidambaram Stadium, Chennai",
                startTime = "19:30 IST",
                oversA = "",
                oversB = "",
                isLive = false
            ),
            Match(
                id = "match_2",
                teamA = "Mumbai Indians",
                teamB = when (teamId) {
                    "csk" -> "Chennai Super Kings"
                    "kkr" -> "Kolkata Knight Riders"
                    "mi" -> "Mumbai Indians"
                    "rcb" -> "Royal Challengers Bangalore"
                    else -> "Team"
                },
                scoreA = "",
                scoreB = "",
                teamALogo = "https://example.com/mi_logo.png",
                teamBLogo = "https://example.com/${teamId}_logo.png",
                isUpcoming = true,
                date = "18 Dec 2024",
                venue = "Wankhede Stadium, Mumbai",
                startTime = "15:30 IST",
                oversA = "",
                oversB = "",
                isLive = false
            )
        )
    }

    private fun getSamplePreviousMatches(teamId: String): List<Match> {
        val teamShort = teamId.uppercase()
        return listOf(
            Match(
                id = "match_3",
                teamA = when (teamId) {
                    "csk" -> "Chennai Super Kings"
                    "kkr" -> "Kolkata Knight Riders"
                    "mi" -> "Mumbai Indians"
                    "rcb" -> "Royal Challengers Bangalore"
                    else -> "Team"
                },
                teamB = "Sunrisers Hyderabad",
                scoreA = "178/5",
                scoreB = "175/8",
                teamALogo = "https://example.com/${teamId}_logo.png",
                teamBLogo = "https://example.com/srh_logo.png",
                isUpcoming = false,
                date = "10 Dec 2024",
                venue = "Rajiv Gandhi International Stadium",
                startTime = "19:30 IST",
                oversA = "",
                oversB = "",
                isLive = false
            ),
            Match(
                id = "match_4",
                teamA = "Delhi Capitals",
                teamB = when (teamId) {
                    "csk" -> "Chennai Super Kings"
                    "kkr" -> "Kolkata Knight Riders"
                    "mi" -> "Mumbai Indians"
                    "rcb" -> "Royal Challengers Bangalore"
                    else -> "Team"
                },
                scoreA = "189/6",
                scoreB = "192/4",
                teamALogo = "https://example.com/dc_logo.png",
                teamBLogo = "https://example.com/${teamId}_logo.png",
                isUpcoming = false,
                date = "5 Dec 2024",
                venue = "Arun Jaitley Stadium, Delhi",
                startTime = "15:30 IST",
                oversA = "",
                oversB = "",
                isLive = false
            ),
            Match(
                id = "match_5",
                teamA = when (teamId) {
                    "csk" -> "Chennai Super Kings"
                    "kkr" -> "Kolkata Knight Riders"
                    "mi" -> "Mumbai Indians"
                    "rcb" -> "Royal Challengers Bangalore"
                    else -> "Team"
                },
                teamB = "Punjab Kings",
                scoreA = "201/3",
                scoreB = "198/7",
                teamALogo = "https://example.com/${teamId}_logo.png",
                teamBLogo = "https://example.com/pbks_logo.png",
                isUpcoming = false,
                date = "28 Nov 2024",
                venue = "IS Bindra Stadium, Mohali",
                startTime = "19:30 IST",
                oversA = "",
                oversB = "",
                isLive = false
            )
        )
    }
}