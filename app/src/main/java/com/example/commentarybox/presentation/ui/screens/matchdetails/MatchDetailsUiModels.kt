package com.example.commentarybox.presentation.ui.screens.matchdetails

import androidx.compose.ui.graphics.Color

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName
import kotlinx.serialization.json.JsonObject

enum class MatchTab(val displayName: String) {
    INFO("INFO"),
    LIVE("LIVE"),
    SCORECARD("SCORECARD"),
    COMMENTARY("COMMENTARY")
}


/* ---------- Screen State ---------- */

data class MatchDetailsUiState(
    val matchId: String,
    val header: MatchHeaderUi,
    val hero: ScoreHeroUi,
    val tabs: List<MatchTab>,
    val selectedTab: MatchTab,
    val info: MatchInfoUi,
    val scorecard: ScorecardUi? = null,
    val commentary: List<CommentaryBallUi> = emptyList(),
    val live: LiveMatchTabUi? = null,
    val isLoading: Boolean = false
)

/* ---------- Header ---------- */

data class MatchHeaderUi(
    val title: String,
    val isLive: Boolean
)

/* ---------- Hero Card ---------- */

data class ScoreHeroUi(
    val battingTeam: TeamUi,
    val score: String?,
    val overs: String?,
    val runRate: String?,
    val requiredRate: String?,
    val statusText: String,
    val heroColor: Color,
    val inningsText: String? = null,
    val isLive: Boolean = false
)

/* ---------- Teams ---------- */

data class TeamUi(
    val id: Int,
    val name: String,
    val logoUrl: String?,
    val teamType: String
)

/* ---------- Live Tab ---------- */
data class LiveMatchTabUi(
    val striker: BatterUi,
    val nonStriker: BatterUi,
    val bowler: BowlerUi,
    val winProbability: WinProbabilityUi,
    val thisOver: ThisOverUi
)

data class ThisOverUi(
    val balls: List<String?>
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
    val venueName: String?,
    val venueCity: String?,
    val dateTime: String,
    val umpires: List<String>,
    val squads: List<SquadUi>,
    val toss: String?
)

data class SquadUi(
    val teamName: String,
    val players: List<PlayerUi>
)

data class PlayerUi(
    val name: String,
    val role: String,
    val imageUrl: String?,
    val badge: String?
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
    val isOut: Boolean,
    val dismissalText: String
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
    val economy: Double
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
    val bowler: String,
    val striker: String,
    val nonStriker: String,
    val strikerScore: String,
    val nonStrikerScore: String,
    val type: CommentaryType,
    val summary: String = "",
    val timeAgo: String? = null,
    val overSummary: OverSummaryUi? = null
)

data class OverSummaryUi(
    val over: String,
    val ballsSummary: List<String>,
    val runsInOver: Int,
    val teamShortName: String,
    val score: String,
    val striker: String,
    val strikerScore: String,
    val nonStriker: String,
    val nonStrikerScore: String,
    val bowler: String,
    val bowlerFigures: String
)

enum class CommentaryType {
    DOT, ONE, TWO, THREE, FOUR, SIX, WICKET,
    /* Extras */
    WIDE, NO_BALL, BYE, LEG_BYE,
    /* Milestones */
    FIFTY, CENTURY
}
