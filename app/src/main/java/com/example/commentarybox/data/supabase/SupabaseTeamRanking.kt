package com.example.commentarybox.data.supabase

import kotlinx.serialization.Serializable

@Serializable
data class SupabaseTeamRanking(
    val id: String,
    val format: String?,
    val position: Int?,
    val matches: Int?,
    val points: Int?,
    val rating: Double?,
    val team_id: Int?
)