package com.example.commentarybox.presentation.ui.screens.home

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.commentarybox.presentation.ui.screens.home.HomeViewModel
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.commentarybox.presentation.ui.components.cards.TeamScore
import com.example.commentarybox.presentation.ui.components.navigation.BottomNavItem
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.commentarybox.presentation.ui.components.cards.LiveMatchCard
import com.example.commentarybox.presentation.ui.components.cards.UpcomingMatchCard

@Composable
fun HomeScreen(
    viewModel: HomeViewModel = hiltViewModel(),
    onNavigate: (String) -> Unit
) {
    val ui by viewModel.uiState.collectAsStateWithLifecycle()
    LazyColumn(
        modifier = Modifier.fillMaxSize()
    ) {
        item { PremiumButton(onNavigate) }
        item { CommentaryBanner() }
        ui.liveMatch?.let { live ->
            item { LiveMatchCard(live) }
        }
        if (ui.upcomingMatches.isNotEmpty()) {
            item {
                UpcomingMatchCard(ui.upcomingMatches.first())
            }
        }
        item { FeatureGrid(ui.featureCards, onNavigate) }
        item { Spacer(Modifier.height(80.dp)) }
    }
}

@Composable
fun PremiumButton(onNavigate: (String) -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        contentAlignment = Alignment.CenterStart
    ) {
        Button(
            onClick = { onNavigate("premium") },
            shape = RoundedCornerShape(8.dp)
        ) {
            Text("PREMIUM")
        }
    }
}

@Composable
fun CommentaryBanner() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(165.dp)
            .padding(horizontal = 16.dp)
            .background(
                color = Color.DarkGray,
                shape = RoundedCornerShape(16.dp)
            ),
        contentAlignment = Alignment.Center
    ) {
        Text("COMMENTARY BOX BANNER")
    }
}

@Composable
fun FeatureGrid(
    features: List<HomeFeature>,
    onNavigate: (String) -> Unit
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = Modifier.padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(features) { feature ->
            Box(
                modifier = Modifier
                    .height(80.dp)
                    .background(
                        Color.DarkGray,
                        RoundedCornerShape(16.dp)
                    )
                    .clickable {
                        onNavigate(feature.route)
                    },
                contentAlignment = Alignment.Center
            ) {
                Text(feature.title)
            }
        }
    }
}

@Composable
fun CustomBottomNavBar(
    currentRoute: String?,
    onItemSelected: (String) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp)
            .background(Color.Black),
        horizontalArrangement = Arrangement.SpaceAround,
        verticalAlignment = Alignment.CenterVertically
    ) {
        BottomNavItem("home", Icons.Default.Home, currentRoute, onItemSelected)
        BottomNavItem("tournaments", Icons.AutoMirrored.Filled.List, currentRoute, onItemSelected)
        BottomNavItem("rankings", Icons.Default.Star, currentRoute, onItemSelected)
        BottomNavItem("favourites", Icons.Default.Favorite, currentRoute, onItemSelected)
        BottomNavItem("profile", Icons.Default.Person, currentRoute, onItemSelected)
    }
}

@Preview(
    name = "Home Screen – Dark",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun HomeScreenPreview() {
    val previewState = HomeUiState(
        liveMatch = MatchSummary(
            id = "1",
            teamA = TeamMini("India", "IND"),
            teamB = TeamMini("Australia", "AUS"),
            scoreA = "152/3",
            oversA = "18.2",
            scoreB = "148/6",
            oversB = "20.0",
            requiredRuns = "5 runs in 10 balls",
            striker = "Kohli",
            bowler = "Starc",
            startTime = "Today",
            venue = "Mumbai",
            isLive = true
        ),
        upcomingMatches = listOf(
            MatchSummary(
                id = "2",
                teamA = TeamMini("England", "ENG"),
                teamB = TeamMini("Pakistan", "PAK"),
                scoreA = null,
                oversA = null,
                scoreB = null,
                oversB = null,
                requiredRuns = null,
                striker = null,
                bowler = null,
                startTime = "Tomorrow 7:30 PM",
                venue = "Lords",
                isLive = false
            )
        ),
        featureCards = listOf(
            HomeFeature("Stats", "stats"),
            HomeFeature("Rankings", "rankings"),
            HomeFeature("Tournaments", "tournaments"),
            HomeFeature("Archive", "archive")
        )
    )
    MaterialTheme {
        HomeScreenPreviewContent(
            ui = previewState,
            onNavigate = {}
        )
    }
}

@Composable
private fun HomeScreenPreviewContent(
    ui: HomeUiState,
    onNavigate: (String) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize()
    ) {
        item { PremiumButton(onNavigate) }
        item { CommentaryBanner() }
        ui.liveMatch?.let {
            item { LiveMatchCard(it) }
        }
        if (ui.upcomingMatches.isNotEmpty()) {
            item { UpcomingMatchCard(ui.upcomingMatches.first()) }
        }
        item { FeatureGrid(ui.featureCards, onNavigate) }
        item { Spacer(Modifier.height(80.dp)) }
    }
}
