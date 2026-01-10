package com.example.commentarybox.presentation.ui.screens.team.favorite

import com.example.commentarybox.domain.models.Match
import com.example.commentarybox.domain.models.Player

data class TeamUi(
    val id: Int,
    val name: String,
    val shortCode: String,
    val logoUrl: String,
    val players: List<Player>,
    val upcomingMatches: List<Match>,
    val previousMatches: List<Match>
)