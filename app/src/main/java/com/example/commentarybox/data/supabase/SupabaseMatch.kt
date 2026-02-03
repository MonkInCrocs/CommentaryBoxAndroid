package com.example.commentarybox.data.supabase

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class SupabaseMatch(
    val id: String,                     // uuid
    @SerialName("match_name") val matchName: String? = null,
    val series: String? = null,
    val venue: String? = null,
    val toss: String? = null,
    val umpires: String? = null,
    val referees: String? = null,
    @SerialName("team1_id") val team1Id: String? = null,   // uuid
    @SerialName("team2_id") val team2Id: String? = null,   // uuid
    @SerialName("start_time") val startTime: String? = null,
    @SerialName("match_type") val matchType: String? = null
)