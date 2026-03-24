package com.commentarybox.official.presentation.ui.screens.rankings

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

enum class RankingFormat(val apiValue: String) {
    TEST("test"),
    ODI("odi"),
    T20I("t20i") 
}

enum class PlayerRole {
    BATTER,
    BOWLER,
    ALL_ROUNDER,
    WICKET_KEEPER
}
