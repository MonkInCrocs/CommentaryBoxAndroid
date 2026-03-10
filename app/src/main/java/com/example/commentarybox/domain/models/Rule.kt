package com.example.commentarybox.domain.models

import kotlinx.serialization.Serializable

@Serializable
data class Rule(
    val id: String,
    val title: String,
    val description: String
)
