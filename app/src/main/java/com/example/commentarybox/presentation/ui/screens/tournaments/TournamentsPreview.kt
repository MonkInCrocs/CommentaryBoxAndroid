package com.example.commentarybox.presentation.ui.screens.tournaments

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
import com.example.commentarybox.presentation.ui.screens.rankings.RankingsScreen
import com.example.commentarybox.presentation.ui.screens.rankings.previewPlayers
import com.example.commentarybox.presentation.ui.theme.CommentaryBoxTheme

@Preview(showBackground = true, backgroundColor = 0xFF000000)
@Composable
fun TournamentsScreenPreview() {
    val sections = listOf(
        TournamentYearSection(
            year = 2025,
            tournaments = listOf(
                TournamentUi(
                    id = "ipl_2025",
                    name = "IPL",
                    year = 2025,
                    logoKey = "ipl",
                    matches = 74,
                    startDate = "Mar 22",
                    endDate = "Jun 3",
                    category = TournamentCategory.T20_LEAGUES
                ),
                TournamentUi(
                    id = "cpl_2025",
                    name = "CPL",
                    year = 2025,
                    logoKey = "cpl",
                    matches = 74,
                    startDate = "Mar 22",
                    endDate = "Jun 3",
                    category = TournamentCategory.T20_LEAGUES
                )
            )
        ),
        TournamentYearSection(
            year = 2024,
            tournaments = listOf(
                TournamentUi(
                    id = "ipl_2024",
                    name = "IPL",
                    year = 2024,
                    logoKey = "ipl",
                    matches = 74,
                    startDate = "Mar 22",
                    endDate = "Jun 3",
                    category = TournamentCategory.T20_LEAGUES
                ),
                TournamentUi(
                    id = "cpl_2024",
                    name = "CPL",
                    year = 2024,
                    logoKey = "cpl",
                    matches = 74,
                    startDate = "Mar 22",
                    endDate = "Jun 3",
                    category = TournamentCategory.T20_LEAGUES
                )
            )
        ),
        TournamentYearSection(
            year = 2023,
            tournaments = listOf(
                TournamentUi(
                    id = "ipl_2023",
                    name = "IPL",
                    year = 2023,
                    logoKey = "ipl",
                    matches = 74,
                    startDate = "Mar 22",
                    endDate = "Jun 3",
                    category = TournamentCategory.T20_LEAGUES
                ),
                TournamentUi(
                    id = "cpl_2023",
                    name = "CPL",
                    year = 2023,
                    logoKey = "cpl",
                    matches = 74,
                    startDate = "Mar 22",
                    endDate = "Jun 3",
                    category = TournamentCategory.T20_LEAGUES
                )
            )
        )
    )
    val selectedCategory = remember { mutableStateOf(TournamentCategory.ALL) }
    CommentaryBoxTheme {
        Scaffold(
            bottomBar = {
                CustomBottomNavBar(
                    currentRoute = "rankings",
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
                    onCategorySelected = { selectedCategory.value = it },
                    onBack = {}
                )
            }
        }
    }
}
