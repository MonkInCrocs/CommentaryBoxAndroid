package com.commentarybox.official.presentation.ui.screens.tournaments

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.commentarybox.official.domain.models.PreviousMatch
import com.commentarybox.official.domain.models.MinimalTeam
import com.commentarybox.official.presentation.ui.components.cards.PreviousMatchCard
import com.commentarybox.official.presentation.ui.theme.Sansation

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TournamentMatchListScreen(
    tournamentId: String,
    onBack: () -> Unit,
    onMatchClick: (Int) -> Unit
) {
    // In a real app, this would use a ViewModel to fetch matches for tournamentId
    val mockMatches = listOf(
        PreviousMatch(
            id = 1,
            matchId = 201,
            matchType = "ODI",
            startTimeString = "2024-03-01T09:00:00Z",
            venueId = 1,
            note = "India won by 228 runs",
            team1Runs = 356,
            team2Runs = 128,
            team1Wickets = 2,
            team2Wickets = 10,
            team1Overs = 50.0,
            team2Overs = 32.0,
            tosswonId = 91,
            archivedAtString = null,
            team1Id = 91,
            team2Id = 92,
            team1 = MinimalTeam(name = "India", teamCode = "IND", imagePath = "", altImagePath = null, teamFlag = null),
            team2 = MinimalTeam(name = "Pakistan", teamCode = "PAK", imagePath = "", altImagePath = null, teamFlag = null),
            winnerId = 91,
            status = "COMPLETED"
        ),
        PreviousMatch(
            id = 2,
            matchId = 202,
            matchType = "ODI",
            startTimeString = "2024-03-02T09:00:00Z",
            venueId = 2,
            note = "Australia won by 134 runs",
            team1Runs = 311,
            team2Runs = 177,
            team1Wickets = 7,
            team2Wickets = 10,
            team1Overs = 50.0,
            team2Overs = 40.5,
            tosswonId = 10,
            archivedAtString = null,
            team1Id = 10,
            team2Id = 11,
            team1 = MinimalTeam(name = "Australia", teamCode = "AUS", imagePath = "", altImagePath = null, teamFlag = null),
            team2 = MinimalTeam(name = "South Africa", teamCode = "SA", imagePath = "", altImagePath = null, teamFlag = null),
            winnerId = 10,
            status = "COMPLETED"
        )
    )

    Scaffold(
        topBar = {
            TopAppBar(
                modifier = Modifier.statusBarsPadding(),
                title = {
                    Text(
                        text = "Match List",
                        fontFamily = Sansation,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Black)
            )
        },
        containerColor = Color.Black
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(mockMatches) { match ->
                PreviousMatchCard(
                    match = match,
                    modifier = Modifier.clickable { onMatchClick(match.matchId) }
                )
            }
        }
    }
}
