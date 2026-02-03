package com.example.commentarybox.domain.models

import java.util.UUID

data class Squad(
    val teamName: String?,
    val players: List<Player>
)

data class Player(
    val id: Int,
    val name: String,
    val nationalTeamId: Int?,
    val iplTeamId: Int?,
    val role: String?,
    val battingStyle: String?,
    val bowlingStyle: String?,
    val jerseyNumber: Int?,
    val photo: String?,
    val injuryStatus: String?,
    val matchesPlayed: Int?,
    val wickets: Int?,
    val average: Double?,
    val strikeRate: Double?
)