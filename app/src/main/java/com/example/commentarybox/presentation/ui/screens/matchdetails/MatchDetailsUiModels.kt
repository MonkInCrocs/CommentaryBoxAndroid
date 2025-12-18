package com.example.commentarybox.presentation.ui.screens.matchdetails

import androidx.compose.ui.graphics.Color

/* ---------- Screen State ---------- */

data class MatchDetailsUiState(
    val matchId: String,
    val header: MatchHeaderUi,
    val hero: ScoreHeroUi,
    val tabs: List<MatchTab>,
    val selectedTab: MatchTab,
    val info: MatchInfoUi,
    val scorecard: ScorecardUi?,
    val commentary: List<CommentaryBallUi>,
    val live: LiveMatchUi?,
    val isLoading: Boolean = false
)

/* ---------- Header ---------- */

data class MatchHeaderUi(
    val title: String, // "IND vs AUS"
    val isLive: Boolean
)

/* ---------- Hero Card ---------- */

data class ScoreHeroUi(
    val battingTeam: TeamUi,
    val score: String?,       // "266/4"
    val overs: String?,       // "(45.0/50)"
    val runRate: String?,     // "5.91"
    val requiredRate: String?,// "9.00"
    val statusText: String,   // "India need 45 runs in 30 balls"
    val heroColor: Color,     // Based on batting team
    val inningsText: String? = null,
    val isLive: Boolean = false
)

/* ---------- Teams ---------- */

data class TeamUi(
    val name: String,
    val shortName: String,
    val logoKey: String
)

/* ---------- Tabs ---------- */

enum class MatchTab {
    INFO,
    LIVE,
    SCORECARD,
    COMMENTARY
}

/* ---------- Live Tab ---------- */
data class LiveMatchUi(
    val striker: BatterUi,
    val nonStriker: BatterUi,
    val bowler: BowlerUi,
    val winProbability: WinProbabilityUi,
    val thisOver: ThisOverUi
)

data class ThisOverUi(
    val balls: List<String>
)

data class BatterUi(
    val name: String,
    val runs: Int,
    val balls: Int,
    val isOnStrike: Boolean
)

data class WinProbabilityUi(
    val teamA: Int,
    val draw: Int,
    val teamB: Int
)

/* ---------- Info Tab ---------- */

data class MatchInfoUi(
    val venue: String,
    val dateTime: String,
    val umpires: List<String>,
    val squads: List<TeamSquadUi>,
    val toss: String?
)

data class TeamSquadUi(
    val team: TeamUi,
    val players: List<String>
)

/* ---------- Scorecard ---------- */

data class InningsScorecardUi(
    val team: TeamUi,
    val inningsLabel: String,
    val batting: BattingInningsUi,
    val bowling: BowlingInningsUi,
    val partnerships: List<PartnershipUi>,
    val fallOfWickets: List<FallOfWicketUi>
)

data class ScorecardUi(
    val innings: List<InningsScorecardUi>
)

data class BattingInningsUi(
    val team: TeamUi,
    val batsmen: List<BatsmanUi>,
    val extras: String,
    val total: String
)

data class BowlingInningsUi(
    val bowlers: List<BowlerUi>
)

data class BatsmanUi(
    val name: String,
    val runs: Int,
    val balls: Int,
    val fours: Int,
    val sixes: Int,
    val strikeRate: String,
    val isOut: Boolean
)

data class LiveBatsmanUi(
    val name: String,
    val runs: Int,
    val balls: Int,
    val fours: Int,
    val sixes: Int,
    val strikeRate: Float,
    val isOnStrike: Boolean
)

data class BowlerUi(
    val name: String,
    val overs: String,
    val runs: Int,
    val wickets: Int,
    val economy: String
)

data class PartnershipUi(
    val players: String,
    val runs: String
)

data class FallOfWicketUi(
    val score: String,
    val batsman: String
)

/* ---------- Commentary ---------- */

data class CommentaryBallUi(
    val over: String,
    val text: String,
    val summary: String,
    val type: CommentaryType,
    val timestamp: String
)

enum class CommentaryType {
    DOT, ONE, TWO, THREE, FOUR, SIX, WICKET,
    /* Extras */
    WIDE, NO_BALL, BYE, LEG_BYE,
    /* Milestones */
    FIFTY, CENTURY
}
