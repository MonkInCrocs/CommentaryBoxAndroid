package com.commentarybox.official.domain.repository

import com.commentarybox.official.domain.models.TeamRanking
import com.commentarybox.official.presentation.ui.screens.rankings.RankingFormat

interface RankingsRepository {
    suspend fun getTeamRankings(format: RankingFormat): List<TeamRanking>
}
