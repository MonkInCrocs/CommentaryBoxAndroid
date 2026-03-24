package com.commentarybox.official.presentation.ui.screens.team.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.commentarybox.official.domain.models.Team
import com.commentarybox.official.domain.usecases.team.GetTeamUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class TeamDetailsUiState(
    val isLoading: Boolean = false,
    val team: Team? = null,
    val error: String? = null
)

@HiltViewModel
class TeamViewModel @Inject constructor(
    private val getTeamUseCase: GetTeamUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(TeamDetailsUiState())
    val uiState: StateFlow<TeamDetailsUiState> = _uiState.asStateFlow()

    fun loadTeam(teamId: Int) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            try {
                val team = getTeamUseCase(teamId)
                _uiState.update { it.copy(isLoading = false, team = team, error = null) }
            } catch (e: Exception) {
                _uiState.update { it.copy(isLoading = false, error = e.localizedMessage) }
            }
        }
    }
}
