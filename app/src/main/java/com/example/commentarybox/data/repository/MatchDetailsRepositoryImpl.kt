package com.example.commentarybox.data.repository

import com.example.commentarybox.data.remote.MatchApi
import com.example.commentarybox.data.local.MatchDao
import com.example.commentarybox.domain.models.Match
import com.example.commentarybox.domain.repository.MatchDetailsRepository
import javax.inject.Inject

class MatchDetailsRepositoryImpl @Inject constructor(
    private val matchApi: MatchApi,
    private val matchDao: MatchDao
) : MatchDetailsRepository {

    override suspend fun getLiveMatch(matchId: String): Match? {
        return matchApi.getLiveMatch(matchId)
    }

    override suspend fun getPastMatch(matchId: String): Match? {
        return matchDao.getMatchById(matchId)
    }

    override suspend fun getUpcomingMatch(matchId: String): Match? {
        return matchApi.getUpcomingMatch(matchId)
    }
}
