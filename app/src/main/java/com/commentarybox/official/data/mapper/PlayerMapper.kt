package com.commentarybox.official.data.mapper

import com.commentarybox.official.data.supabase.SupabasePlayer
import com.commentarybox.official.domain.models.Player

fun SupabasePlayer.toDomain(): Player {
    return Player(
        id = id,
        name = name ?: "",
        battingStyle = batting_style,
        bowlingStyle = bowling_style,
        photo = photo,
        t20MatchesPlayed = t20_matches_played,
        t20Wickets = t20_wickets,
        t20Average = t20_average,
        t20StrikeRate = t20_strike_rate,
        createdAt = created_at,
        iplTeamId = ipl_team_id,
        nationalTeamId = national_team_id,
        t20Runs = t20_runs,
        t20Fifties = t20_fifties,
        t20Hundreds = t20_hundreds,
        t20iMatchesPlayed = t20i_matches_played,
        t20iRuns = t20i_runs,
        t20iWickets = t20i_wickets,
        t20iAverage = t20i_average,
        t20iStrikeRate = t20i_strike_rate,
        t20iFifties = t20i_fifties,
        t20iHundreds = t20i_hundreds,
        odiMatchesPlayed = odi_matches_played,
        odiRuns = odi_runs,
        odiWickets = odi_wickets,
        odiAverage = odi_average,
        odiStrikeRate = odi_strike_rate,
        odiFifties = odi_fifties,
        odiHundreds = odi_hundreds
    )
}