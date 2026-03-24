package com.commentarybox.official.domain.models

import kotlinx.serialization.Serializable

@Serializable
data class Venue(
    val id: Int,
    val name: String,
    val city: String? = null,
    val capacity: Int? = null,
    val famousMatches: String? = null,
    val country: String? = null,
    val description: String? = null,
    val imageUrl: String? = null
)

@Serializable
data class MinimalVenue(
    val name: String? = null
)
