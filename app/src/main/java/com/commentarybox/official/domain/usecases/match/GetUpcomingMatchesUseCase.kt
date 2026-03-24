package com.commentarybox.official.domain.usecases.match

import com.commentarybox.official.domain.models.DBUpcomingMatch
import com.commentarybox.official.domain.repository.MatchRepository
import javax.inject.Inject

class GetUpcomingMatchesUseCase @Inject constructor(
    private val repository: MatchRepository
) {
    suspend operator fun invoke(): List<DBUpcomingMatch> {
        return repository.getUpcomingMatches()
    }
}