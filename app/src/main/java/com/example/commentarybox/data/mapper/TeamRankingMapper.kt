package com.example.commentarybox.data.mapper

import com.example.commentarybox.data.supabase.SupabaseTeamRanking
import com.example.commentarybox.domain.models.TeamRanking

fun SupabaseTeamRanking.toDomain(): TeamRanking {
    return TeamRanking(
        id = team_id ?: -1,
        teamName = team?.name ?: "Team $team_id",
        teamShort = team?.teamCode ?: "",
        imageUrl = team?.teamFlag ?: team?.imagePath ?: "",
        position = position ?: 0,
        matches = matches ?: 0,
        points = points ?: 0,
        rating = rating?.toInt() ?: 0
    )
}