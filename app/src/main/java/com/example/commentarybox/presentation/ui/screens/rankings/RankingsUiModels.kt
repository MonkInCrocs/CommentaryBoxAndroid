package com.example.commentarybox.presentation.ui.screens.rankings

data class TeamRankingUi(
    val rank: Int,
    val teamName: String,
    val shortName: String,
    val rating: Int,
    val points: Int,
    val matches: Int,
    val teamColor: androidx.compose.ui.graphics.Color,
    val teamLogoKey: String? = null
)

data class PlayerRankingUi(
    val rank: Int,
    val name: String,
    val team: String,
    val points: Int,
    val role: PlayerRole,
    val format: RankingFormat,
    val teamColor: androidx.compose.ui.graphics.Color,
    val imageUrl: String? = null,
    val trend: Int = 0
)

enum class RankingFormat(val apiValue: String) {
    TEST("test"),
    ODI("odi"),
    T20I("t20i") }

enum class RankingsType { Teams, Players }

enum class PlayerRole { BATSMAN, BOWLER, ALL_ROUNDER }
