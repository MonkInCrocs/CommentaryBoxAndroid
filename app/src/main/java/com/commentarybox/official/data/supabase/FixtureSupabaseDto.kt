package com.commentarybox.official.data.supabase

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
data class FixtureSupabaseDto(

    @SerialName("match_id")
    val matchId: Int? = null,

    @SerialName("team1_id")
    val team1Id: Int? = null,

    @SerialName("team2_id")
    val team2Id: Int? = null,

    @SerialName("start_time")
    val startTime: String? = null,

    val status: String? = null,

    @SerialName("match_type")
    val matchType: String? = null
)
