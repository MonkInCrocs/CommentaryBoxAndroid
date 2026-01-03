package com.example.commentarybox.data.mapper

import com.example.commentarybox.data.remote.dto.MatchDto
import com.example.commentarybox.data.remote.dto.TeamDto
import com.example.commentarybox.data.remote.dto.VenueDto
import com.example.commentarybox.domain.models.Match

fun MatchDto.toDomain(
    localTeam: TeamDto?,
    visitorTeam: TeamDto?
): Match {
    val localteam_dl_data = runs?.find { it.team_id == localteam_id }
    val visitorteam_dl_data = runs?.find { it.team_id == visitorteam_id }
    return Match(
        matchId = id,
        teamA = localTeam?.toDomain(),
        teamB = visitorTeam?.toDomain(),
        teamAId = localteam_id,
        teamBId = visitorteam_id,
        scoreA = localteam_dl_data?.let { "${it.score}/${it.wickets}" },
        oversA = localteam_dl_data?.overs?.toString(),
        scoreB = visitorteam_dl_data?.let { "${it.score}/${it.wickets}" },
        oversB = visitorteam_dl_data?.overs?.toString(),
        teamALogo = localTeam?.image_path ?: "",
        teamBLogo = visitorTeam?.image_path ?: "",
        teamAShort = localTeam?.code ?: "T$localteam_id",
        teamBShort = visitorTeam?.code ?: "T$visitorteam_id",
        isUpcoming = status == "NS",
        isLive = live,
        startTime = starting_at ?: "Unknown Time",
        date = starting_at?.substringBefore("T"),
        venueName = venue?.name,
        venueCity = venue?.city
    )
}
