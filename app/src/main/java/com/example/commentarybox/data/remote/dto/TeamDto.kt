package com.example.commentarybox.data.remote.dto

import com.google.gson.annotations.SerializedName

data class TeamDto(
    val id: Int,
    val name: String?,
    val code: String?,
    @SerializedName("image_path")
    val imagePath: String?,
    val country_id: Int?,
    val national_team: Boolean?
)