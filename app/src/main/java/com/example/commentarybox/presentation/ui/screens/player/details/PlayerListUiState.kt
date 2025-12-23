package com.example.commentarybox.presentation.ui.screens.player.details

import com.example.commentarybox.domain.models.Player

data class PlayerListUiState(
    val teamName: String = "Kolkata Knight Riders",
    val players: List<Player> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

/**
 * Sample data for ViewModel - Replace with actual repository/API data
 */
fun getSamplePlayers(): List<Player> = listOf(
    Player(
        id = "1",
        name = "Anukul Roy",
        role = "All Rounder",
        photoUrl = "https://i.pravatar.cc/150?img=1",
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
        photoUrl = "https://i.pravatar.cc/150?img=2",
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
        photoUrl = "https://i.pravatar.cc/150?img=3",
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
        photoUrl = "https://i.pravatar.cc/150?img=4",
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
        photoUrl = "https://i.pravatar.cc/150?img=5",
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
        photoUrl = "https://i.pravatar.cc/150?img=6",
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
        photoUrl = "https://i.pravatar.cc/150?img=7",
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
        photoUrl = "https://i.pravatar.cc/150?img=8",
        teamId = "kkr",
        battingStyle = "Right-handed",
        bowlingStyle = "Right-arm medium",
        matchesPlayed = 45,
        runs = 1234,
        wickets = 12,
        nationality = "India"
    )
)