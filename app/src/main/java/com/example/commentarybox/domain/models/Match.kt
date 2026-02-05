package com.example.commentarybox.domain.models

data class Match(
    val matchId: String,
    val teamAId: Int,
    val teamBId: Int,
    val teamA: Team?,
    val teamB: Team?,
    val matchName: String,
    val series: String?,
    val venueName: String?,
    val toss: String?,
    val umpires: String?,
    val referees: String?,
    val matchType: String?,
    val startTime: String,
    val isLive: Boolean,
    val isUpcoming: Boolean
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