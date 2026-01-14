package com.example.commentarybox.data.mapper

import com.example.commentarybox.data.remote.dto.RankedTeamDto
import com.example.commentarybox.domain.models.TeamRanking

fun RankedTeamDto.toDomain(): TeamRanking {
    return TeamRanking(
        id = id,
        teamName = name,
        teamShort = code,
        imageUrl = image_path,
        position = ranking.position,
        matches = ranking.matches,
        points = ranking.points,
        rating = ranking.rating
    )
}