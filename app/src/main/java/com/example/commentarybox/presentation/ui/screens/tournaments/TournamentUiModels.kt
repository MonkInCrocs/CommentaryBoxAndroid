package com.example.commentarybox.presentation.ui.screens.tournaments

enum class TournamentStatus {
    LIVE, UPCOMING, PAST
}

data class TournamentSection(
    val status: TournamentStatus,
    val tournaments: List<TournamentUi>
)

enum class TournamentCategory {
    ALL,
    INTERNATIONAL,
    T20_LEAGUES,
    WOMEN
}

data class TournamentUi(
    val id: String,
    val name: String,
    val year: Int,
    val logoKey: String,
    val matches: Int,
    val startDate: String,
    val endDate: String,
    val category: TournamentCategory,
    val timeStatus: TournamentStatus
)

data class TournamentYearSection(
    val year: Int,
    val tournaments: List<TournamentUi>
)

data class MatchUiModel(
    val matchId: Int,
    val matchNumber: Int?,
    val venue: String?,
    val dateTime: String?,           // ISO / formatted string
    val team1: TeamScoreUiModel,
    val team2: TeamScoreUiModel,
    val resultText: String?,
    val status: MatchStatus
)

data class TeamScoreUiModel(
    val teamId: Int,
    val shortName: String,
    val logoUrl: String?,     // URL from DB / CDN
    val runs: Int?,
    val wickets: Int?,
    val overs: Float?
)

enum class MatchStatus { UPCOMING, LIVE, COMPLETED, ABANDONED }

data class TeamStandingUiModel(
    val position: Int,
    val teamShortName: String,
    val matches: Int,
    val wins: Int,
    val losses: Int,
    val noResult: Int,
    val points: Int,
    val netRunRate: String
)

data class PointsTableUiModel(
    val standings: List<TeamStandingUiModel>
)

data class StatItemUiModel(
    val title: String,        // "Most Runs"
    val playerName: String,
    val playerImage: Int,
    val teamShort: String,
    val value: String         // "750 Runs", "127 (63)"
)

data class TeamUiModel(
    val id: Int,
    val name: String,
    val shortName: String,
    val logo: Int
)

data class TournamentUiState(
    val tournamentName: String,
    val selectedTab: TournamentTab,
    val matches: List<MatchUiModel>,
    val pointsTable: PointsTableUiModel,
    val stats: List<StatItemUiModel>,
    val teams: List<TeamUiModel>
)

data class TeamScoreUi(
    val teamShortName: String,
    val score: String,
    val overs: String
)
