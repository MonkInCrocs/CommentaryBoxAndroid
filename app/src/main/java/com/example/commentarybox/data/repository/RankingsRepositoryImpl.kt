package com.example.commentarybox.data.repository

import com.example.commentarybox.data.mapper.toDomain
import com.example.commentarybox.data.supabase.SupabaseTeamRanking
import com.example.commentarybox.domain.models.PlayerRanking
import com.example.commentarybox.domain.models.TeamRanking
import com.example.commentarybox.domain.repository.RankingsRepository
import com.example.commentarybox.presentation.ui.screens.rankings.RankingFormat
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.from
import javax.inject.Inject

class RankingsRepositoryImpl @Inject constructor(
    private val supabase: SupabaseClient
) : RankingsRepository {

    override suspend fun getTeamRankings(
        format: RankingFormat
    ): List<TeamRanking> {

        val raw: List<SupabaseTeamRanking> =
            supabase.from("team_rankings")
                .select()
                .decodeList()

        return raw
            .filter { it.format == format.name }
            .sortedBy { it.position }
            .take(10)
            .map {
                it.toDomain(
                    teamName = "Team ${it.team_id}", // later JOIN
                    teamShort = "T${it.team_id}",
                    imageUrl = ""
                )
            }
    }

    override suspend fun getPlayerRankings(
        format: RankingFormat
    ): List<PlayerRanking> {
        return emptyList()
    }
}