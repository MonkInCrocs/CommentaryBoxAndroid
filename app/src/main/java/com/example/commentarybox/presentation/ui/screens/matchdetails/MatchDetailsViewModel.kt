package com.example.commentarybox.presentation.ui.screens.matchdetails

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.commentarybox.data.mapper.toMatchDetailsUi
import com.example.commentarybox.domain.repository.MatchDetailsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import androidx.lifecycle.viewModelScope
import com.example.commentarybox.domain.models.Match
import dagger.hilt.android.lifecycle.HiltViewModel
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.from
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class MatchDetailsViewModel @Inject constructor(
    private val supabase: SupabaseClient
) : ViewModel() {

    private val _uiState = MutableStateFlow<MatchDetailsUiState?>(null)
    val uiState: StateFlow<MatchDetailsUiState?> = _uiState.asStateFlow()

    fun loadMatch(matchId: Int) {
        viewModelScope.launch {
            try {
                val match = supabase
                    .from("match")
                    .select { filter { eq("matchid", matchId) } }
                    .decodeSingleOrNull<Match>()

                match?.let {
                    _uiState.value = it.toMatchDetailsUi()
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
    fun onTabSelected(tab: MatchTab) {
        _uiState.update { it?.copy(selectedTab = tab) }
    }
}

/* ---------- Match Type ---------- */

enum class MatchType {
    LIVE,
    PAST,
    UPCOMING
}
