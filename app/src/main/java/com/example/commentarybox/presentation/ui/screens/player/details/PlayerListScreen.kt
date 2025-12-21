package com.example.commentarybox.presentation.ui.screens.player.details

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.commentarybox.domain.models.Player

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlayerListScreen(
    viewModel: PlayerListViewModel = viewModel(),
    onNavigateBack: () -> Unit = {},
    onPlayerClick: (Player) -> Unit = {}
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "Player Details",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Text(
                            text = uiState.teamName,
                            fontSize = 16.sp,
                            color = Color.White
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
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
        },
        bottomBar = {
            BottomNavigationBar()
        },
        containerColor = Color.Black
    ) { paddingValues ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            items(uiState.players) { player ->
                PlayerCard(
                    player = player,
                    onClick = { onPlayerClick(player) }
                )
            }
        }
    }
}

@Composable
fun PlayerCard(
    player: Player,
    onClick: () -> Unit = {}
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(180.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF1A1A1A)
        ),
        onClick = onClick
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Player Image
            AsyncImage(
                model = player.photoUrl,
                contentDescription = player.name,
                modifier = Modifier
                    .size(80.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF2A2A2A)),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Player Name
            Text(
                text = player.name,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = Color.White,
                textAlign = TextAlign.Center,
                maxLines = 2
            )

            Spacer(modifier = Modifier.height(4.dp))

            // Player Role
            Text(
                text = player.role,
                fontSize = 12.sp,
                color = Color.Gray,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun BottomNavigationBar() {
    NavigationBar(
        containerColor = Color(0xFF1A1A1A),
        contentColor = Color.White
    ) {
        NavigationBarItem(
            selected = false,
            onClick = { },
            icon = {
                Icon(
                    imageVector = Icons.Default.Home,
                    contentDescription = "Home",
                    tint = Color.Gray
                )
            },
            colors = NavigationBarItemDefaults.colors(
                indicatorColor = Color.Transparent
            )
        )
        NavigationBarItem(
            selected = false,
            onClick = { },
            icon = {
                Icon(
                    imageVector = Icons.Default.Favorite,
                    contentDescription = "Favorites",
                    tint = Color.Gray
                )
            },
            colors = NavigationBarItemDefaults.colors(
                indicatorColor = Color.Transparent
            )
        )
        NavigationBarItem(
            selected = true,
            onClick = { },
            icon = {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "Profile",
                    tint = Color.White
                )
            },
            colors = NavigationBarItemDefaults.colors(
                indicatorColor = Color.Transparent
            )
        )
    }
}

// Preview Functions
@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PlayerListScreenPreview() {
    val mockUiState = PlayerListUiState(
        teamName = "Kolkata Knight Riders",
        players = getMockPlayers()
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "Player Details",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Text(
                            text = mockUiState.teamName,
                            fontSize = 16.sp,
                            color = Color.White
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = { }) {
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
        },
        bottomBar = {
            BottomNavigationBar()
        },
        containerColor = Color.Black
    ) { paddingValues ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            items(mockUiState.players) { player ->
                PlayerCard(player = player)
            }
        }
    }
}

// Mock data for preview
fun getMockPlayers(): List<Player> = listOf(
    Player(
        id = "1",
        name = "Anukul Roy",
        role = "All Rounder",
        photoUrl = "",
        teamId = "kkr",
        battingStyle = "Left-handed",
        bowlingStyle = "Left-arm orthodox",
        matchesPlayed = 38,
        runs = 456,
        wickets = 24,
        nationality = "India"
    ),
    Player(
        id = "2",
        name = "Aditya Patana",
        role = "Bowler",
        photoUrl = "",
        teamId = "kkr",
        battingStyle = "Right-handed",
        bowlingStyle = "Right-arm fast",
        matchesPlayed = 15,
        runs = 89,
        wickets = 18,
        nationality = "India"
    ),
    Player(
        id = "3",
        name = "Manish Pandey",
        role = "Batter",
        photoUrl = "",
        teamId = "kkr",
        battingStyle = "Right-handed",
        bowlingStyle = "Right-arm medium",
        matchesPlayed = 147,
        runs = 3397,
        wickets = 2,
        nationality = "India"
    ),
    Player(
        id = "4",
        name = "Romesh Powell",
        role = "All Rounder",
        photoUrl = "",
        teamId = "kkr",
        battingStyle = "Right-handed",
        bowlingStyle = "Right-arm medium",
        matchesPlayed = 89,
        runs = 1456,
        wickets = 34,
        nationality = "West Indies"
    ),
    Player(
        id = "5",
        name = "Umran Malik",
        role = "Bowler",
        photoUrl = "",
        teamId = "kkr",
        battingStyle = "Right-handed",
        bowlingStyle = "Right-arm fast",
        matchesPlayed = 25,
        runs = 45,
        wickets = 32,
        nationality = "India"
    ),
    Player(
        id = "6",
        name = "Vaibhav Arora",
        role = "Bowler",
        photoUrl = "",
        teamId = "kkr",
        battingStyle = "Right-handed",
        bowlingStyle = "Right-arm fast-medium",
        matchesPlayed = 32,
        runs = 78,
        wickets = 28,
        nationality = "India"
    ),
    Player(
        id = "7",
        name = "Harshit Rana",
        role = "Bowler",
        photoUrl = "",
        teamId = "kkr",
        battingStyle = "Right-handed",
        bowlingStyle = "Right-arm fast-medium",
        matchesPlayed = 18,
        runs = 34,
        wickets = 22,
        nationality = "India"
    ),
    Player(
        id = "8",
        name = "Ramandeep Singh",
        role = "Batter",
        photoUrl = "",
        teamId = "kkr",
        battingStyle = "Right-handed",
        bowlingStyle = "Right-arm medium",
        matchesPlayed = 45,
        runs = 1234,
        wickets = 12,
        nationality = "India"
    )
)