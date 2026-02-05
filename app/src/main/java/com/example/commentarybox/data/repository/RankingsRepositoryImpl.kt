package com.example.commentarybox.data.repository

import android.util.Log
import com.example.commentarybox.BuildConfig
import com.example.commentarybox.data.mapper.toDomain
import com.example.commentarybox.data.remote.RankingsApi
import com.example.commentarybox.domain.models.PlayerRanking
import com.example.commentarybox.domain.models.TeamRanking
import com.example.commentarybox.domain.repository.RankingsRepository
import com.example.commentarybox.presentation.ui.screens.rankings.RankingFormat
import javax.inject.Inject

class RankingsRepositoryImpl @Inject constructor(
    private val api: RankingsApi
) : RankingsRepository {

    private val apiToken = BuildConfig.SPORTSMONKS_API_KEY

    override suspend fun getTeamRankings(
        format: RankingFormat
    ): List<TeamRanking> {

        val response = api.getTeamRankings(apiToken)

        Log.d("RANKINGS_API", "Requested format = ${format.name}")

        return response.data
            .firstOrNull { it.type == format.name }
            ?.team
            ?.map { it.toDomain() }
            ?.take(10)
            ?: emptyList()
    }

    override suspend fun getPlayerRankings(
        format: RankingFormat
    ): List<PlayerRanking> {
        // TODO: implement later
        return emptyList()
    }
}