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
        id = "kkr",
        name = "Kolkata Knight Riders",
        shortName = "KKR",
        logoUrl = "",
    ),
    Team(
        id = "mi",
        name = "Mumbai Indians",
        shortName = "MI",
        logoUrl = "",
    ),
    Team(
        id = "rcb",
        name = "Royal Challengers Bangalore",
        shortName = "RCB",
        logoUrl = "",
    ),
)
