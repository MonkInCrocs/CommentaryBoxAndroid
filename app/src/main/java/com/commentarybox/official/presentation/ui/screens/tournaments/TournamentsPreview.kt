package com.commentarybox.official.presentation.ui.screens.tournaments

import com.commentarybox.official.presentation.ui.screens.tournaments.TournamentStatus
import com.commentarybox.official.presentation.ui.screens.tournaments.TournamentCategory
import com.commentarybox.official.presentation.ui.screens.tournaments.TournamentUi
import com.commentarybox.official.presentation.ui.screens.tournaments.TournamentSection

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.commentarybox.official.presentation.ui.components.navigation.CustomBottomNavBar
import com.commentarybox.official.presentation.ui.theme.CommentaryBoxTheme

@Preview(
    name = "Tournaments – Interactive",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun TournamentsScreenPreview() {
    val sampleMatch = MatchUiModel(
        matchId = 1,
        matchNumber = 1,
        matchType = "T20I",
        venue = "Wankhede Stadium, Mumbai",
        dateTime = "2025-04-12T19:30",
        team1 = TeamScoreUiModel(1, "Chennai Super Kings", "CSK", null, 168,7,20.0),
        team2 = TeamScoreUiModel(2, "Mumbai Indians", "MI", null, 170,2, 18.2),
        resultText = "MI won by 8 wickets",
        status = MatchStatus.COMPLETED
    )
    
    val upcomingMatches = listOf(sampleMatch.copy(status = MatchStatus.UPCOMING, resultText = "NS"))
    val previousMatches = listOf(sampleMatch)

    CommentaryBoxTheme {
        Scaffold(
            bottomBar = {
                CustomBottomNavBar(
                    currentRoute = "tournaments",
                    onItemSelected = {}
                )
            }
        ) { padding ->
            Box(
                modifier = Modifier
                    .padding(padding)
                    .background(Color.Black)
            ) {
                TournamentsScreen(
                    upcomingMatches = upcomingMatches,
                    previousMatches = previousMatches,
                    isLoading = false
                )
            }
        }
    }
}
