package com.example.commentarybox.data.remote.dto

data class TeamDto(
    val id: Int,
    val name: String?,
    val code: String?,
    val image_path: String?,
    val country_id: Int?,
    val national_team: Boolean?
)