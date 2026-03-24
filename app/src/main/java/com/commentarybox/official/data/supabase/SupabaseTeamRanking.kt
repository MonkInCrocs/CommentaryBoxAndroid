package com.commentarybox.official.data.supabase

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
data class SupabaseTeamRanking(
    val id: Int,
    val format: String?,
    val position: Int?,
    val matches: Int?,
    val points: Int?,
    val rating: Double?,
    val team_id: Int?,
    @SerialName("team") val team: com.commentarybox.official.domain.models.MinimalTeam? = null
)