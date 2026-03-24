package com.commentarybox.official.presentation.ui.screens.player.attributes

data class PlayerAttributeDisplay(
    val name: String,
    val country: String,
    val imageUrl: String? = null,
    val role: String,           // "Batsman", "Bowler", "All-rounder"
    val battingStyle: String,   // "Right-hand bat", "Left-hand bat"
    val bowlingStyle: String?   // "Right-arm medium", null if pure batsman
)

// Dummy data for preview
object PlayerAttributeDummyData {
    val kohli = PlayerAttributeDisplay(
        name = "Virat Kohli",
        country = "India",
        imageUrl = null,
        role = "Batsman",
        battingStyle = "Right-hand bat",
        bowlingStyle = "Right-arm medium"
    )

    val rohit = PlayerAttributeDisplay(
        name = "Rohit Sharma",
        country = "India",
        imageUrl = null,
        role = "Batsman",
        battingStyle = "Right-hand bat",
        bowlingStyle = "Right-arm off break"
    )
}