package com.example.commentarybox.data.repository

import com.example.commentarybox.data.mapper.toDomain
import com.example.commentarybox.data.supabase.SupabaseTeamRanking
import com.example.commentarybox.domain.models.TeamRanking
import com.example.commentarybox.domain.repository.RankingsRepository
import com.example.commentarybox.presentation.ui.screens.rankings.RankingFormat
import com.example.commentarybox.domain.repository.TeamRepository
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.from
import javax.inject.Inject

class RankingsRepositoryImpl @Inject constructor(
    private val supabaseClient: com.example.commentarybox.data.supabase.SupabaseClient,
    private val teamRepository: TeamRepository
) : RankingsRepository {

    override suspend fun getTeamRankings(
        format: RankingFormat
    ): List<TeamRanking> {
        val raw = supabaseClient.getTeamRankings(format.name)
        
        return raw
            .sortedBy { it.position }
            .take(10)
            .map { ranking ->
                ranking.toDomain()
            }
    }

}