package com.commentarybox.official.data.supabase

import kotlinx.serialization.Serializable

@Serializable
data class SupabaseRule(
    val id: String,
    val title: String? = null,
    val description: String? = null
)
