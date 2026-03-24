package com.commentarybox.official.presentation.ui.preview

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.tooling.preview.Preview
import com.commentarybox.official.domain.models.Venue
import com.commentarybox.official.presentation.ui.common.LocalTeamLogoResolver
import com.commentarybox.official.presentation.ui.components.cards.UpcomingMatchCard
import com.commentarybox.official.presentation.ui.screens.home.UpcomingMatchUi
import com.commentarybox.official.presentation.ui.theme.TeamThemeProvider

@Preview
@Composable
fun UpcomingMatchPreview() {
    UpcomingMatchCard(
        match = UpcomingMatchUi(
            matchId = 1,
            matchType = "T20I",
            teamAName = "Royal Challengers Bengaluru",
            teamAShortName = "RCB",
            teamALogoKey = "team_rcb",
            teamAColor = TeamThemeProvider.teamColor("RCB"),
            teamBName = "Mumbai Indians",
            teamBShortName = "MI",
            teamBLogoKey = "team_mi",
            teamBColor = TeamThemeProvider.teamColor("MI"),
            matchDate = "12th April",
            matchTime = "7:30 PM",
            venueName = "M. Chinnaswamy Stadium"
        ),
        onClick = {}
    )
}
