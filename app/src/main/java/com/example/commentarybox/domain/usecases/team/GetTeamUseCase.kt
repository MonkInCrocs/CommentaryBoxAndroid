package com.example.commentarybox.domain.usecases.team

import com.example.commentarybox.domain.models.Team
import com.example.commentarybox.domain.repository.TeamRepository
import javax.inject.Inject

class GetTeamUseCase @Inject constructor(
    private val repository: TeamRepository
) {
    suspend operator fun invoke(teamId: Int): Team? {
        return repository.getTeamById(teamId)
    }
}