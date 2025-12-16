package com.example.commentarybox.domain.models

data class Player(
    val id: String,
    val name: String,
    val role: String,
    val photoUrl: String,
    val teamId: String,
    val battingStyle: String = "",
    val bowlingStyle: String = "",
    val matchesPlayed: Int = 0,
    val runs: Int = 0,
    val wickets: Int = 0,
    val nationality: String = ""
)