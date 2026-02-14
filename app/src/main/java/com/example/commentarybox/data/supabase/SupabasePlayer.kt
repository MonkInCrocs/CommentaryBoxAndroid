package com.example.commentarybox.data.supabase

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
data class SupabasePlayer(
    val id: Int,
    val name: String,

    @SerialName("national_team_id")
    val national_team_id: Int?,

    @SerialName("ipl_team_id")
    val ipl_team_id: Int?,

    val role: String?,

    @SerialName("batting_style")
    val batting_style: String?,

    @SerialName("bowling_style")
    val bowling_style: String?,

    @SerialName("jersey_number")
    val jersey_number: Int?,

    val photo: String?,

    @SerialName("injury_status")
    val injury_status: String?,

    @SerialName("matches_played")
    val matches_played: Int?,

    val wickets: Int?,

    val average: Double?,

    @SerialName("strike_rate")
    val strike_rate: Double?
)