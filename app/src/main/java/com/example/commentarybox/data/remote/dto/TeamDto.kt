package com.example.commentarybox.data.remote.dto

import java.util.UUID
import com.google.gson.annotations.SerializedName

data class TeamDto(
    val id: UUID,
    val name: String,

    @SerializedName("team_type")
    val teamType: String,
    val logo: String?,
    val country: String?,
    @SerializedName("home_city")
    val homeCity: String?
)