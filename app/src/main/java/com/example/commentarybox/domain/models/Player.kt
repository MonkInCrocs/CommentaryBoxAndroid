package com.example.commentarybox.domain.models

import java.util.UUID

data class Player(
    val id: UUID,
    val name: String,
    val nationalTeamId: UUID?,
    val iplTeamId: UUID?,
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