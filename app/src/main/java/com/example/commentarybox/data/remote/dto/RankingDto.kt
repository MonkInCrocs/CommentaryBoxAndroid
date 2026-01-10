package com.example.commentarybox.data.remote.dto

data class RankingResponse(
    val data: List<RankingItemDto>
)

data class RankingItemDto(
    val type: String,
    val team: List<RankedTeamDto>
)

data class RankedTeamDto(
    val id: Int,
    val name: String,
    val code: String,
    val image_path: String,
    val ranking: RankingStatsDto
)

data class RankingStatsDto(
    val position: Int,
    val matches: Int,
    val points: Int,
    val rating: Int
)