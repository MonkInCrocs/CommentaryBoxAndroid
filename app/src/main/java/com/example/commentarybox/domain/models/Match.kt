package com.example.commentarybox.domain.models

data class   Match(
    val id: String,
    val teamA: String,
    val teamB: String,
    val scoreA: String?,
    val oversA: String?,
    val scoreB: String?,
    val oversB: String?,
    val teamALogo: String,
    val teamBLogo: String,
    val teamAShort: String = "",
    val teamBShort: String = "",
    val isUpcoming: Boolean,
    val isLive: Boolean,
    val startTime: String,
    val date:String?,
    val venue: String
)
