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
import com.example.commentarybox.domain.models.PlayingSquad
import com.example.commentarybox.domain.models.Team
import com.example.commentarybox.presentation.ui.components.cards.PreviousMatchCard
import com.example.commentarybox.presentation.ui.components.cards.UpcomingMatchCard
import com.example.commentarybox.presentation.ui.components.navigation.CustomBottomNavBar
import com.example.commentarybox.presentation.ui.screens.home.UpcomingMatchUi
import com.example.commentarybox.presentation.ui.screens.home.toUpcomingMatchUi
import com.example.commentarybox.presentation.ui.theme.CommentaryBoxTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FavoriteTeamScreen(
    viewModel: FavoriteTeamViewModel,
    onBack: () -> Unit,
    onSeeAllPlayers: (Int) -> Unit,
    onPlayerClick: (Int) -> Unit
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
        containerColor = Color(0xFF000000)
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
                    padding = padding,
                    team = uiState.team!!,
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
    team: TeamUi,
    padding: PaddingValues,
    onSeeAllPlayers: (Int) -> Unit,
    onPlayerClick: (Int) -> Unit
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
            Spacer(modifier = Modifier.height(16.dp))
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
    onPlayerClick: (Int) -> Unit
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
            model = player.imageUrl,  // Image URL from API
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
                UpcomingMatchCard(
                    match = match.toUpcomingMatchUi(),
                    modifier = Modifier.heightIn(max = 340.dp),
                    onClick = {}
                )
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
@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true, backgroundColor = 0xFF000000, widthDp = 400)
@Composable
fun FavoriteTeamScreenFullPreview() {
    val mockTeam = TeamUi(
        id = 1001,
        name = "Chennai Super Kings",
        shortCode = "CSK",
        logoUrl = "https://example.com/csk_logo.png",
        players = listOf(
            Player(1, "MS Dhoni", "Wicket-Keeper", "https://example.com/dhoni.png", battingStyle = "Right-Hand-Bat", bowlingStyle = "Right-Arm-Fast", isCaptain = true, isWicketKeeper = true, countryId = 100),
            Player(2, "Ravindra Jadeja", "All-rounder", "https://example.com/jadeja.png", battingStyle = "Left-Hand-Bat", bowlingStyle = "Left-Arm-Off-Spin", isCaptain = false, isWicketKeeper = false, countryId = 100),
            Player(3, "Ruturaj Gaikwad", "Batsman", "https://example.com/ruturaj.png", battingStyle = "Right-Hand-Bat", bowlingStyle = "Right-Arm-Off-Spin", isCaptain = false, isWicketKeeper = false, countryId = 100),
            Player(4, "Deepak Chahar", "Bowler", "https://example.com/chahar.png", battingStyle = "Right-Hand-Bat", bowlingStyle = "Right-Arm-Fast",isCaptain = false, isWicketKeeper = false, countryId = 100)
        ),
        upcomingMatches = listOf(
            Match(
                matchId = 2001,
                teamAId = 1001,
                teamA = Team(1001, "Chennai Super Kings", "CSK", "https://example.com/csk_logo.png", false,100, format = ""),
                teamAShort = "CSK",
                teamALogo = "https://example.com/csk_logo.png",
                teamBId = 1002,
                teamB = Team(1002, "Mumbai Indians", "MI", "https://example.com/mi_logo.png", false,100, format = ""),
                teamBShort = "MI",
                teamBLogo = "https://example.com/mi_logo.png",
                playingSquads = listOf(
                    PlayingSquad(1001,"Chennai Super Kings",listOf()),
                    PlayingSquad(1002,"Mumbai Indians", listOf())
                ),
                date = "Dec 20, 2025",
                startTime = "7:30 PM",
                venueName = "M. A. Chidambaram Stadium",
                venueCity = "Chennai",
                isUpcoming = true,
                isLive = false,
                oversA = "",
                oversB = "",
                scoreA = "",
                scoreB = "",
                battingTeamId = 1001,
                battingScore = null,
                battingWickets = null,
                battingOvers = null,
                startTimeMillis = null,
                endTimeMillis = null,
                note = "CSK need 12 runs in 10 balls"
            )
        ),
        previousMatches = listOf(
            Match(
                matchId = 2002,
                teamAId = 1001,
                teamA = Team(1001, "Chennai Super Kings", "CSK", "https://example.com/csk_logo.png", false,100, format = ""),
                teamAShort = "CSK",
                teamALogo = "https://example.com/csk_logo.png",
                teamBId = 1004,
                teamB = Team(1004, "Royal Challengers Bangalore", "RCB", "https://example.com/rcb_logo.png", false,100, format = ""),
                teamBShort = "RCB",
                teamBLogo = "https://example.com/rcb_logo.png",
                playingSquads = listOf(
                    PlayingSquad(1001,"Chennai Super Kings",listOf()),
                    PlayingSquad(1004,"Royal Challengers Bangalore", listOf())
                ),
                date = "Dec 15, 2025",
                startTime = "7:30 PM",
                venueName = "M. A. Chidambaram Stadium",
                venueCity = "Chennai",
                scoreA = "180/4",
                scoreB = "175/7",
                oversA = "20.0",
                oversB = "20.0",
                battingTeamId = 1001,
                battingScore = 180,
                battingWickets = 4,
                battingOvers = 19.2,
                isUpcoming = false,
                isLive = false,
                startTimeMillis = null,
                endTimeMillis = null,
                note = "CSK need 12 runs in 10 balls"
            ),
            Match(
                matchId = 2003,
                teamAId = 1001,
                teamA = Team(1001, "Chennai Super Kings", "CSK", "https://example.com/csk_logo.png", false,100, format = ""),
                teamAShort = "CSK",
                teamALogo = "https://example.com/csk_logo.png",
                teamBId = 1005,
                teamB = Team(1005,"Kolkata Knight Riders", "KKR", "https://example.com/kkr_logo.png", false,100, format = ""),
                teamBShort = "KKR",
                teamBLogo = "https://example.com/kkr_logo.png",
                playingSquads = listOf(
                    PlayingSquad(1001,"Chennai Super Kings",listOf()),
                    PlayingSquad(1005,"Kolkata Knight Riders", listOf())
                ),
                date = "Dec 10, 2025",
                startTime = "7:30 PM",
                venueName = "M. A. Chidambaram Stadium",
                venueCity = "Chennai",
                scoreA = "200/6",
                scoreB = "198/9",
                oversA = "20.0",
                oversB = "20.0",
                battingTeamId = 1001,
                battingScore = 200,
                battingWickets = 6,
                battingOvers = 19.2,
                isUpcoming = false,
                isLive = false,
                startTimeMillis = null,
                endTimeMillis = null,
                note = "CSK need 12 runs in 10 balls"
            )
        )
    )

    CommentaryBoxTheme {
        Scaffold(
            bottomBar = {
                CustomBottomNavBar(
                    currentRoute = "favorite",
                    onItemSelected = {}
                )
            },
            containerColor = Color.Black
        ) { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .verticalScroll(rememberScrollState())
            ) {
                // Team Header
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                ) {
                    Column(modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("Favourite Team", style = MaterialTheme.typography.titleMedium, color = Color.White)
                        Text(mockTeam.name, style = MaterialTheme.typography.titleLarge, color = Color.White)
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Row( modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End) {
                        Text(
                            text= "See All",
                            color = Color.White,
                            modifier = Modifier
                                .clickable { /* TODO: handle click */ }
                        )
                    }
                }

                // Player Row
                LazyRow(
                    modifier = Modifier.padding(vertical = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(mockTeam.players) { player ->
                        PlayerMiniCard(player = player, onClick = {})
                    }
                }

                // Upcoming Match
                mockTeam.upcomingMatches.firstOrNull()?.let {
                        match ->
                    // Convert Match -> UpcomingMatchUi
                    val upcomingMatchUi = UpcomingMatchUi(
                        matchId = match.matchId,
                        teamAName = match.teamA?.name ?: "",
                        teamAShortName = match.teamAShort,
                        teamALogoKey = match.teamAShort, // Or a proper logo key
                        teamAColor = Color(0xFF1A4ED8),
                        teamBName = match.teamB?.name ?: "",
                        teamBShortName = match.teamBShort,
                        teamBLogoKey = match.teamBShort, // Or a proper logo key
                        teamBColor = Color(0xFFD32F2F),
                        matchDate = match.date ?: "",
                        matchTime = match.startTime,
                        venueName = match.venueName ?: "",
                        venueCity = match.venueCity ?: ""
                    )

                    UpcomingMatchCard(match = upcomingMatchUi, onClick = {})
                }

                Spacer(Modifier.height(16.dp))

                // Previous Matches
                mockTeam.previousMatches.forEach { match ->
                    PreviousMatchCard(match = match)
                    Spacer(Modifier.height(12.dp))
                }
            }
        }
    }
}