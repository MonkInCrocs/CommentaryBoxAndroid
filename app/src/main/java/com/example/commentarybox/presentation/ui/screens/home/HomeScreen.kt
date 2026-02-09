package com.example.commentarybox.presentation.ui.screens.home

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.commentarybox.domain.models.Venue
import com.example.commentarybox.presentation.ui.components.cards.LiveMatchCard
import com.example.commentarybox.presentation.ui.components.cards.UpcomingMatchCard
import com.example.commentarybox.presentation.ui.components.navigation.CustomBottomNavBar
import com.example.commentarybox.presentation.ui.modifiers.LiveMatchCarousel
import com.example.commentarybox.presentation.ui.modifiers.UpcomingMatchCarousel
import com.example.commentarybox.presentation.ui.theme.CommentaryBoxTheme
import com.example.commentarybox.presentation.ui.theme.TeamColors

@Composable
fun HomeScreen(
    viewModel: HomeViewModel = hiltViewModel(),
    onNavigateToTeams: () -> Unit = {},
    onNavigateToFavorites: () -> Unit = {},
    onNavigateToComparison: () -> Unit = {},
    onNavigateToPerformers: () -> Unit = {},
    onNavigateToRankings: () -> Unit = {},
    onNavigateToInsights: () -> Unit = {},
    onNavigateToMatchDetails: (Int) -> Unit = {}
) {
    val ui by viewModel.uiState.collectAsStateWithLifecycle()
    HomeScreenContent(
        ui = ui,
        onNavigateToTeams = onNavigateToTeams,
        onNavigateToFavorites = onNavigateToFavorites,
        onNavigateToComparison = onNavigateToComparison,
        onNavigateToPerformers = onNavigateToPerformers,
        onNavigateToRankings = onNavigateToRankings,
        onNavigateToInsights = onNavigateToInsights,
        onNavigateToMatchDetails = onNavigateToMatchDetails    )
}

@Composable
fun HomeScreenContent(
    ui: HomeUiState,
    onNavigateToTeams: () -> Unit,
    onNavigateToFavorites: () -> Unit,
    onNavigateToComparison: () -> Unit,
    onNavigateToPerformers: () -> Unit,
    onNavigateToRankings: () -> Unit,
    onNavigateToInsights: () -> Unit,
    onNavigateToMatchDetails: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        item { HomeHeroBanner(onPremiumClick = {}) }
        if (ui.liveMatches.isNotEmpty()) {
            item { SectionLabel("Recent Matches", Modifier.padding(bottom = 4.dp)) }
            item { LiveMatchCarousel(ui.liveMatches, { matchId -> onNavigateToMatchDetails(matchId) }) }
        }
        if (ui.upcomingMatches.isNotEmpty()) {
            item { SectionLabel("Upcoming Matches") }
            item { UpcomingMatchCarousel(ui.upcomingMatches, { matchId -> onNavigateToMatchDetails(matchId) }) }
        }
        item { FeatureGrid(
            features = ui.featureCards,
            onNavigateToTeams = onNavigateToTeams,
            onNavigateToFavorites = onNavigateToFavorites,
            onNavigateToComparison = onNavigateToComparison,
            onNavigateToPerformers = onNavigateToPerformers,
            onNavigateToRankings = onNavigateToRankings,
            onNavigateToInsights = onNavigateToInsights
        ) }
        item { Spacer(Modifier.height(80.dp)) }
    }
}

@Composable
fun SectionLabel(
    text: String,
    modifier: Modifier = Modifier
) {
    Text(
        text = text.uppercase(),
        style = MaterialTheme.typography.labelLarge,
        color = MaterialTheme.colorScheme.onSurface,
        fontSize = 20.sp,
        modifier = modifier
            .padding(horizontal = 16.dp, vertical = 8.dp)
    )
}

@Composable
fun HomeHeroBanner(
    onPremiumClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(190.dp)
            .padding(vertical = 12.dp)
            .background(
                brush = Brush.linearGradient(
                    listOf(Color(0xFF1E1E1E), Color(0xFF2C2C2C))
                )
            )
    ) {
        // 🔹 Banner Card
        Box(
            modifier = Modifier
                .padding(start = 16.dp, top = 14.dp)
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(
                            Color(0xFFFFD700),
                            Color(0xFFFFA000)
                        )
                    ),
                    shape = RoundedCornerShape(20.dp)
                )
                .clickable { onPremiumClick() }
                .padding(horizontal = 18.dp, vertical = 8.dp)
                .align(Alignment.TopStart)
        ) {
            Text(
                text = "GO PREMIUM",
                style = MaterialTheme.typography.labelLarge,
                color = Color.Black
            )
        }
        // Banner text content
        Column(
            modifier = Modifier
                .fillMaxSize()
                .align(Alignment.CenterEnd)
                .padding(end = 20.dp),
            horizontalAlignment = Alignment.End,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Live Ball-by-Ball Commentary",
                style = MaterialTheme.typography.titleLarge,
                color = Color.White,
                textAlign = TextAlign.End
            )
            Text(
                text = "Fast. Accurate. No ads.",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.LightGray,
                textAlign = TextAlign.End
            )
            Text(
                text = "Explore →",
                color = Color(0xFF00E676),
                style = MaterialTheme.typography.labelLarge,
                textAlign = TextAlign.End
            )
        }
    }
}


@Composable
fun FeatureGrid(
    features: List<HomeFeature>,
    onNavigateToTeams: () -> Unit,
    onNavigateToFavorites: () -> Unit,
    onNavigateToComparison: () -> Unit,
    onNavigateToPerformers: () -> Unit,
    onNavigateToRankings: () -> Unit,
    onNavigateToInsights: () -> Unit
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
                            .clickable {
                                when (feature.route) {
                                    "teams" -> onNavigateToTeams()
                                    "favorites" -> onNavigateToFavorites()
                                    "comparison" -> onNavigateToComparison()
                                    "performers" -> onNavigateToPerformers()
                                    "rankings" -> onNavigateToRankings()
                                    "insights" -> onNavigateToInsights()
                                }
                            },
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

@Preview(
    name = "Home Screen – Dark",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun HomeScreenPreview() {
    val previewState = HomeUiState(
        liveMatches = listOf(
            LiveMatchUi(
            matchId = "101",
            teamAName = "India", teamAShort = "IND",
            teamALogoKey = "IND",
            teamAColor = TeamColors.get("IND"),
            teamBName = "Australia", teamBShort = "AUS",
            teamBLogoKey = "AUS",
            teamBColor = TeamColors.get("AUS"),
            scoreA = "152/3",
            oversA = "18.2",
            scoreB = "148/6",
            oversB = "20.0",
            requiredRuns = "India won by 7 wickets.",
                statusNote = "India need 12 runs in 10 balls",
            striker = "Kohli",
            bowler = "Starc",
            startTime = "Today", venueName = "Wankhede Stadium",
            venueCity = "Mumbai, India",
            isLive = true,
                statusText = "LIVE",
                sectionType = LiveSectionItemType.LIVE,
            )
        ),
        upcomingMatches = listOf(
            UpcomingMatchUi(
                matchId = "102",
                teamAName = "Royal Challengers Bengaluru",
                teamAShortName = "RCB",
                teamALogoKey = "RCB",
                teamAColor = TeamColors.get("RCB"),
                teamBName = "Mumbai Indians",
                teamBShortName = "MI",
                teamBLogoKey = "MI",
                teamBColor = TeamColors.get("MI"),
                matchDate = "Tomorrow",
                matchTime = "7:30 PM",
                venueName = "M. Chinnaswamy Stadium",
                venueCity = "Bengaluru, India"
            )
        ),
        featureCards = listOf(
            HomeFeature("Stats", "stats"),
            HomeFeature("Rankings", "rankings"),
            HomeFeature("Player Details", "teams"),
            HomeFeature("Archive", "archive")
        )
    )

    CommentaryBoxTheme {
        Scaffold(
            bottomBar = {
                CustomBottomNavBar(
                    currentRoute = "home",
                    onItemSelected = {}
                )
            }
        ) { padding ->
            HomeScreenContent(
                ui = previewState,
                onNavigateToTeams = {},
                onNavigateToFavorites = {},
                onNavigateToComparison = {},
                onNavigateToPerformers = {},
                onNavigateToRankings = {},
                onNavigateToInsights = {},
                onNavigateToMatchDetails = {},
                modifier = Modifier.padding(padding)
            )
        }
    }
}
