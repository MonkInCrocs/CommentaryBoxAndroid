package com.example.commentarybox.data.repository

import com.example.commentarybox.domain.models.Match
import com.example.commentarybox.data.remote.MatchApi
import com.example.commentarybox.domain.repository.MatchRepository
import javax.inject.Inject

class MatchRepositoryImpl @Inject constructor() : MatchRepository {
    override suspend fun getLiveMatches(): List<Match> {
        return emptyList()
    }
    override suspend fun getPreviousMatches(): List<Match> {
        return emptyList()
    }
    override suspend fun getUpcomingMatches(): List<Match> {
        return emptyList()
    }
    override suspend fun getMatchDetails(matchId: Int) = null
}

