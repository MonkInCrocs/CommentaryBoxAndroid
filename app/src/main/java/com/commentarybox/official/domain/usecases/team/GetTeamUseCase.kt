package com.commentarybox.official.domain.usecases.team

import com.commentarybox.official.domain.models.Team
import com.commentarybox.official.domain.repository.TeamRepository
import javax.inject.Inject

class GetTeamUseCase @Inject constructor(
    private val repository: TeamRepository
) {
    suspend operator fun invoke(teamId: Int): Team? {
        return repository.getTeamById(teamId)
    }
}