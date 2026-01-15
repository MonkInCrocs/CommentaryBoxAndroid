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
    var selectedFormat by remember { mutableStateOf("IPL") } // default tab

    val state = viewModel.uiState.collectAsState().value
    val filteredTeams = state.teams.filter { it.format == selectedFormat }
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = Color.Black,
        topBar = { TeamsTopBar(onBack) },
        bottomBar = {
            BottomNavBar(
                selected = BottomNavItem.Teams,
                onSelect = {}
            )
        }
    ) { padding ->
        Column(modifier = Modifier
            .fillMaxSize()
            .padding(padding)) {

            // --- Format Tabs ---
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .background(
                        color = Color.DarkGray.copy(alpha = 0.3f),
                        shape = RoundedCornerShape(50)
                    ),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                listOf("TEST", "ODI", "IPL", "T20").forEach { format ->
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .padding(2.dp)
                            .background(
                                color = if (selectedFormat == format) Color.White else Color.Transparent,
                                shape = RoundedCornerShape(50)
                            )
                            .clickable { selectedFormat = format }
                            .padding(vertical = 8.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = format,
                            color = if (selectedFormat == format) Color.Black else Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // --- Teams List ---
            when {
                state.isLoading -> Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = Color.White)
                }
                state.error != null -> Text(
                    "Error: ${state.error}",
                    color = Color.White,
                    modifier = Modifier.padding(16.dp)
                )
                else -> TeamsList(
                    teams = filteredTeams,
                    onTeamClick = onTeamClick
                )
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
            Team(1001, "Chennai Super Kings", "CSK", "", false, 0, "IPL"),
            Team(1002, "Delhi Capitals", "DC", "", false, 0, "IPL"),
            Team(1003, "Gujarat Titans", "GT", "", false, 0, "IPL"),
            Team(1004, "Kolkata Knight Riders", "KKR", "", false, 0, "IPL"),
            Team(1005, "Lucknow Super Giants", "LSG", "", false, 0, "IPL"),
            Team(1006, "Mumbai Indians", "MI", "", false, 0, "IPL"),
            Team(1007, "Punjab Kings", "PBKS", "", false, 0, "IPL"),
            Team(1008, "Rajasthan Royals", "RR", "", false, 0, "IPL"),
            Team(1009, "Royal Challengers Bangalore", "RCB", "", false, 0, "IPL"),
            Team(1010, "Sunrisers Hyderabad", "SRH", "", false, 0, "IPL")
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
fun TeamsPreview() {
    val teams = listOf(
        Team(1001,"CSK","CSK","",false,0,"IPL"),
        Team(1002,"DC","DC","",false,0,"IPL"),
        Team(2001,"India","IND","",true,91,"ODI"),
        Team(2002,"Australia","AUS","",true,61,"TEST"),
        Team(3001,"England","ENG","",true,44,"T20")
    )

    TeamsScreenPreviewContent(
        state = TeamsUiState(
            isLoading = false,
            teams = teams
        )
    )
}
@Composable
fun TeamsScreenPreviewContent(state: TeamsUiState) {
    var selectedFormat by remember { mutableStateOf("IPL") }
    val filteredTeams = state.teams.filter { it.format == selectedFormat }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = Color.Black,
        topBar = { TeamsTopBar({}) },
        bottomBar = {
            BottomNavBar(
                selected = BottomNavItem.Teams,
                onSelect = {}
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {

            // Tabs (THIS is what was missing)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .background(
                        color = Color.DarkGray.copy(alpha = 0.3f),
                        shape = RoundedCornerShape(50)
                    ),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                listOf("TEST", "ODI", "IPL", "T20").forEach { format ->
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .padding(2.dp)
                            .background(
                                color = if (selectedFormat == format) Color.White else Color.Transparent,
                                shape = RoundedCornerShape(50)
                            )
                            .clickable { selectedFormat = format }
                            .padding(vertical = 8.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = format,
                            color = if (selectedFormat == format) Color.Black else Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            TeamsList(filteredTeams) {}
        }
    }
}
