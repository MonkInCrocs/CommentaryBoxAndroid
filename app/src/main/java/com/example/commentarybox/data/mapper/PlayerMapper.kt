package com.example.commentarybox.data.mapper

import com.example.commentarybox.data.supabase.SupabasePlayer
import com.example.commentarybox.domain.models.Player

fun SupabasePlayer.toDomain(): Player {
    return Player(
        id = id,
        name = name,
        nationalTeamId = national_team_id,
        iplTeamId = ipl_team_id,
        role = role,
        battingStyle = batting_style,
        bowlingStyle = bowling_style,
        jerseyNumber = jersey_number,
        photo = photo,
        injuryStatus = injury_status,
        matchesPlayed = matches_played,
        wickets = wickets,
        average = average,
        strikeRate = strike_rate
    )
}