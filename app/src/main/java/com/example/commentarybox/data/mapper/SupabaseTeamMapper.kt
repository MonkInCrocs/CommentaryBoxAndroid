package com.example.commentarybox.data.mapper

import com.example.commentarybox.data.supabase.SupabaseTeam
import com.example.commentarybox.domain.models.Team

fun SupabaseTeam.toDomain(): Team {
    return Team(
        id = Id,
        name = name,
        shortCode = code ?: "",
        logoUrl = imagePath ?: "",
        isNational = nationalTeam == true,
        countryCode = countryId ?: 0,
        format = "IPL"
    )
}