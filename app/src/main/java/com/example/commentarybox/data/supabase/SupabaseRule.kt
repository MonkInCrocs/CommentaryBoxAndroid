package com.example.commentarybox.data.supabase

import kotlinx.serialization.Serializable

@Serializable
data class SupabaseRule(
    val id: String,
    val title: String? = null,
    val description: String? = null
)
