package com.commentarybox.official.presentation.ui.screens.tournaments

import com.commentarybox.official.presentation.ui.screens.tournaments.TournamentUiState
import com.commentarybox.official.presentation.ui.screens.tournaments.TeamUiModel
import com.commentarybox.official.presentation.ui.screens.tournaments.MatchUiModel
import com.commentarybox.official.presentation.ui.screens.tournaments.TeamScoreUiModel
import com.commentarybox.official.presentation.ui.screens.tournaments.MatchStatus
import com.commentarybox.official.presentation.ui.screens.tournaments.PointsTableUiModel

import androidx.compose.foundation.clickable
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.commentarybox.official.presentation.ui.theme.Sansation

@Composable
fun TournamentDetailsScreen(
    uiState: TournamentUiState,
    onTabSelected: (TournamentTab) -> Unit,
    onTeamClick: (TeamUiModel) -> Unit,
    onBackClick:() -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .statusBarsPadding()
            .padding(horizontal = 16.dp)
    ) {
        TournamentHeader(title = uiState.tournamentName, onBackClick = onBackClick)
        TournamentTabs(
            selectedTab = uiState.selectedTab,
            onTabSelected = onTabSelected
        )
        Spacer(Modifier.height(12.dp))
        when (uiState.selectedTab) {
            TournamentTab.MATCHES ->
                MatchesTab(matches = uiState.matches)
            TournamentTab.POINTS ->
                PointsTableTab(table = uiState.pointsTable)
            TournamentTab.STATS ->
                StatsTab(stats = uiState.stats)
            TournamentTab.TEAMS ->
                TeamsTab(teams = uiState.teams, onTeamClick = onTeamClick)
        }
    }
}

@Composable
private fun TournamentHeader(title: String, onBackClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = onBackClick) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Back",
                tint = Color.White
            )
        }
        Text(
            text = title,
            style = MaterialTheme.typography.displayLarge.copy(
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = Sansation
            ),
            color = Color.White
        )
    }
}

@Composable
private fun TournamentTabs(
    selectedTab: TournamentTab,
    onTabSelected: (TournamentTab) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp)
            .background(
                color = Color(0xFF1C1C1C),
                shape = RoundedCornerShape(24.dp)
            ),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        TournamentTab.entries.forEach { tab ->
            val isSelected = tab == selectedTab

            TextButton(
                onClick = { onTabSelected(tab) },
                colors = ButtonDefaults.textButtonColors(
                    containerColor = if (isSelected) Color.White else Color.Transparent,
                    contentColor = if (isSelected) Color.Black else Color.White
                ),
                shape = RoundedCornerShape(20.dp)
            ) {
                Text(
                    text = tab.name.replace("_", " "),
                    fontSize = 12.sp
                )
            }
        }
    }
}

@Composable
private fun PlaceholderContent(text: String) {
    Box(
        modifier = Modifier
            .fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = Color.Gray,
            fontSize = 16.sp
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun TournamentDetailsScreenPreview() {
    val previewState = TournamentUiState(
        tournamentName = "INDIAN PREMIER LEAGUE",
        selectedTab = TournamentTab.MATCHES,
        matches = listOf(
            MatchUiModel(
                matchId = 1,
                matchNumber = 1,
                matchType = "T20I",
                venue = "Wankhede Stadium, Mumbai",
                dateTime = "2025-04-12T19:30",
                team1 = TeamScoreUiModel(1, "Chennai Super Kings", "CSK", null, 168,7,20.0),
                team2 = TeamScoreUiModel(2, "Mumbai Indians", "MI", null, 170,2, 18.2),
                resultText = "MI won by 8 wickets",
                status = MatchStatus.COMPLETED
            ),
            MatchUiModel(
                matchId = 2,
                matchNumber = 2,
                matchType = "T20I",
                venue = "Eden Gardens, Kolkata",
                dateTime = "2025-04-13T19:30",
                team1 = TeamScoreUiModel(3, "Kolkata Knight Riders", "KKR", null, 142, 8, 20.0),
                team2 = TeamScoreUiModel(4, "Royal Challengers Bangalore", "RCB", null, 143, 4, 18.2),
                resultText = "RCB won by 6 wickets",
                status = MatchStatus.COMPLETED
            )
        ),
        pointsTable = PointsTableUiModel(emptyList()),
        stats = emptyList(),
        teams = emptyList()
    )
    TournamentDetailsScreen(
        uiState = previewState,
        onTabSelected = {},
        onTeamClick = {},
        onBackClick = {}
    )
}
