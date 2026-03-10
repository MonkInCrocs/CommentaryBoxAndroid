package com.example.commentarybox.domain.usecases.match

import com.example.commentarybox.domain.models.DBUpcomingMatch
import com.example.commentarybox.domain.repository.MatchRepository
import javax.inject.Inject

class GetUpcomingMatchesUseCase @Inject constructor(
    private val repository: MatchRepository
) {
    suspend operator fun invoke(): List<DBUpcomingMatch> {
        return repository.getUpcomingMatches()
    }
}