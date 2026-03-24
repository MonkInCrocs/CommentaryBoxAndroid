package com.commentarybox.official.presentation.ui.screens.player.selection

data class SelectablePlayer(
    val id: String,
    val name: String,
    val country: String,
    val imageUrl: String? = null,
    val isSelected: Boolean = false
)

// Dummy data for preview
object PlayerSelectionDummyData {
    val players = listOf(
        SelectablePlayer(
            id = "1",
            name = "Virat Kohli",
            country = "India",
            isSelected = true
        ),
        SelectablePlayer(
            id = "2",
            name = "Pat Cummins",
            country = "Australia",
            isSelected = true
        ),
        SelectablePlayer(
            id = "3",
            name = "Jasprit Bumrah",
            country = "India",
            isSelected = false
        ),
        SelectablePlayer(
            id = "4",
            name = "Kane Williamson",
            country = "New Zealand",
            isSelected = false
        ),
        SelectablePlayer(
            id = "5",
            name = "Rohit Sharma",
            country = "India",
            isSelected = false
        ),
        SelectablePlayer(
            id = "6",
            name = "Ben Stokes",
            country = "England",
            isSelected = false
        ),
        SelectablePlayer(
            id = "7",
            name = "Steve Smith",
            country = "Australia",
            isSelected = false
        )
    )
}