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
import com.example.commentarybox.data.remote.models.Match
import io.github.jan.supabase.postgrest.from
import kotlinx.coroutines.flow.asStateFlow

class MatchViewModel(private val supabase: io.github.jan.supabase.SupabaseClient) : ViewModel() {
    private val _matchData = MutableStateFlow<Match?>(null)
    val matchData = _matchData.asStateFlow()
    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()
    fun loadMatch(id: Int) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val result = supabase.from("match")
                    .select {
                        filter { eq("matchid", id) }
                    }
                    .decodeSingleOrNull<Match>()
                _matchData.value = result
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                _isLoading.value = false
            }
        }
    }
}

//class MatchDetailsViewModel(
//    private val matchId: String,
//    private val matchType: MatchType,
//    private val repository: MatchDetailsRepository
//) : ViewModel() {
//    private val _uiState = MutableStateFlow<MatchDetailsUiState?>(null)
//    val uiState: StateFlow<MatchDetailsUiState?> = _uiState
//    init {
//        loadMatchDetails()
//    }
//    private fun loadMatchDetails() {
//        viewModelScope.launch {
//            val uiState = when (matchType) {
//                MatchType.LIVE ->
//                    repository.getLiveMatch(matchId)
//                        ?.toMatchDetailsUi()
//                MatchType.PAST ->
//                    repository.getPastMatch(matchId)
//                        ?.toMatchDetailsUi()
//                MatchType.UPCOMING ->
//                    repository.getUpcomingMatch(matchId)
//                        ?.toMatchDetailsUi()
//            }
//            _uiState.value = uiState
//        }
//    }
//    fun onTabSelected(tab: MatchTab) {
//        _uiState.update { current ->
//            current?.copy(selectedTab = tab)
//        }
//    }
//}

//// In your ViewModel or a Repository
//fun observeLiveScores() {
//    val webSocketListener = object : WebSocketListener() {
//        override fun onMessage(webSocket: WebSocket, text: String) {
//            val updatedScore = parseJson(text)
//
//            // Update the UI State immediately
//            _uiState.update { currentState ->
//                currentState?.copy(
//                    hero = currentState.hero.copy(
//                        score = updatedScore.newScore,
//                        overs = updatedScore.newOvers
//                    )
//                )
//            }
//        }
//    }
//}

/* ---------- Match Type ---------- */

enum class MatchType {
    LIVE,
    PAST,
    UPCOMING
}
