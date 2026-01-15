package com.example.commentarybox.data.mapper

import com.example.commentarybox.data.remote.dto.TeamDto
import com.example.commentarybox.domain.models.Team

fun TeamDto.toDomain(): Team {
    return Team(
        id = id,
        name = name ?: "Unknown Team",
        shortCode = code ?: "",
        logoUrl = imagePath ?: "",
        isNational = national_team ?: false,
        countryCode = country_id ?: 0,
        format = if (national_team == true) "TEST" else "IPL"
    )
}

fun TeamDto.toDomainWithAllFormats(): List<Team> {
    return if (national_team == true) {
        // National teams exist in all international formats
        listOf("TEST", "ODI", "T20").map { format ->
            Team(
                id = id,
                name = name ?: "Unknown Team",
                shortCode = code ?: "",
                logoUrl = imagePath ?: "",
                isNational = true,
                countryCode = country_id ?: 0,
                format = format
            )
        }
    } else {
        // Franchise teams only in IPL
        listOf(
            Team(
                id = id,
                name = name ?: "Unknown Team",
                shortCode = code ?: "",
                logoUrl = imagePath ?: "",
                isNational = false,
                countryCode = country_id ?: 0,
                format = "IPL"
            )
        )
    }
}
