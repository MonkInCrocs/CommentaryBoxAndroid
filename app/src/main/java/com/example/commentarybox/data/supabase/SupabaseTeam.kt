package com.example.commentarybox.data.supabase

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class SupabaseTeam(
    @SerialName("id") val Id: Int,
    val name: String,
    val code: String?,  // shortname ki jagah code
    @SerialName("image_path") val imagePath: String?,
    @SerialName("country_id") val countryId: Int?,
    @SerialName("national_team") val nationalTeam: Boolean?,
)