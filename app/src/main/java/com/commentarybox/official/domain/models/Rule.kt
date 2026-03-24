package com.commentarybox.official.domain.models

import kotlinx.serialization.Serializable

@Serializable
data class Rule(
    val id: String,
    val title: String,
    val description: String
)
