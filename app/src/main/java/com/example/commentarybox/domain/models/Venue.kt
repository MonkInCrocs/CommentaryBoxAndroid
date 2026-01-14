package com.example.commentarybox.domain.models

data class Venue (
    val id: Int,
    val country_id: Int,
    val name: String,
    val city: String,
    val image_path: String,
    val capacity: Int,
    val floodlight: Boolean
)