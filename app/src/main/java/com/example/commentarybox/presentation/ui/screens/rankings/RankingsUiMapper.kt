package com.example.commentarybox.presentation.ui.screens.rankings

import com.example.commentarybox.domain.models.TeamRanking
import com.example.commentarybox.presentation.ui.theme.TeamColors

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
