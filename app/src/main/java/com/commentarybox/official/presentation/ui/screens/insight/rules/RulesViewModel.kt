package com.commentarybox.official.presentation.ui.screens.insight.rules

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.commentarybox.official.domain.models.Rule
import com.commentarybox.official.domain.repository.RulesRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class RulesUiState {
    data object Loading : RulesUiState()
    data class Success(val rules: List<Rule>) : RulesUiState()
    data class Error(val message: String) : RulesUiState()
}

@HiltViewModel
class RulesViewModel @Inject constructor(
    private val rulesRepository: RulesRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<RulesUiState>(RulesUiState.Loading)
    val uiState: StateFlow<RulesUiState> = _uiState.asStateFlow()

    init {
        loadRules()
    }

    fun loadRules() {
        viewModelScope.launch {
            _uiState.value = RulesUiState.Loading
            try {
                val rules = rulesRepository.getAllRules()
                _uiState.value = RulesUiState.Success(rules)
            } catch (e: Exception) {
                _uiState.value = RulesUiState.Error(e.message ?: "Failed to load rules")
            }
        }
    }
}
