package com.example.commentarybox.domain.models

data class Match(
    val matchId: Int,
    val teamA: Team?,
    val teamB: Team?,
    val teamAId: Int,
    val teamBId: Int,
    val scoreA: String?,
    val oversA: String?,
    val scoreB: String?,
    val oversB: String?,
    val teamALogo: String,
    val teamBLogo: String,
    val teamAShort: String,
    val teamBShort: String,
    val isUpcoming: Boolean,
    val isLive: Boolean,
    val startTime: String,
    val date: String?,
    val venueName: String?,
    val venueCity: String?
)
