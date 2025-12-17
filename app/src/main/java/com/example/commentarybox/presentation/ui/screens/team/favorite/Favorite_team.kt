package com.example.commentarybox.presentation.ui.screens.team.favorite

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.example.commentarybox.domain.models.Match
import com.example.commentarybox.domain.models.Player
import com.example.commentarybox.presentation.navigation.FavouriteTeamScreen
import com.example.commentarybox.presentation.ui.components.cards.UpcomingMatchCard
import com.example.commentarybox.presentation.ui.components.cards.PreviousMatchCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FavoriteTeamScreen(
    viewModel: FavoriteTeamViewModel,
    onBack: () -> Unit,
    onSeeAllPlayers: (String) -> Unit,
    onPlayerClick: (String) -> Unit
) {
    // Collect UI state from ViewModel
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "Favourite Team",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        uiState.team?.let { team ->
                            Text(
                                text = team.name,
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(0xFF64B5F6)
                            )
                        }
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF1A1A1A)
                )
            )
        },
        containerColor = Color(0xFF0D1B2A)
    ) { padding ->
        when {
            uiState.isLoading -> {
                LoadingState()
            }
            uiState.error != null -> {
                ErrorState(
                    error = uiState.error!!,
                    onRetry = { viewModel.retry() }
                )
            }
            uiState.team != null -> {
                TeamContent(
                    team = uiState.team!!,
                    padding = padding,
                    onSeeAllPlayers = onSeeAllPlayers,
                    onPlayerClick = onPlayerClick
                )
            }
        }
    }
}

// ============== STATE COMPONENTS ==============

@Composable
private fun LoadingState() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator(color = Color(0xFF64B5F6))
    }
}

@Composable
private fun ErrorState(
    error: String,
    onRetry: () -> Unit
) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = error,
                color = Color(0xFFEF5350),
                style = MaterialTheme.typography.bodyLarge
            )
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = onRetry,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF1E3A5F)
                )
            ) {
                Text("Retry", color = Color.White)
            }
        }
    }
}

// ============== MAIN CONTENT ==============

@Composable
private fun TeamContent(
    team: com.example.commentarybox.domain.models.Team,
    padding: PaddingValues,
    onSeeAllPlayers: (String) -> Unit,
    onPlayerClick: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding)
            .verticalScroll(rememberScrollState())
    ) {
        Spacer(modifier = Modifier.height(16.dp))

        // Team Players Section
        if (team.players.isNotEmpty()) {
            TeamPlayersSection(
                players = team.players.take(4),
                onSeeAllClick = { onSeeAllPlayers(team.id) },
                onPlayerClick = onPlayerClick
            )
            Spacer(modifier = Modifier.height(24.dp))
        }

        // Upcoming Matches Section
        if (team.upcomingMatches.isNotEmpty()) {
            MatchesSection(
                title = "Upcoming Matches",
                matches = team.upcomingMatches,
                isUpcoming = true
            )
            Spacer(modifier = Modifier.height(24.dp))
        }

        // Previous Matches Section
        if (team.previousMatches.isNotEmpty()) {
            MatchesSection(
                title = "Previous Matches",
                matches = team.previousMatches,
                isUpcoming = false
            )
            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}

// ============== SECTION COMPONENTS ==============

/**
 Team Players Section
 Shows horizontal scrolling player cards
 */
@Composable
private fun TeamPlayersSection(
    players: List<Player>,
    onSeeAllClick: () -> Unit,
    onPlayerClick: (String) -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        SectionHeader(
            title = "Team Players",
            onActionClick = onSeeAllClick,
            actionText = "See All"
        )

        Spacer(modifier = Modifier.height(12.dp))

        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(players) { player ->
                // PlayerMiniCard - defined below as private function
                PlayerMiniCard(
                    player = player,
                    onClick = { onPlayerClick(player.id) }
                )
            }
        }
    }
}

@Composable
private fun PlayerMiniCard(
    player: Player,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .width(85.dp)  // Fixed width for horizontal scroll
            .clickable(onClick = onClick),  // Entire card clickable
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Player Photo - Circular
        AsyncImage(
            model = player.photoUrl,  // Image URL from API
            contentDescription = player.name,
            modifier = Modifier
                .size(70.dp)  // 70dp circular image
                .clip(CircleShape)
                .background(Color(0xFF1E3A5F)),  // Background while loading
            contentScale = ContentScale.Crop  // Fills circle, crops excess
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Player First Name Only
        Text(
            text = player.name.split(" ").firstOrNull() ?: player.name,
            // Splits "Virat Kohli" → shows "Virat"
            style = MaterialTheme.typography.bodySmall,
            color = Color.White,
            fontWeight = FontWeight.Medium,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,  // "..." if too long
            fontSize = 12.sp
        )

        // Player Role
        Text(
            text = player.role,  // "Batsman", "Bowler", "All-rounder"
            style = MaterialTheme.typography.labelSmall,
            color = Color.Gray,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            fontSize = 10.sp
        )
    }
}


/**
 * Matches Section
 * Shows list of matches (upcoming or previous)
 * Uses UpcomingMatchCard and PreviousMatchCard from separate files
 */
@Composable
private fun MatchesSection(
    title: String,
    matches: List<Match>,
    isUpcoming: Boolean
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
    ) {
        SectionHeader(title = title)

        matches.forEach { match ->
            // Conditional card rendering
            // These cards come from separate files:
            // - com.example.commentarybox.presentation.ui.components.cards.UpcomingMatchCard
            // - com.example.commentarybox.presentation.ui.components.cards.PreviousMatchCard
            if (isUpcoming) {
                //UpcomingMatchCard(match = match )
            } else {
                PreviousMatchCard(match = match)
            }
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

/**
 * Section Header
 * Reusable header with optional action button
 */
@Composable
private fun SectionHeader(
    title: String,
    actionText: String? = null,
    onActionClick: (() -> Unit)? = null
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            fontSize = 20.sp
        )

        if (actionText != null && onActionClick != null) {
            TextButton(onClick = onActionClick) {
                Text(
                    text = actionText,
                    color = Color(0xFF64B5F6),
                    fontSize = 14.sp
                )
            }
        }
    }
}