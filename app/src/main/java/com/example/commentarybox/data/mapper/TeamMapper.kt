package com.example.commentarybox.data.mapper

import com.example.commentarybox.data.supabase.SupabaseTeam
import com.example.commentarybox.domain.models.Team

fun SupabaseTeam.toDomain(): Team {
    return Team(
        id = id,
        name = name,
        shortName = team_code,
        logoUrl = logo,
        country = country,
        homeCity = home_city,
        isNationalTeam = national_team,
        teamCode = team_code,
        leagueId = league_id,
        teamFlag = team_flag,
        createdAt = created_at
    )
}