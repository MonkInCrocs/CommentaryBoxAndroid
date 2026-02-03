package com.example.commentarybox.data.mapper

import com.example.commentarybox.data.supabase.SupabaseTeam
import com.example.commentarybox.domain.models.Team

fun SupabaseTeam.toDomain(): Team {
    return Team(
        id = id,
        name = name,
        shortName = teamCode,
        logoUrl = logo,
        country = country,
        homeCity = homeCity,
        isNationalTeam = isNationalTeam
    )
}