package com.commentarybox.official.presentation.ui.screens.player.details

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.commentarybox.official.domain.models.Player

/**
 * Player Details Screen
 * Fetches and displays player information from Supabase
 *
 * Usage:
 * PlayerDetailsScreen(
 *     playerId = "123",
 *     onNavigateBack = { navController.popBackStack() }
 * )
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlayerDetailsScreen(
    playerId: String,
    viewModel: PlayerDetailsViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit = {}
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(playerId) {
        if (playerId.isNotBlank()) {
            viewModel.loadPlayer(playerId)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = uiState.player?.name ?: "Player Details",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                },
                navigationIcon = {
                    IconButton(
                        onClick = onNavigateBack,
                        modifier = Modifier
                            .padding(8.dp)
                            .size(36.dp)
                            .background(Color(0xFF222222), CircleShape)
                    ) {
                        Icon(
                            imageVector = Icons.Default.ArrowBackIosNew,
                            contentDescription = "Back",
                            tint = Color.White,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Black
                )
            )
        },
        containerColor = Color.Black
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            when {
                uiState.isLoading -> {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center),
                        color = Color.Yellow
                    )
                }

                uiState.errorMessage != null -> {
                    Text(
                        text = uiState.errorMessage ?: "",
                        color = Color.White,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }

                uiState.player != null -> {
                    PlayerDetailsContent(
                        player = uiState.player!!,
                        selectedTab = uiState.selectedStatTab,
                        onTabSelected = { viewModel.updateTab(it) }
                    )
                }
            }
        }
    }
}

@Composable
private fun PlayerDetailsContent(
    player: Player,
    selectedTab: String,
    onTabSelected: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Player Header
        Box(
            modifier = Modifier.size(180.dp),
            contentAlignment = Alignment.Center
        ) {
            AsyncImage(
                model = player.photo,
                contentDescription = player.name,
                modifier = Modifier
                    .size(140.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF1A1A1A)),
                contentScale = ContentScale.Crop
            )
        }

        Text(
            text = player.name,
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            textAlign = TextAlign.Center
        )

        Text(
            text = player.role ?: "Player",
            fontSize = 18.sp,
            color = Color.Gray,
            fontWeight = FontWeight.Medium
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Career Stats Card
        CareerStatsCard(player, selectedTab, onTabSelected)

        Spacer(modifier = Modifier.height(24.dp))

        // Player Information Card
        PlayerInfoCard(player)

        Spacer(modifier = Modifier.height(40.dp))
    }
}

@Composable
private fun CareerStatsCard(
    player: Player,
    selectedTab: String,
    onTabSelected: (String) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        border = BorderStroke(1.dp, Color(0xFFF9EA32)),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF111111))
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Career Stats",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )

                // Tab Switcher
                Row(
                    modifier = Modifier
                        .background(Color(0xFF222222), RoundedCornerShape(12.dp))
                        .padding(4.dp)
                ) {
                    listOf("T20i", "ODI", "T20").forEach { tab ->
                        val isSelected = selectedTab == tab
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(if (isSelected) Color(0xFF333333) else Color.Transparent)
                                .clip(RoundedCornerShape(8.dp))
                                .clickable { onTabSelected(tab) }
                                .padding(horizontal = 12.dp, vertical = 6.dp)
                        ) {
                            Text(
                                text = tab,
                                fontSize = 12.sp,
                                color = if (isSelected) Color.White else Color.Gray,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Stats Grid
            val stats = getStatsForTab(player, selectedTab)
            
            Column {
                Row(modifier = Modifier.fillMaxWidth()) {
                    StatItem(modifier = Modifier.weight(1f), label = "MATCHES", value = stats.matches ?: "0")
                    StatItem(modifier = Modifier.weight(1f), label = "RUNS", value = stats.runs ?: "0")
                    StatItem(modifier = Modifier.weight(1f), label = "WICKETS", value = stats.wickets ?: "0")
                }
                Spacer(modifier = Modifier.height(24.dp))
                Row(modifier = Modifier.fillMaxWidth()) {
                    StatItem(modifier = Modifier.weight(1f), label = "AVG", value = stats.avg ?: "0.0")
                    StatItem(modifier = Modifier.weight(1f), label = "S/R", value = stats.sr ?: "0.0")
                    StatItem(modifier = Modifier.weight(1f), label = "50S/100S", value = "${stats.fifties ?: 0}/${stats.hundreds ?: 0}")
                }
            }
        }
    }
}

private data class TabStats(
    val matches: String?,
    val runs: String?,
    val wickets: String?,
    val avg: String?,
    val sr: String?,
    val fifties: Int?,
    val hundreds: Int?
)

private fun getStatsForTab(player: Player, tab: String): TabStats {
    return when (tab) {
        "T20i" -> TabStats(
            matches = player.t20iMatchesPlayed?.toString(),
            runs = player.t20iRuns?.toString(),
            wickets = player.t20iWickets?.toString(),
            avg = player.t20iAverage?.toString(),
            sr = player.t20iStrikeRate?.toString(),
            fifties = player.t20iFifties,
            hundreds = player.t20iHundreds
        )
        "ODI" -> TabStats(
            matches = player.odiMatchesPlayed?.toString(),
            runs = player.odiRuns?.toString(),
            wickets = player.odiWickets?.toString(),
            avg = player.odiAverage?.toString(),
            sr = player.odiStrikeRate?.toString(),
            fifties = player.odiFifties,
            hundreds = player.odiHundreds
        )
        else -> TabStats(
            matches = player.t20MatchesPlayed?.toString(),
            runs = player.t20Runs?.toString(), // T20 runs if available, else 0
            wickets = player.t20Wickets?.toString(),
            avg = player.t20Average?.toString(),
            sr = player.t20StrikeRate?.toString(),
            fifties = player.t20Fifties,
            hundreds = player.t20Hundreds
        )
    }
}

@Composable
private fun StatItem(modifier: Modifier, label: String, value: String) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = value,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )
        Text(
            text = label,
            fontSize = 10.sp,
            color = Color.Gray,
            fontWeight = FontWeight.Medium,
            letterSpacing = 0.5.sp
        )
    }
}

@Composable
private fun PlayerInfoCard(player: Player) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        border = BorderStroke(1.dp, Color(0xFFF9EA32)),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF111111))
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text(
                text = "Player Information",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(20.dp))

            InfoRow("Role", player.role ?: "N/A")
            InfoRow("National Team", "IND", isLink = true) // Placeholder for now
            InfoRow("IPL Team", "DC", isLink = true) // Placeholder for now
            InfoRow("Batting Style", player.battingStyle ?: "N/A")
            InfoRow("Bowling Style", player.bowlingStyle ?: "N/A")
            InfoRow("Jersey Number", player.jerseyNumber?.toString() ?: "N/A")
            InfoRow("Injury Status", player.injuryStatus ?: "N/A")
        }
    }
}

@Composable
private fun InfoRow(label: String, value: String, isLink: Boolean = false) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = label, color = Color.Gray, fontSize = 14.sp)
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = value,
                color = if (isLink) Color(0xFF00A3FF) else Color.White,
                fontSize = 14.sp,
                fontWeight = if (isLink) FontWeight.Bold else FontWeight.Medium
            )
            if (isLink) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                    contentDescription = null,
                    tint = Color(0xFF00A3FF),
                    modifier = Modifier.size(16.dp)
                )
            }
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF000000)
@Composable
fun PlayerDetailsContentPreview() {
    PlayerDetailsContent(
        player = Player(
            id = 7,
            name = "MS Dhoni",
            nationalTeamId = 91,
            iplTeamId = null,
            role = "Wicket Keeper",
            battingStyle = "Right-hand bat",
            bowlingStyle = "Right-arm medium",
            jerseyNumber = 7,
            photo = "",
            injuryStatus = null,
            t20iMatchesPlayed = 350,
            t20iRuns = 10000,
            t20iWickets = 1,
            t20iAverage = 50.2,
            t20iStrikeRate = 135.4
        ),
        selectedTab = "T20i",
        onTabSelected = {}
    )
}