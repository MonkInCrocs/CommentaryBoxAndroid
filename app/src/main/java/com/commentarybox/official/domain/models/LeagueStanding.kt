package com.commentarybox.official.domain.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class DBLeagueStanding(
    val id: Long,
    @SerialName("league_id") val leagueId: Long?,
    @SerialName("season_id") val seasonId: Long?,
    @SerialName("stage_id") val stageId: Long?,
    @SerialName("team_id") val teamId: Long?,
    val position: Int?,
    val played: Int?,
    val won: Int?,
    val lost: Int?,
    val draw: Int?,
    val noresult: Int?,
    val points: Int?,
    @SerialName("netto_run_rate") val nettoRunRate: Double?,
    @SerialName("stage_name") val stageName: String?,
    val team: Team? = null
)

data class LeagueStanding(
    val id: Long,
    val position: Int,
    val teamName: String,
    val teamCode: String,
    val teamLogo: String?,
    val teamFlag: String?,
    val played: Int,
    val won: Int,
    val lost: Int,
    val draw: Int,
    val noResult: Int,
    val points: Int,
    val nrr: Double,
    val stageName: String
)
