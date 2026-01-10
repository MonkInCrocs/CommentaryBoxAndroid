package com.example.commentarybox.presentation.ui.screens.rankings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.commentarybox.domain.repository.RankingsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RankingsViewModel @Inject constructor(
    private val repository: RankingsRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(RankingsUiState())
    val uiState = _uiState.asStateFlow()

    fun loadRankings(format: RankingFormat) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }

            val teams = repository.getTeamRankings(format).map { it.toUi() }
//            val players = repository.getPlayerRankings(format).map { it.toUi() }

            _uiState.update {
                it.copy(
                    teams = teams,
                    players = emptyList(),
                    selectedFormat = format,
                    isLoading = false
                )
            }
        }
    }
}