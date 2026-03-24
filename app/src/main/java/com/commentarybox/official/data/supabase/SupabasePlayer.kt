package com.commentarybox.official.data.supabase

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
data class SupabasePlayer(
    val id: Int,
    val name: String?,
    @SerialName("batting_style") val batting_style: String?,
    @SerialName("bowling_style") val bowling_style: String?,
    val photo: String?,
    @SerialName("t20_matches_played") val t20_matches_played: Int?,
    @SerialName("t20_wickets") val t20_wickets: Int?,
    @SerialName("t20_average") val t20_average: Double?,
    @SerialName("t20_strike_rate") val t20_strike_rate: Double?,
    @SerialName("created_at") val created_at: String? = null,
    @SerialName("ipl_team_id") val ipl_team_id: Int?,
    @SerialName("national_team_id") val national_team_id: Int?,
    @SerialName("t20_runs") val t20_runs: Int?,
    @SerialName("t20_fifties") val t20_fifties: Int?,
    @SerialName("t20_hundreds") val t20_hundreds: Int?,
    @SerialName("t20i_matches_played") val t20i_matches_played: Int?,
    @SerialName("t20i_runs") val t20i_runs: Int?,
    @SerialName("t20i_wickets") val t20i_wickets: Int?,
    @SerialName("t20i_average") val t20i_average: Double?,
    @SerialName("t20i_strike_rate") val t20i_strike_rate: Double?,
    @SerialName("t20i_fifties") val t20i_fifties: Int?,
    @SerialName("t20i_hundreds") val t20i_hundreds: Int?,
    @SerialName("odi_matches_played") val odi_matches_played: Int?,
    @SerialName("odi_runs") val odi_runs: Int?,
    @SerialName("odi_wickets") val odi_wickets: Int?,
    @SerialName("odi_average") val odi_average: Double?,
    @SerialName("odi_strike_rate") val odi_strike_rate: Double?,
    @SerialName("odi_fifties") val odi_fifties: Int?,
    @SerialName("odi_hundreds") val odi_hundreds: Int?
)