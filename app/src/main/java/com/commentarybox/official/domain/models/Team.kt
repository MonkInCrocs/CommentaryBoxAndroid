package com.commentarybox.official.domain.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Team(
    val id: Int,
    val name: String,
    val shortName: String? = null,
    val logoUrl: String? = null,
    val country: String? = null,
    val homeCity: String? = null,
    val isNationalTeam: Boolean? = null,
    @SerialName("team_code") val teamCode: String? = null,
    @SerialName("league_id") val leagueId: Int? = null,
    @SerialName("logo") val imagePath: String? = null,
    val altImagePath: String? = null,
    @SerialName("team_flag") val teamFlag: String? = null,
    val createdAt: String? = null
)

@Serializable
data class MinimalTeam(
    val name: String? = null,
    @SerialName("team_code") val teamCode: String? = null,
    @SerialName("logo") val imagePath: String? = null,
    val altImagePath: String? = null,
    @SerialName("team_flag") val teamFlag: String? = null
)