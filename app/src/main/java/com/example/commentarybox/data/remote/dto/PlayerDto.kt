package com.example.commentarybox.data.remote.dto

import java.util.UUID

data class PlayerDto(
    val id: UUID,
    val name: String,
    val national_team_id: UUID?,
    val ipl_team_id: UUID?,
    val role: String?,
    val batting_style: String?,
    val bowling_style: String?,
    val jersey_number: Int?,
    val photo: String?,
    val injury_status: String?,
    val matches_played: Int?,
    val wickets: Int?,
    val average: Double?,
    val strike_rate: Double?
)


//data class PlayerDto(
//    val id: Int,
//    val firstname: String,
//    val lastname: String,
//    val fullname: String,
//    val image_path: String?,
//    val country_id: Int,
//    val battingstyle: String?,
//    val bowlingstyle: String?,
//    val position: PositionDto?,
//    val lineup: LineupMetaDto
//)
//
//data class PositionDto(
//    val id: Int,
//    val name: String
//)
//
//data class LineupEntryDto(
//    val lineup: LineupMetaDto,
//    val player: PlayerDto?
//)
//
//data class LineupMetaDto(
//    val player_id: Int,
//    val team_id: Int,
//    val captain: Boolean,
//    val wicketkeeper: Boolean
//)