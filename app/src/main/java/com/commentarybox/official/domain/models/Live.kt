package com.commentarybox.official.domain.models

data class LiveMatch(
    val striker: Batter,
    val nonStriker: Batter,
    val bowler: Bowler,
    val thisOver: List<String>,
    val balls: List<Ball>
)

data class Batter(
    val playerName: String,
    val runs: Int,
    val ballsFaced: Int,
    val isOnStrike: Boolean
)

data class Bowler(
    val playerName: String,
    val overs: String,
    val runs: Int,
    val wickets: Int,
    val economy: Double
)

data class Ball(
    val runs: Int?,
    val isFour: Boolean,
    val isSix: Boolean,
    val isWicket: Boolean
)