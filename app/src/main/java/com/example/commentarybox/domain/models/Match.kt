package com.example.commentarybox.domain.models

data class Match(
    val matchId: String,           // UUID from DB
    val teamAId: String?,          // UUID
    val teamBId: String?,          // UUID
    val teamA: Team? = null,
    val teamB: Team? = null,
    val matchName: String? = null,
    val series: String? = null,
    val venueName: String? = null,
    val toss: String? = null,
    val umpires: String? = null,
    val referees: String? = null,
    val matchType: String? = null,
    val startTime: String? = null,
    val isLive: Boolean = false,
    val isUpcoming: Boolean = false
)

data class Scorecard(
    val innings: List<InningsScorecard>
)

data class InningsScorecard(
    val team: Team,
    val inningsLabel: String,
    val batting: BattingInnings,
    val bowling: BowlingInnings,
    val partnerships: List<Partnership>,
    val fallOfWickets: List<FallOfWicket>
)

data class BattingInnings(
    val team: Team,
    val batsmen: List<Batsman>,
    val extras: String,
    val total: String
)

data class BowlingInnings(
    val bowlers: List<Bowler>
)

data class Batsman(
    val name: String,
    val runs: Int,
    val balls: Int,
    val fours: Int,
    val sixes: Int,
    val strikeRate: String,
    val isOut: Boolean,
    val dismissalText: String
)

data class Partnership(
    val players: String,
    val runs: String
)

data class FallOfWicket(
    val score: String,
    val batsman: String
)