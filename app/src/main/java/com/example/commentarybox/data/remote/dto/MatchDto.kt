package com.example.commentarybox.data.remote.dto

import com.google.gson.annotations.SerializedName

data class MatchDto(
    val id: Int,
    val localteam_id: Int,
    val visitorteam_id: Int,
    val starting_at: String?,
    val localteam: TeamDto?,
    val visitorteam: TeamDto?,
    val venue_id: Int?,
    val venue: VenueDto?,
    val live: Boolean,
    val status: String?,
    val runs: List<RunDto>?,
    val ending_at: String?,
    val note: String?,
    val lineup: List<PlayerDto>?,
    val batting: List<BattingDto>?,
    val bowling: List<BowlingDto>?,
    val balls: List<BallDto>?,
    val scorecard: ScorecardDto?
)

data class RunDto(
    val team_id: Int,
    val score: Int,
    val wickets: Int,
    val overs: Double
)

data class MatchDetailsResponse<T>(
    val data: T
)

data class BallDto(
    @SerializedName("ball")
    val ball: Double?,   // ✅ NOT Int

    @SerializedName("score")
    val score: BallScoreDto?, // ✅ OBJECT, not String

    @SerializedName("is_wicket")
    val is_wicket: Boolean?
)

data class BallScoreDto(
    @SerializedName("runs")
    val runs: Int?,

    @SerializedName("isFour")
    val isFour: Boolean?,

    @SerializedName("isSix")
    val isSix: Boolean?
)

data class BattingDto(
    val player_id: Int,
    val team_id: Int,
    val score: Int,
    val ball: Int,
    val strike: Boolean,
    @SerializedName("scoreboard")
    val scoreboard: String,   // ✅ ADD THIS
    @SerializedName("four_x")
    val fours: Int,
    @SerializedName("six_x")
    val sixes: Int,
    @SerializedName("rate")
    val strikeRate: Double,
    @SerializedName("batsmanout_id")
    val outId: Int?,
    val active: Boolean,
    @SerializedName("fow_score")
    val fowScore: Int?,
    @SerializedName("fow_balls")
    val fowBalls: Double?,
    val bowling_player_id: Int?,
    val catch_stump_player_id: Int?
)

data class BowlingDto(
    val player_id: Int,
    val team_id: Int,
    val overs: Float,
    val runs: Int,
    val wickets: Int,
    val rate: Double,
    @SerializedName("scoreboard")
    val scoreboard: String
)

