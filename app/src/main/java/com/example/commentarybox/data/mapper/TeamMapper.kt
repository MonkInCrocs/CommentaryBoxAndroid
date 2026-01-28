package com.example.commentarybox.data.mapper

import com.example.commentarybox.data.remote.dto.TeamDto
import com.example.commentarybox.domain.models.Team

fun TeamDto.toDomain(): Team {
    return Team(
        id = id,
        name = name,
        teamType = teamType,
        logoUrl = logo,
        country = country,
        homeCity = homeCity
    )
}