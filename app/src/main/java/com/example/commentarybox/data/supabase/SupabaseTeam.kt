package com.example.commentarybox.data.supabase

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class SupabaseTeam(
    @SerialName("teamid") val teamId: Int,
    val name: String,
    @SerialName("shortname") val shortName: String?,
    val logo: String?,
    val country: String?,
    @SerialName("teamtype") val teamType: String?,
    val format: String
)