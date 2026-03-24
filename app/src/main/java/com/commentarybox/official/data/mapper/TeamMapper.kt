package com.commentarybox.official.data.mapper

import com.commentarybox.official.data.supabase.SupabaseTeam
import com.commentarybox.official.domain.models.Team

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