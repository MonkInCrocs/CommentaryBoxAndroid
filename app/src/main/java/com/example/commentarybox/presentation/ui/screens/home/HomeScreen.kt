package com.example.commentarybox.presentation.ui.screens.home

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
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
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.commentarybox.presentation.ui.components.navigation.BottomNavItem
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.commentarybox.presentation.ui.components.cards.LiveMatchCard
import com.example.commentarybox.presentation.ui.components.cards.UpcomingMatchCard
import com.example.commentarybox.presentation.ui.theme.CommentaryBoxTheme

@Composable
fun HomeScreen(
    viewModel: HomeViewModel = hiltViewModel(),
    onNavigate: (String) -> Unit
) {
    val ui by viewModel.uiState.collectAsStateWithLifecycle()
    HomeScreenContent(ui = ui, onNavigate = onNavigate)
//    LazyColumn(
//        modifier = Modifier.fillMaxSize()
//    ) {
//        item { PremiumButton(onNavigate) }
//        item { CommentaryBanner() }
//        ui.liveMatch?.let { live ->
//            item { LiveMatchCard(live) }
//        }
//        if (ui.upcomingMatches.isNotEmpty()) {
//            item {
//                UpcomingMatchCard(ui.upcomingMatches.first())
//            }
//        }
//        item { FeatureGrid(ui.featureCards, onNavigate) }
//        item { Spacer(Modifier.height(80.dp)) }
//    }
}

@Composable
fun HomeScreenContent(
    ui: HomeUiState,
    onNavigate: (String) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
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

@Composable
fun PremiumButton(onNavigate: (String) -> Unit) {
    Box(
        modifier = Modifier
            .padding(16.dp)
            .background(
                brush = Brush.horizontalGradient(
                    listOf(Color(0xFFFFD700), Color(0xFFFFA000))
                ),
                shape = RoundedCornerShape(12.dp)
            )
            .clickable { onNavigate("premium") }
            .padding(vertical = 10.dp, horizontal = 16.dp)
    ) {
        Text(
            text = "GO PREMIUM",
            style = MaterialTheme.typography.labelLarge
        )
    }
}

@Composable
fun CommentaryBanner() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(165.dp)
            .padding(16.dp)
            .background(
                brush = Brush.linearGradient(
                    listOf(Color(0xFF1E1E1E), Color(0xFF2C2C2C))
                ),
                shape = RoundedCornerShape(20.dp)
            )
            .padding(16.dp)
    ) {
        Column(
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Live Ball-by-Ball Commentary",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface)
            Text("Fast. Accurate. No ads.",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.Gray)
            Text("Explore →",
                color = Color.Green)
        }
    }
}

@Composable
fun FeatureGrid(
    features: List<HomeFeature>,
    onNavigate: (String) -> Unit
) {
    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        features.chunked(2).forEach { rowItems ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                rowItems.forEach { feature ->
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(80.dp)
                            .background(
                                Color.DarkGray,
                                RoundedCornerShape(16.dp)
                            )
                            .clickable { onNavigate(feature.route) },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(feature.title, color = MaterialTheme.colorScheme.onSurface)
                    }
                }

                if (rowItems.size == 1) {
                    Spacer(modifier = Modifier.weight(1f))
                }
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
    CommentaryBoxTheme {
        HomeScreenContent(
            ui = previewState,
            onNavigate = {}
        )
    }
}

//@Composable
//private fun HomeScreenPreviewContent(
//    ui: HomeUiState,
//    onNavigate: (String) -> Unit
//) {
//    LazyColumn(
//        modifier = Modifier.fillMaxSize()
//    ) {
//        item { PremiumButton(onNavigate) }
//        item { CommentaryBanner() }
//        ui.liveMatch?.let {
//            item { LiveMatchCard(it) }
//        }
//        if (ui.upcomingMatches.isNotEmpty()) {
//            item { UpcomingMatchCard(ui.upcomingMatches.first()) }
//        }
//        item { FeatureGrid(ui.featureCards, onNavigate) }
//        item { Spacer(Modifier.height(80.dp)) }
//    }
//}
