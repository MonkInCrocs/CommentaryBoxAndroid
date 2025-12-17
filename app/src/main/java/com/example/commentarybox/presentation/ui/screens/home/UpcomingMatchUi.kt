package com.example.commentarybox.presentation.ui.screens.home

data class UpcomingMatchUi(
    val teamAName: String,
    val teamAShortName: String,
    val teamALogoKey: String,

    val teamBName: String,
    val teamBShortName: String,
    val teamBLogoKey: String,

    val matchDate: String?,
    val matchTime: String?,
    val venue: String?
)

