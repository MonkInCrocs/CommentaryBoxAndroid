package com.commentarybox.official.data.mapper

import com.commentarybox.official.data.supabase.SupabaseTeamRanking
import com.commentarybox.official.domain.models.TeamRanking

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