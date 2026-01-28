package com.example.commentarybox.data.repository

import android.util.Log
import com.example.commentarybox.data.mapper.toDomain
import com.example.commentarybox.domain.models.Match
import com.example.commentarybox.data.remote.MatchApi
import com.example.commentarybox.domain.repository.MatchRepository
import javax.inject.Inject
import com.example.commentarybox.BuildConfig

class MatchRepositoryImpl @Inject constructor(
    private val matchApi: MatchApi
) : MatchRepository {
    private val apiToken = BuildConfig.SPORTSMONKS_API_KEY
    override suspend fun getLiveMatches(): List<Match> {
        val response = matchApi.getLiveMatches(apiToken = apiToken)
        Log.d("API_COUNT_CHECK", "Live Matches Response: ${response.data.size}")
        return response.data.map { matchDto ->
            matchDto.toDomain(
                localTeam = matchDto.localteam,
                visitorTeam = matchDto.visitorteam
            )
        }
    }
    override suspend fun getPreviousMatches(): List<Match> {
        val response = matchApi.getPreviousMatches(apiToken = apiToken)
        return response.data.sortedByDescending { it.starting_at }
            .map { matchDto ->
            matchDto.toDomain(
                localTeam = matchDto.localteam,
                visitorTeam = matchDto.visitorteam
            )
        }
    }
    override suspend fun getUpcomingMatches(): List<Match> {
        val response = matchApi.getUpcomingMatches(apiToken = apiToken)
        return response.data.sortedBy { it.starting_at }
            .map { matchDto ->
            matchDto.toDomain(
                localTeam = matchDto.localteam,
                visitorTeam = matchDto.visitorteam
            )
        }
    }
    override suspend fun getMatchDetails(matchId: Int): Match {
        val response = matchApi.getMatchDetails(matchId = matchId, apiToken = apiToken)
        val dto = response.data
        Log.d("MATCH_REPO", "Fetched match id=${dto.id}")
        return dto.toDomain(dto.localteam, dto.visitorteam)
    }
}

