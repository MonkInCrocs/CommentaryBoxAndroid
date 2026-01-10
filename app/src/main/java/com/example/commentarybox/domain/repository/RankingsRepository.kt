package com.example.commentarybox.domain.repository

import com.example.commentarybox.domain.models.PlayerRanking
import com.example.commentarybox.domain.models.TeamRanking
import com.example.commentarybox.presentation.ui.screens.rankings.RankingFormat

interface RankingsRepository {
    suspend fun getTeamRankings(format: RankingFormat): List<TeamRanking>
    suspend fun getPlayerRankings(format: RankingFormat): List<PlayerRanking>
}