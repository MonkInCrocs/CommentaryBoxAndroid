package com.commentarybox.official.presentation.ui.screens.rankings

import com.commentarybox.official.domain.models.TeamRanking
import com.commentarybox.official.presentation.ui.theme.TeamColors

fun TeamRanking.toUi(): TeamRankingUi {
    return TeamRankingUi(
        rank = position,
        teamName = teamName,
        shortName = teamShort,
        rating = rating,
        points = points,
        matches = matches,
        teamColor = TeamColors.get(teamShort),
        teamLogoKey = imageUrl
    )
}
