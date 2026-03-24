package com.commentarybox.official.domain.models

import com.commentarybox.official.presentation.ui.screens.rankings.PlayerRole
import com.commentarybox.official.presentation.ui.screens.rankings.RankingFormat

data class PlayerRanking(
    val rank: Int,
    val playerName: String,
    val teamName: String,
    val points: Int,
    val role: PlayerRole,
    val format: RankingFormat,
    val imageUrl: String? = null
)