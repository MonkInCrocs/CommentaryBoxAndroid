package com.example.commentarybox.domain.models

data class Player(
    val id: Int,
    val name: String,
    val imageUrl: String?,
    val role: String,
    val battingStyle: String?,
    val bowlingStyle: String?,
    val isCaptain: Boolean,
    val isWicketKeeper: Boolean,
    val countryId: Int?
)

data class PlayingSquad(
    val teamId: Int,
    val teamName: String,
    val players: List<Player>
)