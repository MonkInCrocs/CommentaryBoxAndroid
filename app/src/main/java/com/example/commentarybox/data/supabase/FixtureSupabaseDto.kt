package com.example.commentarybox.data.supabase

import kotlinx.serialization.Serializable

@Serializable
data class FixtureSupabaseDto(
    val id: Long,
    val league_id: Long?,
    val season_id: Long?,
    val localteam_id: Long?,
    val visitorteam_id: Long?,
    val starting_at: String?,
    val match_type: String?,
    val live: Boolean?,
    val status: String?,
    val note: String?,
    val localteam_dl_score: Int?,
    val localteam_dl_overs: Double?,
    val localteam_dl_wickets: Int?,
    val visitorteam_dl_score: Int?,
    val visitorteam_dl_overs: Double?,
    val visitorteam_dl_wickets: Int?
)