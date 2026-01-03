package com.example.commentarybox.data.remote.dto

data class SportsMonksResponse<T>(
    val data: List<T>,
    val included: IncludedTeams? = null
)

data class IncludedTeams(
    val localteam: List<TeamDto>? = null,
    val visitorteam: List<TeamDto>? = null
)