package com.example.commentarybox.domain.models

data class Match(
    val matchId: Int,
    val teamA: Team?,
    val teamB: Team?,
    val teamAId: Int,
    val teamBId: Int,
    val playingSquads: List<PlayingSquad>,
    val scoreA: String?,
    val oversA: String?,
    val scoreB: String?,
    val oversB: String?,
    val battingTeamId: Int?,
    val battingScore: Int?,
    val battingWickets: Int?,
    val battingOvers: Double?,
    val teamALogo: String,
    val teamBLogo: String,
    val teamAShort: String,
    val teamBShort: String,
    val note: String?,
    val isUpcoming: Boolean,
    val isLive: Boolean,
    val startTimeMillis: Long?,
    val endTimeMillis: Long?,
    val startTime: String,
    val date: String?,
    val venueName: String?,
    val venueCity: String?,
    val liveData: LiveMatch? = null,
    val scorecard: Scorecard? = null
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