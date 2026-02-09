package com.example.commentarybox.presentation.ui.preview

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.tooling.preview.Preview
import com.example.commentarybox.domain.models.Venue
import com.example.commentarybox.presentation.ui.common.LocalTeamLogoResolver
import com.example.commentarybox.presentation.ui.components.cards.UpcomingMatchCard
import com.example.commentarybox.presentation.ui.screens.home.UpcomingMatchUi
import com.example.commentarybox.presentation.ui.theme.TeamThemeProvider

//@Preview
//@Composable
//fun UpcomingMatchPreview() {
//    CompositionLocalProvider(
//        LocalTeamLogoResolver provides PreviewTeamLogoResolver()
//    ) {
//        UpcomingMatchCard(
//            match = UpcomingMatchUi(
//                matchId = 1,
//                teamAName = "Royal Challengers Bengaluru",
//                teamAShortName = "RCB",
//                teamALogoKey = "team_rcb",
//                teamAColor = TeamThemeProvider.teamColor("RCB"),
//                teamBName = "Mumbai Indians",
//                teamBShortName = "MI",
//                teamBLogoKey = "team_mi",
//                teamBColor = TeamThemeProvider.teamColor("MI"),
//                matchDate = "12th April",
//                matchTime = "7:30 PM",
//                venueName = "M. Chinnaswamy Stadium",
//                venueCity = "Bengaluru, India"
//            ),
//            onClick = {}
//        )
//    }
//}
