package com.example.commentarybox.data.remote.dto

data class VenueDto(
    val id: Int,
    val country_id: Int,
    val name: String,
    val city: String,
    val image_path: String,
    val capacity: Int,
    val floodlight: Boolean
)