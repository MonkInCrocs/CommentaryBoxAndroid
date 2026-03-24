package com.commentarybox.official.presentation.ui.screens.team.favorite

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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.commentarybox.official.domain.models.DBUpcomingMatch
import com.commentarybox.official.domain.models.PreviousMatch
import com.commentarybox.official.domain.models.Player
import com.commentarybox.official.presentation.ui.components.cards.PreviousMatchCard
import com.commentarybox.official.presentation.ui.components.cards.UpcomingMatchCard
import com.commentarybox.official.presentation.ui.mappers.toUpcomingMatchUi

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FavoriteTeamScreen(
    viewModel: FavoriteTeamViewModel,
    onBack: () -> Unit,
    onSeeAllPlayers: (Int) -> Unit,
    onPlayerClick: (Int) -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "Favourite Team",
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        uiState.team?.let {
                            Text(
                                text = it.name,
                                color = Color(0xFF64B5F6),
                                fontSize = 14.sp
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
        containerColor = Color.Black
    ) { padding ->

        when {
            uiState.isLoading -> {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = Color(0xFF64B5F6))
                }
            }

            uiState.error != null -> {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(uiState.error!!, color = Color.Red)
                }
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

@Composable
private fun TeamContent(
    team: TeamUi,
    padding: PaddingValues,
    onSeeAllPlayers: (Int) -> Unit,
    onPlayerClick: (Int) -> Unit
) {
    Column(
        modifier = Modifier
            .padding(padding)
            .verticalScroll(rememberScrollState())
    ) {

        if (team.players.isNotEmpty()) {
            TeamPlayersSection(
                players = team.players.take(4),
                onSeeAllClick = { onSeeAllPlayers(team.id) },
                onPlayerClick = onPlayerClick
            )
        }

        if (team.upcomingMatches.isNotEmpty()) {
            UpcomingMatchesSection(team.upcomingMatches)
        }

        if (team.previousMatches.isNotEmpty()) {
            PreviousMatchesSection(team.previousMatches)
        }
    }
}

@Composable
private fun TeamPlayersSection(
    players: List<Player>,
    onSeeAllClick: () -> Unit,
    onPlayerClick: (Int) -> Unit
) {
    Column {
        SectionHeader("Team Players", "See All", onSeeAllClick)

        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(players) { player ->
                PlayerMiniCard(player) {
                    onPlayerClick(player.id)
                }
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
            .width(85.dp)
            .clickable(onClick = onClick),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        AsyncImage(
            model = player.photo,
            contentDescription = player.name,
            modifier = Modifier
                .size(70.dp)
                .clip(CircleShape)
                .background(Color.DarkGray),
            contentScale = ContentScale.Crop
        )

        Spacer(Modifier.height(8.dp))

        Text(
            text = player.name,
            color = Color.White,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            fontSize = 12.sp
        )

        Text(
            text = player.role ?: "Player",
            color = Color.Gray,
            fontSize = 10.sp
        )
    }
}

@Composable
private fun UpcomingMatchesSection(matches: List<DBUpcomingMatch>) {
    Column(Modifier.padding(16.dp)) {
        SectionHeader("Upcoming Matches")
        matches.forEach {
            UpcomingMatchCard(match = it.toUpcomingMatchUi(), onClick = {})
            Spacer(Modifier.height(12.dp))
        }
    }
}

@Composable
private fun PreviousMatchesSection(matches: List<PreviousMatch>) {
    Column(Modifier.padding(16.dp)) {
        SectionHeader("Previous Matches")
        matches.forEach {
            PreviousMatchCard(match = it)
            Spacer(Modifier.height(12.dp))
        }
    }
}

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
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(title, color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)

        if (actionText != null && onActionClick != null) {
            Text(
                text = actionText,
                color = Color(0xFF64B5F6),
                modifier = Modifier.clickable(onClick = onActionClick)
            )
        }
    }
}