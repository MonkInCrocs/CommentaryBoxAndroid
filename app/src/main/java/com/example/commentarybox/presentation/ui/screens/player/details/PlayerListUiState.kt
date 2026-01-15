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
        id = 1,
        name = "Anukul Roy",
        role = "All-Rounder",
        battingStyle = "Right-Hand-Bat",
        bowlingStyle = "Right-Arm-Fast",
        imageUrl = "https://i.pravatar.cc/150?img=1",
        isCaptain = false,
        isWicketKeeper = false,
        countryId = 100
    ),
    Player(
        id = 2,
        name = "Aditya Patana",
        role = "Bowler",
        battingStyle = "Right-Hand-Bat",
        bowlingStyle = "Right-Arm-Fast",
        imageUrl = "https://i.pravatar.cc/150?img=2",
        isCaptain = false,
        isWicketKeeper = false,
        countryId = 100
    ),
    Player(
        id = 3,
        name = "Manish Pandey",
        role = "Batter",
        battingStyle = "Right-Hand-Bat",
        bowlingStyle = "Right-Arm-Fast",
        imageUrl = "https://i.pravatar.cc/150?img=3",
        isCaptain = true,
        isWicketKeeper = false,
        countryId = 100
    ),
    Player(
        id = 4,
        name = "Romesh Powell",
        role = "All-Rounder",
        battingStyle = "Right-Hand-Bat",
        bowlingStyle = "Right-Arm-Fast",
        imageUrl = "https://i.pravatar.cc/150?img=4",
        isCaptain = false,
        isWicketKeeper = false,
        countryId = 100
    ),
    Player(
        id = 5,
        name = "Umran Malik",
        role = "Bowler",
        battingStyle = "Right-Hand-Bat",
        bowlingStyle = "Right-Arm-Fast",
        imageUrl = "https://i.pravatar.cc/150?img=5",
        isCaptain = false,
        isWicketKeeper = false,
        countryId = 100
    ),
    Player(
        id = 6,
        name = "Vaibhav Arora",
        role = "Bowler",
        battingStyle = "Right-Hand-Bat",
        bowlingStyle = "Right-Arm-Fast",
        imageUrl = "https://i.pravatar.cc/150?img=6",
        isCaptain = false,
        isWicketKeeper = false,
        countryId = 100
    ),
    Player(
        id = 7,
        name = "Harshit Rana",
        role = "Bowler",
        battingStyle = "Right-Hand-Bat",
        bowlingStyle = "Right-Arm-Fast",
        imageUrl = "https://i.pravatar.cc/150?img=7",
        isCaptain = false,
        isWicketKeeper = false,
        countryId = 100
    ),
    Player(
        id = 8,
        name = "Ramandeep Singh",
        role = "Wicket-Keeper",
        battingStyle = "Right-Hand-Bat",
        bowlingStyle = "Right-Arm-Fast",
        imageUrl = "https://i.pravatar.cc/150?img=8",
        isCaptain = false,
        isWicketKeeper = true,
        countryId = 100
    )
)