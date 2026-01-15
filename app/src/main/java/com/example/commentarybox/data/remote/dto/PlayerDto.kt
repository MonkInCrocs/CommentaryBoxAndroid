package com.example.commentarybox.data.remote.dto

data class PlayerDto(
    val id: Int,
    val firstname: String,
    val lastname: String,
    val fullname: String,
    val image_path: String?,
    val country_id: Int,
    val battingstyle: String?,
    val bowlingstyle: String?,
    val position: PositionDto?,
    val lineup: LineupMetaDto
)

data class PositionDto(
    val id: Int,
    val name: String
)

data class LineupEntryDto(
    val lineup: LineupMetaDto,
    val player: PlayerDto?
)

data class LineupMetaDto(
    val player_id: Int,
    val team_id: Int,
    val captain: Boolean,
    val wicketkeeper: Boolean
)