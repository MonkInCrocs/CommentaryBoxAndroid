package com.example.commentarybox.data.remote.dto

data class MatchDto(
    val id: Int,
    val localteam_id: Int,
    val visitorteam_id: Int,
    val starting_at: String?,
    val localteam: TeamDto?,
    val visitorteam: TeamDto?,
    val venue_id: Int?,
    val venue: VenueDto?,
    val live: Boolean,
    val status: String?,
    val runs: List<RunDto>?
)

data class RunDto(
    val team_id: Int,
    val score: Int,
    val wickets: Int,
    val overs: Double
)


