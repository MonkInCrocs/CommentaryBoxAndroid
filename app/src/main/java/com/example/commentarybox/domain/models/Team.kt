package com.example.commentarybox.domain.models

data class Team(
    val id: String,
    val name: String,
    val shortName: String,
    val logoUrl: String?,
    val country: String?,
    val homeCity: String?,
    val isNationalTeam: Boolean
)