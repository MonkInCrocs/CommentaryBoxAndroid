package com.commentarybox.official.presentation.ui.screens.team.favorite

import com.commentarybox.official.domain.models.DBUpcomingMatch
import com.commentarybox.official.domain.models.PreviousMatch
import com.commentarybox.official.domain.models.Player

data class TeamUi(
    val id: Int,
    val name: String,
    val shortCode: String,
    val logoUrl: String,
    val players: List<Player>,
    val upcomingMatches: List<DBUpcomingMatch>,
    val previousMatches: List<PreviousMatch>
)