package com.example.commentarybox.data.supabase

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
data class SupabaseTeam(
    val id: String,
    val name: String,
    @SerialName("team_code")
    val teamCode: String,
    val logo: String?,
    val country: String?,
    @SerialName("home_city")
    val homeCity: String?,
    @SerialName("national_team")
    val isNationalTeam: Boolean
)