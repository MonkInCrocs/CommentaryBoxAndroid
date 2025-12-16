package com.example.commentarybox.domain.usecases.team

import com.example.commentarybox.domain.models.Match
import com.example.commentarybox.domain.repository.MatchRepository
import javax.inject.Inject

class GetUpcomingMatchesUseCase @Inject constructor(
    private val repository: MatchRepository
) {
    suspend operator fun invoke(): List<Match> {
        return repository.getUpcomingMatches()
    }
}
