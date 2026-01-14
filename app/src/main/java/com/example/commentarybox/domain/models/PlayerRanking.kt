package com.example.commentarybox.domain.models

import com.example.commentarybox.presentation.ui.screens.rankings.PlayerRole
import com.example.commentarybox.presentation.ui.screens.rankings.RankingFormat

data class PlayerRanking(
    val rank: Int,
    val playerName: String,
    val teamName: String,
    val points: Int,
    val role: PlayerRole,
    val format: RankingFormat,
    val imageUrl: String? = null
)