package com.example.commentarybox.domain.models

data class TeamRanking(
    val id: Int,
    val teamName: String,
    val teamShort: String,
    val imageUrl: String,
    val position: Int,
    val matches: Int,
    val points: Int,
    val rating: Int
)