package com.example.commentarybox.presentation.ui.screens.player.details

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowLeft
import androidx.compose.material.icons.automirrored.filled.ArrowRight
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.example.commentarybox.domain.models.Team

@Composable
fun TeamsScreen(
    onTeamClick: (Team) -> Unit,
    onBack: () -> Unit = {},
    viewModel: TeamsViewModel = hiltViewModel()
) {
    var selectedTab by remember { mutableStateOf(BottomNavItem.Teams) }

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

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            when {
                state.isLoading -> CircularProgressIndicator(color = Color.White)
                state.error != null -> Text(
                    "Error: ${state.error}",
                    color = Color.White
                )
                else -> TeamsList(state.teams, onTeamClick)
            }
        }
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
            .background(Color.Black)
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

class TeamsPreviewProvider : PreviewParameterProvider<List<Team>> {
    override val values = sequenceOf(
        listOf(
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
    )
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
fun TeamsPreviewFullScreen(
    @PreviewParameter(TeamsPreviewProvider::class) teams: List<Team>
) {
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
            Box(modifier = Modifier.padding(padding)) {
                TeamsList(teams) {}
            }
        }
    }
}
