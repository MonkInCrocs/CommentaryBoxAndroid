package com.example.commentarybox.domain.models

data class Venue(
    val id: Int,
    val name: String,
    val city: String,
    val capacity: Int?,
    val famousMatches: String?,
    val country: String?,
    val description: String?,
    val imageUrl: String?
)
