package com.commentarybox.official.data.supabase

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class SupabaseVenue(
    val id: Int,
    val name: String? = null,
    val city: String? = null,
    val capacity: Int? = null,
    @SerialName("famous_matches") val famous_matches: String? = null,
    val country: String? = null,
    val description: String? = null,
    val image: String? = null
)
