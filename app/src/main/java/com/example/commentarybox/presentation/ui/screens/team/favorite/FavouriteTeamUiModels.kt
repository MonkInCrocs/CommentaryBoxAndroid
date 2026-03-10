package com.example.commentarybox.presentation.ui.screens.team.favorite

import com.example.commentarybox.domain.models.DBUpcomingMatch
import com.example.commentarybox.domain.models.PreviousMatch
import com.example.commentarybox.domain.models.Player

data class TeamUi(
    val id: Int,
    val name: String,
    val shortCode: String,
    val logoUrl: String,
    val players: List<Player>,
    val upcomingMatches: List<DBUpcomingMatch>,
    val previousMatches: List<PreviousMatch>
)