package com.example.commentarybox.domain.usecases.match

import com.example.commentarybox.domain.repository.MatchDetailsRepository
import javax.inject.Inject

class GetMatchDetailsUseCase @Inject constructor(
    private val repository: MatchDetailsRepository
) {

    suspend operator fun invoke(
        matchId: String,
        isLive: Boolean,
        isUpcoming: Boolean
    ) = when {
        isLive -> repository.getLiveMatch(matchId)
        isUpcoming -> repository.getUpcomingMatch(matchId)
        else -> repository.getPastMatch(matchId)
    }
}
