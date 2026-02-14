package com.example.commentarybox.data.supabase

import kotlinx.serialization.Serializable

@Serializable
data class SupabaseVenue(
    val id: Int,
    val name: String? = null,
    val city: String? = null,
    val capacity: Int? = null,
    val famous_matches: String? = null,
    val country: String? = null,
    val description: String? = null,
    val image: String? = null
)
