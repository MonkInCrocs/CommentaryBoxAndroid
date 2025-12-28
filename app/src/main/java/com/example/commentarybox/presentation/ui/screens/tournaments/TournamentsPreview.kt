package com.example.commentarybox.presentation.ui.screens.tournaments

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
import com.example.commentarybox.presentation.ui.components.navigation.CustomBottomNavBar
import com.example.commentarybox.presentation.ui.theme.CommentaryBoxTheme

@Preview(
    name = "Tournaments – Interactive",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun TournamentsScreenPreview() {
    val sampleTournaments = listOf(
        TournamentUi(
            id = "ipl_2025",
            name = "IPL",
            year = 2025,
            logoKey = "ipl",
            matches = 74,
            startDate = "March 22",
            endDate = "June 3",
            category = TournamentCategory.T20_LEAGUES,
            timeStatus = TournamentStatus.LIVE
        ),
        TournamentUi(
            id = "wpl_2024",
            name = "WPL",
            year = 2024,
            logoKey = "wpl",
            matches = 30,
            startDate = "March 5",
            endDate = "May 19",
            category = TournamentCategory.WOMEN,
            timeStatus = TournamentStatus.PAST
        ),
        TournamentUi(
            id = "wc2024",
            name = "Cricket World Cup",
            year = 2026,
            logoKey = "wc",
            matches = 48,
            startDate = "February 20",
            endDate = "March 15",
            category = TournamentCategory.INTERNATIONAL,
            timeStatus = TournamentStatus.UPCOMING
        ),
        TournamentUi(
            id = "ipl_2024",
            name = "IPL",
            year = 2024,
            logoKey = "ipl",
            matches = 74,
            startDate = "Mar 22",
            endDate = "Jun 3",
            category = TournamentCategory.T20_LEAGUES,
            timeStatus = TournamentStatus.PAST
        )
    )
    val selectedCategory = remember { mutableStateOf(TournamentCategory.ALL) }
    val sections = listOf(
        TournamentSection(
            status = TournamentStatus.LIVE,
            tournaments = sampleTournaments.filter { it.timeStatus == TournamentStatus.LIVE }
        ),
        TournamentSection(
            status = TournamentStatus.UPCOMING,
            tournaments = sampleTournaments.filter { it.timeStatus == TournamentStatus.UPCOMING }
        ),
        TournamentSection(
            status = TournamentStatus.PAST,
            tournaments = sampleTournaments.filter { it.timeStatus == TournamentStatus.PAST }
        )
    )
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
                    sections = sections,
                    selectedCategory = selectedCategory.value,
                    onCategorySelected = { selectedCategory.value = it }
                )
            }
        }
    }
}
