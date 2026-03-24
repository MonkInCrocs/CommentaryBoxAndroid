package com.commentarybox.official.presentation.ui.screens.tournaments

enum class TournamentTab {
    MATCHES, POINTS, STATS, TEAMS
}

enum class TournamentStatus {
    PREVIOUS, UPCOMING, POINTS_TABLE, LIVE, PAST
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

data class TeamStandingUiModel(
    val position: Int,
    val teamName: String,
    val teamShortName: String,
    val matches: Int,
    val wins: Int,
    val losses: Int,
    val noResult: Int,
    val points: Int,
    val netRunRate: String,
    val logoUrl: String? = null
)

data class PointsTableSection(
    val groupName: String,
    val standings: List<TeamStandingUiModel>
)

data class TournamentUiState(
    val tournamentName: String,
    val selectedTab: TournamentTab = TournamentTab.MATCHES,
    val matches: List<MatchUiModel> = emptyList(),
    val pointsTable: PointsTableUiModel = PointsTableUiModel(emptyList()),
    val stats: List<StatItemUiModel> = emptyList(),
    val teams: List<TeamUiModel> = emptyList()
)

data class PointsTableUiModel(
    val standings: List<TeamStandingUiModel> = emptyList(),
    val groups: List<PointsTableSection> = emptyList()
)

data class MatchUiModel(
    val matchId: Int,
    val matchNumber: Int,
    val matchType: String,
    val venue: String,
    val dateTime: String,
    val team1: TeamScoreUiModel,
    val team2: TeamScoreUiModel,
    val resultText: String?,
    val status: MatchStatus
)

data class TeamScoreUiModel(
    val id: Int,
    val name: String,
    val teamCode: String,
    val logoUrl: String?,
    val runs: Int?,
    val wickets: Int?,
    val overs: Double?
)

enum class MatchStatus {
    UPCOMING, LIVE, COMPLETED
}

data class StatItemUiModel(
    val title: String,
    val playerName: String,
    val playerImage: Int,
    val teamShort: String,
    val value: String
)

data class TeamUiModel(
    val id: Int,
    val name: String,
    val shortName: String,
    val logo: Int
)
