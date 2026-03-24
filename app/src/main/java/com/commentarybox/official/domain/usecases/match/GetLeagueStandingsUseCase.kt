package com.commentarybox.official.domain.usecases.match

import com.commentarybox.official.domain.models.DBLeagueStanding
import com.commentarybox.official.domain.repository.MatchRepository
import javax.inject.Inject

class GetLeagueStandingsUseCase @Inject constructor(
    private val repository: MatchRepository
) {
    suspend operator fun invoke(): List<DBLeagueStanding> {
        return repository.getLeagueStandings()
    }
}
