package com.commentarybox.official.domain.usecases.match

import com.commentarybox.official.domain.repository.MatchDetailsRepository
import javax.inject.Inject

class GetMatchDetailsUseCase @Inject constructor(
    private val repository: MatchDetailsRepository
) {

    suspend operator fun invoke(
        matchId: Int,
        isLive: Boolean,
        isUpcoming: Boolean
    ) = when {
        isLive -> repository.getLiveMatch(matchId)
        isUpcoming -> repository.getUpcomingMatch(matchId)
        else -> repository.getPastMatch(matchId)
    }
}
