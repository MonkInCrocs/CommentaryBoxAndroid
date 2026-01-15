package com.example.commentarybox.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ScorecardDto(
    val innings: List<InningsScorecardDto>
)

@Serializable
data class InningsScorecardDto(
    @SerialName("team_id")
    val teamId: Int,

    @SerialName("team_name")
    val teamName: String,

    @SerialName("innings_label")
    val inningsLabel: String,

    val batting: BattingInningsDto,
    val bowling: BowlingInningsDto,

    val partnerships: List<PartnershipDto> = emptyList(),

    @SerialName("fall_of_wickets")
    val fallOfWickets: List<FallOfWicketDto> = emptyList()
)

/* ---------- Batting ---------- */

@Serializable
data class BattingInningsDto(
    val batsmen: List<BatsmanDto>,
    val extras: String,
    val total: String
)

@Serializable
data class BatsmanDto(
    val name: String,
    val runs: Int,
    val balls: Int,
    val fours: Int,
    val sixes: Int,

    @SerialName("strike_rate")
    val strikeRate: String,

    @SerialName("dismissal")
    val dismissalText: String
)

/* ---------- Bowling ---------- */

@Serializable
data class BowlingInningsDto(
    val bowlers: List<BowlerDto>
)

@Serializable
data class BowlerDto(
    val name: String,
    val overs: String,
    val runs: Int,
    val wickets: Int,
    val economy: Double
)

/* ---------- Extras ---------- */

@Serializable
data class PartnershipDto(
    val players: String,
    val runs: String
)

@Serializable
data class FallOfWicketDto(
    val score: String,
    val batsman: String
)