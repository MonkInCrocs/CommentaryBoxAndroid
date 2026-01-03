package com.example.commentarybox.data.mapper

import com.example.commentarybox.data.remote.dto.TeamDto
import com.example.commentarybox.domain.models.Team

fun TeamDto.toDomain(): Team {
    return Team(
        id = id,
        name = name ?: "Unknown Team",
        shortCode = code ?: "",
        logoUrl = image_path ?: "",
        isNational = national_team ?: false,
        countryCode = country_id ?: 0
    )
}