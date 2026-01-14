package com.example.commentarybox.presentation.ui.screens.player.details

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowRight
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.example.commentarybox.domain.models.Team

enum class MatchFormat {
    IPL, ODI, TEST, T20
}

@Composable
fun TeamsScreen(
    onTeamClick: (Team) -> Unit,
    onBack: () -> Unit = {},
    viewModel: TeamsViewModel = hiltViewModel()
) {
    var selectedTab by remember { mutableStateOf(BottomNavItem.Teams) }
    var selectedFormat by remember { mutableStateOf(MatchFormat.IPL) }

    // ✅ YE ADD KARO - jab format change ho, load teams
    LaunchedEffect(selectedFormat) {
        viewModel.loadTeams(selectedFormat)
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = Color.Black,
        bottomBar = {
            BottomNavBar(
                selected = selectedTab,
                onSelect = { selectedTab = it }
            )
        },
        topBar = {
            TeamsTopBar(onBack = onBack)
        }
    ) { padding ->
        val state = viewModel.uiState.collectAsState().value

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(Color.Black)
        ) {
            // Format Selector
            Spacer(Modifier.height(16.dp))
            FormatSelector(
                selected = selectedFormat,
                onSelect = { selectedFormat = it },
                modifier = Modifier.padding(horizontal = 16.dp)
            )
            Spacer(Modifier.height(16.dp))

            // Teams List
            Box(
                modifier = Modifier.fillMaxSize()
            ) {
                when {
                    state.isLoading -> Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(color = Color.White)
                    }
                    state.error != null -> Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            "Error: ${state.error}",
                            color = Color.White
                        )
                    }
                    else -> TeamsList(state.teams, onTeamClick)
                }
            }
        }
    }
}

@Composable
fun FormatSelector(
    selected: MatchFormat,
    onSelect: (MatchFormat) -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(48.dp)
            .background(
                color = Color(0xFF1C1C1C),
                shape = RoundedCornerShape(24.dp)
            )
            .padding(4.dp)
    ) {
        Row(modifier = Modifier.fillMaxSize()) {
            MatchFormat.entries.forEach { format ->
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .padding(horizontal = 2.dp)
                ) {
                    AnimatedFormatTab(
                        text = format.name,
                        selected = format == selected,
                        onClick = { onSelect(format) }
                    )
                }
            }
        }
    }
}

@Composable
private fun AnimatedFormatTab(
    text: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    val backgroundColor by animateColorAsState(
        targetValue = if (selected) Color.White else Color.Transparent,
        animationSpec = tween(300),
        label = "bg"
    )
    val textColor by animateColorAsState(
        targetValue = if (selected) Color.Black else Color.White,
        animationSpec = tween(300),
        label = "text"
    )
    val scale by animateFloatAsState(
        targetValue = if (selected) 1.05f else 1f,
        animationSpec = tween(300),
        label = "scale"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .clip(RoundedCornerShape(20.dp))
            .background(backgroundColor)
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = textColor,
            fontWeight = if (selected) FontWeight.Bold else FontWeight.SemiBold,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TeamsTopBar(
    onBack: () -> Unit
) {
    CenterAlignedTopAppBar(
        title = {
            Text(
                text = "TEAMS",
                style = MaterialTheme.typography.titleLarge,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
        },
        navigationIcon = {
            IconButton(onClick = onBack) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = Color.White
                )
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color.Black
        )
    )
}

@Composable
fun TeamsList(
    teams: List<Team>,
    onTeamClick: (Team) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.Black),
        contentPadding = PaddingValues(bottom = 16.dp)
    ) {
        items(teams) { team ->
            TeamCard(team, onTeamClick)
        }
    }
}

@Composable
fun TeamCard(
    team: Team,
    onClick: (Team) -> Unit
) {
    Card(
        modifier = Modifier
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .fillMaxWidth()
            .clickable { onClick(team) },
        colors = CardDefaults.cardColors(
            containerColor = Color.White.copy(alpha = 0.1f)
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Row(verticalAlignment = Alignment.CenterVertically) {

                AsyncImage(
                    model = team.logoUrl,
                    contentDescription = null,
                    modifier = Modifier.size(40.dp)
                )

                Spacer(Modifier.width(12.dp))

                Text(
                    text = team.name,
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.White
                )
            }

            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowRight,
                contentDescription = null,
                tint = Color.White
            )
        }
    }
}



enum class BottomNavItem(
    val label: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector
) {
    Teams("Teams", Icons.Filled.Home),
    Players("Players", Icons.Filled.Person),
    Stats("Stats", Icons.Filled.BarChart);

    companion object {
        val entries = listOf(Teams, Players, Stats)
    }
}

@Composable
fun BottomNavBar(
    selected: BottomNavItem,
    onSelect: (BottomNavItem) -> Unit
) {
    NavigationBar(
        containerColor = Color.Black
    ) {
        BottomNavItem.entries.forEach { item ->
            NavigationBarItem(
                selected = selected == item,
                onClick = { onSelect(item) },
                label = { Text(item.label) },
                icon = { Icon(item.icon, item.label) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Color.White,
                    selectedTextColor = Color.White,
                    unselectedIconColor = Color.Gray,
                    unselectedTextColor = Color.Gray,
                    indicatorColor = Color.White.copy(alpha = 0.1f)
                )
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun TeamsPreviewFullScreen() {
    var selectedFormat by remember { mutableStateOf(MatchFormat.IPL) }

    // Preview ke liye teams state
    val teams by remember(selectedFormat) {
        derivedStateOf {
            when (selectedFormat) {
                MatchFormat.IPL -> iplPreviewTeams
                MatchFormat.ODI -> odiPreviewTeams
                MatchFormat.TEST -> testPreviewTeams
                MatchFormat.T20 -> t20PreviewTeams
            }
        }
    }

    MaterialTheme {
        Scaffold(
            topBar = { TeamsTopBar(onBack = {}) },
            bottomBar = {
                BottomNavBar(
                    selected = BottomNavItem.Teams,
                    onSelect = {}
                )
            },
            modifier = Modifier.background(Color.Black),
            containerColor = Color.Black
        ) { padding ->
            Column(
                modifier = Modifier
                    .padding(padding)
                    .background(Color.Black)
            ) {
                Spacer(Modifier.height(16.dp))
                FormatSelector(
                    selected = selectedFormat,
                    onSelect = { selectedFormat = it },
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
                Spacer(Modifier.height(16.dp))
                TeamsList(teams) {}
            }
        }
    }
}

// Preview data for different formats
private val iplPreviewTeams = listOf(
    Team("csk", "Chennai Super Kings", "CSK", "", emptyList()),
    Team("dc", "Delhi Capitals", "DC", "", emptyList()),
    Team("gt", "Gujarat Titans", "GT", "", emptyList()),
    Team("kkr", "Kolkata Knight Riders", "KKR", "", emptyList()),
    Team("lsg", "Lucknow Super Giants", "LSG", "", emptyList()),
    Team("mi", "Mumbai Indians", "MI", "", emptyList()),
    Team("pkbs", "Punjab Kings", "PBKS", "", emptyList()),
    Team("rr", "Rajasthan Royals", "RR", "", emptyList()),
    Team("rcb", "Royal Challengers Bangalore", "RCB", "", emptyList()),
    Team("srh", "Sunrisers Hyderabad", "SRH", "", emptyList())
)

private val odiPreviewTeams = listOf(
    Team("ind", "India", "IND", "", emptyList()),
    Team("aus", "Australia", "AUS", "", emptyList()),
    Team("eng", "England", "ENG", "", emptyList()),
    Team("pak", "Pakistan", "PAK", "", emptyList()),
    Team("sa", "South Africa", "SA", "", emptyList()),
    Team("nz", "New Zealand", "NZ", "", emptyList()),
    Team("ban", "Bangladesh", "BAN", "", emptyList()),
    Team("sl", "Sri Lanka", "SL", "", emptyList())
)

private val testPreviewTeams = listOf(
    Team("ind", "India", "IND", "", emptyList()),
    Team("aus", "Australia", "AUS", "", emptyList()),
    Team("eng", "England", "ENG", "", emptyList()),
    Team("pak", "Pakistan", "PAK", "", emptyList()),
    Team("sa", "South Africa", "SA", "", emptyList()),
    Team("nz", "New Zealand", "NZ", "", emptyList()),
    Team("wi", "West Indies", "WI", "", emptyList()),
    Team("sl", "Sri Lanka", "SL", "", emptyList()),
    Team("ban", "Bangladesh", "BAN", "", emptyList()),
    Team("afg", "Afghanistan", "AFG", "", emptyList())
)

private val t20PreviewTeams = listOf(
    Team("ind", "India", "IND", "", emptyList()),
    Team("aus", "Australia", "AUS", "", emptyList()),
    Team("eng", "England", "ENG", "", emptyList()),
    Team("pak", "Pakistan", "PAK", "", emptyList()),
    Team("sa", "South Africa", "SA", "", emptyList()),
    Team("nz", "New Zealand", "NZ", "", emptyList()),
    Team("wi", "West Indies", "WI", "", emptyList()),
    Team("ban", "Bangladesh", "BAN", "", emptyList())
)