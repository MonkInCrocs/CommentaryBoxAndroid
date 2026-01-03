package com.example.commentarybox.data.repository

import com.example.commentarybox.BuildConfig
import com.example.commentarybox.data.mapper.toDomain
import com.example.commentarybox.data.remote.TeamApi
import com.example.commentarybox.domain.models.Player
import com.example.commentarybox.domain.models.Team
import com.example.commentarybox.domain.repository.TeamRepository
import javax.inject.Inject
import android.util.Log

class TeamRepositoryImpl @Inject constructor(
    private val teamApi: TeamApi
) : TeamRepository {
    private val apiToken = BuildConfig.SPORTSMONKS_API_KEY
    override suspend fun getTeam(teamId: Int): Team {
        Log.d("API_CHECK", "Calling getTeam($teamId)")
        return teamApi
            .getTeam(teamId = teamId, apiToken = apiToken)
            .data
            .toDomain()
    }
    override suspend fun getTeamPlayers(teamId: Int): List<Player> {
        return emptyList()
    }
}