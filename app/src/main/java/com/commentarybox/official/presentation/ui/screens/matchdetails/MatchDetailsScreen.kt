package com.commentarybox.official.presentation.ui.screens.matchdetails

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.commentarybox.official.presentation.ui.screens.matchdetails.components.MatchInfoSection
import com.commentarybox.official.presentation.ui.screens.matchdetails.components.MatchScoreHeader
import com.commentarybox.official.presentation.ui.screens.matchdetails.components.TeamStatsSection
import com.commentarybox.official.presentation.ui.theme.Sansation

@Composable
fun MatchDetailsScreen(
    viewModel: MatchDetailsViewModel,
    onBack: () -> Unit
) {
    val matchData by viewModel.matchData.collectAsStateWithLifecycle()
    val isLoading by viewModel.isLoading.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        /* ---------- Top Bar ---------- */
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(horizontal = 8.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = Color.White
                )
            }
            Text(
                text = matchData?.matchType ?: "Match Details",
                style = MaterialTheme.typography.displayLarge.copy(
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = Sansation
                ),
                color = Color.White
            )
        }

        Box(modifier = Modifier.weight(1f)) {
            val currentMatchData = matchData
            if (isLoading) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = Color(0xFF2F80FF))
                }
            } else if (currentMatchData != null) {
                MatchDetailsContent(data = currentMatchData)
            } else {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Match details not available", color = Color.Gray)
                }
            }
        }
    }
}

@Composable
fun MatchDetailsContent(
    data: com.commentarybox.official.domain.models.DetailedMatchData
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 30.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        // 1. Match Summary / Score Header
        item {
            MatchScoreHeader(data = data)
        }

        // 2. Team 1 Section
        item {
            data.team1Id?.let { teamId ->
                TeamStatsSection(
                    teamName = data.team1Code ?: data.team1Name ?: "Team 1",
                    teamId = teamId,
                    data = data
                )
            }
        }

        // 3. Team 2 Section
        item {
            data.team2Id?.let { teamId ->
                TeamStatsSection(
                    teamName = data.team2Code ?: data.team2Name ?: "Team 2",
                    teamId = teamId,
                    data = data
                )
            }
        }

        // 4. Match Info Section
        item {
            MatchInfoSection(data = data)
        }

        /* 
         * Note: Commentary and dynamic Live updates (Win Prob, This Over)
         * would be added here as additional items or sections if needed, 
         * mirroring the iOS expansion items.
         */
    }
}
