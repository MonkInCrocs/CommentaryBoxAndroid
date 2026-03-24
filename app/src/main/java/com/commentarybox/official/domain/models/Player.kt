package com.commentarybox.official.domain.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Player(
    val id: Int,
    val name: String,
    @SerialName("national_team_id") val nationalTeamId: Int? = null,
    @SerialName("ipl_team_id") val iplTeamId: Int? = null,
    val role: String? = null,
    @SerialName("batting_style") val battingStyle: String? = null,
    @SerialName("bowling_style") val bowlingStyle: String? = null,
    @SerialName("jersey_number") val jerseyNumber: Int? = null,
    val photo: String? = null,
    @SerialName("injury_status") val injuryStatus: String? = null,
    @SerialName("created_at") val createdAt: String? = null,
    
    // T20 Stats
    @SerialName("t20_matches_played") val t20MatchesPlayed: Int? = null,
    @SerialName("t20_runs") val t20Runs: Int? = null,
    @SerialName("t20_wickets") val t20Wickets: Int? = null,
    @SerialName("t20_average") val t20Average: Double? = null,
    @SerialName("t20_strike_rate") val t20StrikeRate: Double? = null,
    @SerialName("t20_fifties") val t20Fifties: Int? = null,
    @SerialName("t20_hundreds") val t20Hundreds: Int? = null,

    // T20i Stats
    @SerialName("t20i_matches_played") val t20iMatchesPlayed: Int? = null,
    @SerialName("t20i_runs") val t20iRuns: Int? = null,
    @SerialName("t20i_wickets") val t20iWickets: Int? = null,
    @SerialName("t20i_average") val t20iAverage: Double? = null,
    @SerialName("t20i_strike_rate") val t20iStrikeRate: Double? = null,
    @SerialName("t20i_fifties") val t20iFifties: Int? = null,
    @SerialName("t20i_hundreds") val t20iHundreds: Int? = null,

    // ODI Stats
    @SerialName("odi_matches_played") val odiMatchesPlayed: Int? = null,
    @SerialName("odi_runs") val odiRuns: Int? = null,
    @SerialName("odi_wickets") val odiWickets: Int? = null,
    @SerialName("odi_average") val odiAverage: Double? = null,
    @SerialName("odi_strike_rate") val odiStrikeRate: Double? = null,
    @SerialName("odi_fifties") val odiFifties: Int? = null,
    @SerialName("odi_hundreds") val odiHundreds: Int? = null
)

data class Squad(
    val teamName: String?,
    val players: List<Player>
)