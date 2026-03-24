package com.commentarybox.official.data.repository

import com.commentarybox.official.data.mapper.toDomain
import com.commentarybox.official.data.supabase.SupabaseTeamRanking
import com.commentarybox.official.domain.models.TeamRanking
import com.commentarybox.official.domain.repository.RankingsRepository
import com.commentarybox.official.presentation.ui.screens.rankings.RankingFormat
import com.commentarybox.official.domain.repository.TeamRepository
import javax.inject.Inject

class RankingsRepositoryImpl @Inject constructor(
    private val supabaseClient: com.commentarybox.official.data.supabase.SupabaseClient,
    private val teamRepository: TeamRepository
) : RankingsRepository {

    override suspend fun getTeamRankings(
        format: RankingFormat
    ): List<TeamRanking> {
        val raw = supabaseClient.getTeamRankings(format.name)
        
        return raw
            .sortedBy { it.position ?: 0 }
            .take(10)
            .map { ranking ->
                ranking.toDomain()
            }
    }

}