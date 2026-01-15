package com.example.commentarybox.data.mapper

import com.example.commentarybox.data.supabase.SupabaseTeam
import com.example.commentarybox.domain.models.Team

fun SupabaseTeam.toDomain(): Team {
    return Team(
        id = teamId,
        name = name,
        shortCode = shortName ?: "",
        logoUrl = logo ?: "",
        isNational = teamType == "International",
        countryCode = 0,
        format = format ?: "IPL"
    )
}