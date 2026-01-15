package com.example.commentarybox.data.remote.models

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName
import kotlinx.serialization.json.JsonObject

@Serializable
data class Team(
    @SerialName("teamid") val teamId: Int,
    val name: String,
    @SerialName("shortname") val shortName: String?,
    val country: String?,
    @SerialName("teamtype") val teamType: String?, // International, Domestic, Franchise
    @SerialName("foundedyear") val foundedYear: Int?,
    val logo: String?, // URL or storage path
    val colors: JsonObject?, // primary/secondary/accent colors
    val squad: JsonObject?, // jsonb for players list
    val coach: String?,
    val captain: String?,
    val stats: JsonObject?,// wins, losses, rankings, etc.
    val format: String = "IPL" // <--- add this
)
