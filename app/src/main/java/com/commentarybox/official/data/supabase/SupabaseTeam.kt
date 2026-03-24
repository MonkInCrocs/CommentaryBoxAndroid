package com.commentarybox.official.data.supabase

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class SupabaseTeam(
    val id: Int,
    val name: String,
    @SerialName("team_code") val team_code: String? = null,
    val logo: String? = null,
    val country: String? = null,
    @SerialName("home_city") val home_city: String? = null,
    @SerialName("national_team") val national_team: Boolean? = null,
    @SerialName("league_id") val league_id: Int? = null,
    @SerialName("team_flag") val team_flag: String? = null,
    @SerialName("created_at") val created_at: String? = null
)
