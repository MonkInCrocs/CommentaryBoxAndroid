package com.commentarybox.official.presentation.ui.preview

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.commentarybox.official.presentation.ui.components.cards.LiveMatchCard
import com.commentarybox.official.presentation.ui.screens.home.LiveMatchUi
import com.commentarybox.official.presentation.ui.screens.home.LiveSectionItemType
import com.commentarybox.official.presentation.ui.screens.home.TeamMini
import com.commentarybox.official.presentation.ui.theme.TeamThemeProvider

@Preview(showBackground = true)
@Composable
fun LiveMatchPreview() {
    LiveMatchCard(
        match = LiveMatchUi(
            matchId = 1,
            matchType = "T20I",
            teamAName = "India",
            teamAShort = "IND",
            teamALogoKey = "IND",
            teamAColor = TeamThemeProvider.teamColor("IND"),
            teamBName = "Australia",
            teamBShort = "AUS",
            teamBLogoKey = "AUS",
            teamBColor = TeamThemeProvider.teamColor("AUS"),
            scoreA = "152/3",
            oversA = "18.2",
            scoreB = "148/6",
            oversB = "20.0",
            requiredRuns = "India need 12 runs in 10 balls",
            striker = "Kohli",
            bowler = "Starc",
            startTime = "Today, 7:30 PM",
            venueName = "Wankhede Stadium",
            venueCity = "Mumbai",
            isLive = true,
            statusText = "LIVE",
            sectionType = LiveSectionItemType.LIVE,
            statusNote = "India need 12 runs in 10 balls"
        ),
        onClick = {}
    )
}
