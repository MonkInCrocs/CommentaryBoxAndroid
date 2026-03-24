package com.commentarybox.official.domain.models

import kotlinx.serialization.Serializable

@Serializable
data class Fact(
    val id: String,
    val fact: String,
    val type: String
)
