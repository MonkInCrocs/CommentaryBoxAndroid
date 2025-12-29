package com.example.commentarybox.data.repository

import com.example.commentarybox.data.remote.TeamApi
import com.example.commentarybox.domain.models.Player
import com.example.commentarybox.domain.models.Team
import com.example.commentarybox.domain.repository.TeamRepository
import javax.inject.Inject

class TeamRepositoryImpl @Inject constructor(
    private val teamApi: TeamApi
) : TeamRepository {
    override suspend fun getTeamById(teamId: String): Team {
        return teamApi.getTeamById(teamId)
    }
    override suspend fun getTeamPlayers(teamId: String): List<Player> {
        return teamApi.getTeamPlayers(teamId)
    }
    override suspend fun getAllTeams(): List<Team> {
        TODO("Not yet implemented")
    }
}