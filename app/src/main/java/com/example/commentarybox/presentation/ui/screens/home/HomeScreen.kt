package com.example.commentarybox.presentation.ui.screens.home

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import coil.decode.SvgDecoder
import coil.request.ImageRequest
import com.example.commentarybox.R
import com.example.commentarybox.presentation.ui.theme.TeamColors
import com.example.commentarybox.presentation.ui.components.ads.AdBannerView
import com.example.commentarybox.presentation.ui.components.buttons.HomePageButtonComponent
import com.example.commentarybox.presentation.navigation.Screen
import com.example.commentarybox.presentation.ui.screens.insight.InsightCentreScreen
import com.example.commentarybox.presentation.ui.screens.team.details.TeamHomeScreen
import androidx.compose.material3.*
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.border
import com.example.commentarybox.presentation.ui.components.cards.LiveMatchCard
import com.example.commentarybox.presentation.ui.modifiers.UpcomingMatchCarousel
import com.example.commentarybox.presentation.ui.theme.Sansation
import com.example.commentarybox.presentation.ui.theme.CommentaryBoxTheme
import com.example.commentarybox.presentation.ui.components.navigation.CustomBottomNavBar
import androidx.compose.ui.text.font.FontWeight

enum class HomeTab(val label: String) {
    MATCHES("Home"),
    INSIGHTS("Insights"),
    TEAMS("Teams")
}

@Composable
fun HomeScreen(
    navController: androidx.navigation.NavController,
    viewModel: HomeViewModel = hiltViewModel(),
    onNavigateToTeams: () -> Unit = {},
    onNavigateToFavorites: () -> Unit = {},
    onNavigateToPerformers: () -> Unit = {},
    onNavigateToRankings: () -> Unit = {},
    onNavigateToInsights: () -> Unit = {},
    onNavigateToMiniChallenges: () -> Unit = {},
    onNavigateToMatchDetails: (Int) -> Unit = {}
) {
    val ui by viewModel.uiState.collectAsStateWithLifecycle()
    var selectedTab by remember { mutableStateOf(HomeTab.MATCHES) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        HomeScreenContent(
            ui = ui,
            onNavigateToTeams = onNavigateToTeams,
            onNavigateToFavorites = onNavigateToFavorites,
            onNavigateToPerformers = onNavigateToPerformers,
            onNavigateToRankings = onNavigateToRankings,
            onNavigateToInsights = onNavigateToInsights,
            onNavigateToMiniChallenges = onNavigateToMiniChallenges,
            onNavigateToMatchDetails = onNavigateToMatchDetails
        )
    }
}

@Composable
fun HomeScreenContent(
    ui: HomeUiState,
    onNavigateToTeams: () -> Unit,
    onNavigateToFavorites: () -> Unit,
    onNavigateToPerformers: () -> Unit,
    onNavigateToRankings: () -> Unit,
    onNavigateToInsights: () -> Unit,
    onNavigateToMiniChallenges: () -> Unit,
    onNavigateToMatchDetails: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        // ---- Hero Banner ----
        item { HomeHeroBanner() }

        // ---- Live Matches ----
        item {
            Text(
                text = "Live Match",
                style = MaterialTheme.typography.titleLarge,
                color = Color.White,
                fontSize = 28.sp,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            )
        }
        
        if (ui.liveMatches.isEmpty()) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 20.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "No live matches at the moment",
                        color = Color.White.copy(alpha = 0.5f),
                        fontSize = 15.sp,
                        fontFamily = Sansation
                    )
                }
            }
        } else {
            items(ui.liveMatches) { match ->
                LiveMatchCard(
                    match = match,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                    onClick = { onNavigateToMatchDetails(match.matchId) }
                )
            }
        }

        // ---- Upcoming Matches ----
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 20.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Upcoming Match",
                    style = MaterialTheme.typography.titleLarge,
                    color = Color.White,
                    fontSize = 24.sp
                )
                Text(
                    text = "See All",
                    color = Color(0xFF64B5F6),
                    style = MaterialTheme.typography.labelLarge,
                    fontSize = 15.sp,
                    modifier = Modifier.clickable { /* TODO: navigate to tournament view */ }
                )
            }
        }
        
        if (ui.upcomingMatches.isNotEmpty()) {
            item {
                UpcomingMatchCarousel(
                    matches = ui.upcomingMatches,
                    onMatchClick = { matchId -> onNavigateToMatchDetails(matchId) }
                )
            }
        }

        // ---- Feature Grid & Toggles ----
        item {
            Column(
                modifier = Modifier.padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Live Activity Toggle (iOS Parity)
                LiveActivityToggleCard()

                FeatureGrid(
                    onNavigateToTeams = onNavigateToTeams,
                    onNavigateToFavorites = onNavigateToFavorites,
                    onNavigateToPerformers = onNavigateToPerformers,
                    onNavigateToRankings = onNavigateToRankings,
                    onNavigateToInsights = onNavigateToInsights,
                    onNavigateToMiniChallenges = onNavigateToMiniChallenges
                )
                
                // Advertisement
                AdBannerView(modifier = Modifier.padding(vertical = 8.dp))
            }
        }

        item { Spacer(Modifier.height(80.dp)) }
    }
}

/**
 * Replicates the iOS home screen hero — a full-width 16:9 gradient-masked SVG.
 * In iOS: Color.randomSVGGradient() (yellow ↔ light-blue) .mask(Image("Asset 17"))
 */
@Composable
fun HomeHeroBanner(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .aspectRatio(16f / 9f)
    ) {
        // Background fill
        Box(modifier = Modifier.fillMaxSize().background(Color(0xFF111111)))

        // SVG placed on top; the gradient tint is applied via colorFilter in the future
        // For now we load the SVG directly — the yellow/blue gradient will be layered
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = (LocalContext.current.resources.displayMetrics.widthPixels * 0.1f).dp)
        ) {
            // Gradient background that shows through the SVG (mimicking iOS mask)
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.linearGradient(
                            colors = listOf(Color(0xFFFFD54F), Color(0xFF4FC3F7))
                        )
                    )
            )
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(R.raw.asset_home_mask)
                    .decoderFactory(SvgDecoder.Factory())
                    .build(),
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Fit
            )
        }
    }
}

/**
 * Feature-buttons grid — mirrors iOS HomePageButtonComponent rows.
 */
@Composable
fun FeatureGrid(
    onNavigateToTeams: () -> Unit,
    onNavigateToFavorites: () -> Unit,
    onNavigateToPerformers: () -> Unit,
    onNavigateToRankings: () -> Unit,
    onNavigateToInsights: () -> Unit,
    onNavigateToMiniChallenges: () -> Unit
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Row 1: Insights & Mini Challenges (Matching iOS)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            HomePageButtonComponent(
                title = "Insights",
                assetResId = R.raw.asset_unique,
                onClick = onNavigateToInsights,
                modifier = Modifier.weight(1f)
            )
            HomePageButtonComponent(
                title = "Mini Challenges",
                assetResId = R.raw.asset_mini_challenges,
                onClick = onNavigateToMiniChallenges,
                modifier = Modifier.weight(1f)
            )
        }
        // Row 2: Teams (Matching iOS grid with empty spacer)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            HomePageButtonComponent(
                title = "Teams",
                assetResId = R.raw.asset_team,
                onClick = onNavigateToTeams,
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.weight(1f))
        }
    }
}

/**
 * Replicates the iOS "Enable Live Activity" toggle card with glassmorphism styling.
 */
@Composable
fun LiveActivityToggleCard() {
    var isEnabled by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(75.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(Color.White.copy(alpha = 0.05f))
            .border(1.dp, com.example.commentarybox.presentation.ui.theme.AppYellow, RoundedCornerShape(16.dp))
            .padding(horizontal = 16.dp),
        contentAlignment = Alignment.Center
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Enable Live Activity",
                fontFamily = Sansation,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                color = Color.White
            )
            Switch(
                checked = isEnabled,
                onCheckedChange = { isEnabled = it },
                colors = SwitchDefaults.colors(
                    checkedThumbColor = Color.White,
                    checkedTrackColor = Color(0xFF4CAF50),
                    uncheckedThumbColor = Color.White,
                    uncheckedTrackColor = Color.Gray
                )
            )
        }
    }
}

// InsightTabContent and TeamTabContent are removed as they are integrated directly in the when block

@Composable
fun SegmentedControl(
    options: List<String>,
    selectedIndex: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(48.dp)
            .background(Color.White.copy(alpha = 0.05f), RoundedCornerShape(24.dp))
            .padding(4.dp)
    ) {
        options.forEachIndexed { index, option ->
            val isSelected = index == selectedIndex
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .background(
                        if (isSelected) Color(0xFFF9EA32) else Color.Transparent,
                        RoundedCornerShape(20.dp)
                    )
                    .clickable { onSelect(index) },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = option,
                    color = if (isSelected) Color.Black else Color.White,
                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                    fontSize = 14.sp
                )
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
                matchId = 101,
                matchType = "T20I",
                teamAName = "India", teamAShort = "IND",
                teamALogoKey = "IND",
                teamAColor = TeamColors.get("IND"),
                teamBName = "Australia", teamBShort = "AUS",
                teamBLogoKey = "AUS",
                teamBColor = TeamColors.get("AUS"),
                scoreA = "152/3", oversA = "18.2",
                scoreB = "148/6", oversB = "20.0",
                requiredRuns = "India won by 7 wickets.",
                statusNote = "India need 12 runs in 10 balls",
                striker = "Kohli", bowler = "Starc",
                startTime = "Today", venueName = "Wankhede Stadium",
                venueCity = "Mumbai, India",
                isLive = true,
                statusText = "LIVE",
                sectionType = LiveSectionItemType.LIVE,
            )
        ),
        upcomingMatches = listOf(
            UpcomingMatchUi(
                matchId = 102,
                matchType = "T20I",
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
                venueName = "M. Chinnaswamy Stadium"
            )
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
                onNavigateToPerformers = {},
                onNavigateToRankings = {},
                onNavigateToInsights = {},
                onNavigateToMiniChallenges = {},
                onNavigateToMatchDetails = {},
                modifier = Modifier.padding(padding)
            )
        }
    }
}
