package com.example.commentarybox.presentation.ui.screens.home

import androidx.compose.ui.graphics.Color

data class UpcomingMatchUi(
    val matchId: String,

    val teamAName: String,
    val teamAShortName: String,
    val teamALogoKey: String,
    val teamAColor: Color,

    val teamBName: String,
    val teamBShortName: String,
    val teamBLogoKey: String,
    val teamBColor: Color,

    val matchDate: String?,
    val matchTime: String?,
    val venueName: String?,
    val venueCity: String?
)

