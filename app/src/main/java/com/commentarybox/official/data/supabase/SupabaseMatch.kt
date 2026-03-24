package com.commentarybox.official.data.supabase

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class SupabaseMatch(

    @SerialName("match_id")
    val id: Int,

    @SerialName("match_type")
    val matchType: String? = null,

    @SerialName("start_time")
    val startTime: String? = null,

    val venue: Int? = null,
    val toss: String? = null,
    val status: String? = null,

    @SerialName("team1_id")
    val team1Id: Int? = null,

    @SerialName("team2_id")
    val team2Id: Int? = null
)
