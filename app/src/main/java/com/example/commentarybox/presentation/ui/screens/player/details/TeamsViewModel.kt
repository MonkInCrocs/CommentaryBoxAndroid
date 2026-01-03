package com.example.commentarybox.presentation.ui.screens.player.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.commentarybox.domain.models.Team
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class TeamsViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(TeamsUiState(isLoading = true))
    val uiState: StateFlow<TeamsUiState> = _uiState

    fun loadTeams() {
        viewModelScope.launch {

            // TODO: Fetch from API later
            delay(500) // fake loading

            _uiState.value = TeamsUiState(
                isLoading = false,
                teams = mockTeams // this we will create in a second
            )
        }
    }
}

private val mockTeams = listOf(
    Team(
        id = 1001,
        name = "Chennai Super Kings",
        shortCode = "CSK",
        logoUrl = "",
        isNational = false,
        countryCode = 0
    ),
    Team(
        id = 1002,
        name = "Delhi Capitals",
        shortCode = "DC",
        logoUrl = "",
        isNational = false,
        countryCode = 0
    ),
    Team(
        id = 1003,
        name = "Gujarat Titans",
        shortCode = "GT",
        logoUrl = "",
        isNational = false,
        countryCode = 0
    ),
    Team(
        id = 1004,
        name = "Kolkata Knight Riders",
        shortCode = "KKR",
        logoUrl = "",
        isNational = false,
        countryCode = 0
    ),
    Team(
        id = 1005,
        name = "Lucknow Super Giants",
        shortCode = "LSG",
        logoUrl = "",
        isNational = false,
        countryCode = 0
    ),
    Team(
        id = 1006,
        name = "Mumbai Indians",
        shortCode = "MI",
        logoUrl = "",
        isNational = false,
        countryCode = 0
    ),
    Team(
        id = 1007,
        name = "Punjab Kings",
        shortCode = "PBKS",
        logoUrl = "",
        isNational = false,
        countryCode = 0
    ),
    Team(
        id = 1008,
        name = "Rajasthan Royals",
        shortCode = "RR",
        logoUrl = "",
        isNational = false,
        countryCode = 0
    ),
    Team(
        id = 1009,
        name = "Royal Challengers Bangalore",
        shortCode = "RCB",
        logoUrl = "",
        isNational = false,
        countryCode = 0
    ),
    Team(
        id = 1010,
        name = "Sunrisers Hyderabad",
        shortCode = "SRH",
        logoUrl = "",
        isNational = false,
        countryCode = 0
    )
)
