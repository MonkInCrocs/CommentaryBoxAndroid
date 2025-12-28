package com.example.commentarybox.domain.models

data class    Team(
    val id: String,
    val name: String,
    val shortName: String,
    val logoUrl: String,
    val players: List<Player> = emptyList(),
    val upcomingMatches: List<Match> = emptyList(),
    val previousMatches: List<Match> = emptyList()
)