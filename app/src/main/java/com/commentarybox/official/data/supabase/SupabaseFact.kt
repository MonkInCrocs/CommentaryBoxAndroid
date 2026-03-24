package com.commentarybox.official.data.supabase

import kotlinx.serialization.Serializable

@Serializable
data class SupabaseFact(
    val id: String,
    val fact: String? = null,
    val type: String? = null
)
