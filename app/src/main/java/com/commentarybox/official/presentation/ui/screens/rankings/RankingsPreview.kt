package com.commentarybox.official.presentation.ui.screens.rankings

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.commentarybox.official.presentation.ui.components.navigation.CustomBottomNavBar
import com.commentarybox.official.presentation.ui.theme.CommentaryBoxTheme

@Preview(
    name = "Rankings – Interactive",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun RankingsInteractivePreview() {
    var selectedFormat by remember {
        mutableStateOf(RankingFormat.ODI)
    }
    val teamsForFormat = when (selectedFormat) {
        RankingFormat.ODI -> mockOdiTeams
        RankingFormat.T20I -> mockT20iTeams
        RankingFormat.TEST -> mockTestTeams
    }
    CommentaryBoxTheme {
        Scaffold(
            bottomBar = {
                CustomBottomNavBar(
                    currentRoute = "rankings",
                    onItemSelected = {}
                )
            }
        ) { padding ->
            Box(
                modifier = Modifier
                    .padding(padding)
                    .background(Color.Black)
            ) {
                RankingsScreen(
                    teams = teamsForFormat,
                    selectedFormat = selectedFormat,
                    onFormatChange = { selectedFormat = it }
                )
            }
        }
    }
}
/* ---------- MOCK DATA ---------- */

private val mockTestTeams = listOf(
    TeamRankingUi(1, "Australia", "AUS", 124, 3732,30,Color(0xFFFFC107)),
    TeamRankingUi(2, "South Africa", "SA", 116, 3581,31,Color(0xFF2E7D32)),
    TeamRankingUi(3, "England", "ENG", 112, 4469,40,Color(0xFF1565C0)),
    TeamRankingUi(4, "India", "IND", 104, 4064,39,Color(0xFF0D47A1)),
    TeamRankingUi(5, "New Zealand", "NZ", 98, 2839,29,Color(0xFF90A4AE)),
    TeamRankingUi(6, "Sri Lanka", "SL", 88, 2364,27,Color(0xFF3949AB)),
    TeamRankingUi(7, "Pakistan", "PAK", 82, 2050,25,Color(0xFF1B5E20)),
    TeamRankingUi(8, "West Indies", "WI", 69, 2270,33,Color(0xFF4E342E)),
    TeamRankingUi(9, "Bangladesh", "BAN", 63, 1888,30,Color(0xFF00695C)),
    TeamRankingUi(10, "Ireland", "IRE", 23, 185,8,Color(0xFF169B62))
)

private val mockOdiTeams = listOf(
    TeamRankingUi(1, "India", "IND", 121, 5089,42,Color(0xFF0D47A1)),
    TeamRankingUi(2, "New Zealand", "NZ", 113, 4956,44,Color(0xFF90A4AE)),
    TeamRankingUi(3, "Australia", "AUS", 109, 4134,38,Color(0xFFFFC107)),
    TeamRankingUi(4, "Pakistan", "PAK", 105, 4294,41,Color(0xFF1B5E20)),
    TeamRankingUi(5, "Sri Lanka", "SL", 100, 4392,44,Color(0xFF3949AB)),
    TeamRankingUi(6, "South Africa", "SA", 98, 4022,41,Color(0xFF2E7D32)),
    TeamRankingUi(7, "Afghanistan", "AFG", 95, 2657,28,Color(0xFFB71C1C)),
    TeamRankingUi(8, "England", "ENG", 86, 3432,40,Color(0xFF1565C0)),
    TeamRankingUi(9, "West Indies", "WI", 77, 3173,41,Color(0xFF4E342E)),
    TeamRankingUi(10, "Bangladesh", "BAN", 76, 2882,38,Color(0xFF00695C))
)

private val mockT20iTeams = listOf(
    TeamRankingUi(1, "India", "IND", 272, 19312,71,Color(0xFF0D47A1)),
    TeamRankingUi(2, "Australia", "AUS", 267, 11199,42,Color(0xFFFFC107)),
    TeamRankingUi(3, "England", "ENG", 258, 11609,45,Color(0xFF1565C0)),
    TeamRankingUi(4, "New Zealand", "NZ", 251, 13318,53,Color(0xFF90A4AE)),
    TeamRankingUi(5, "South Africa", "SA", 240, 12739,53,Color(0xFF2E7D32)),
    TeamRankingUi(6, "West Indies", "WI", 236, 14424,61,Color(0xFF4E342E)),
    TeamRankingUi(7, "Pakistan", "PAK", 235, 17427,74,Color(0xFF1B5E20)),
    TeamRankingUi(8, "Sri Lanka", "SL", 228, 11136,49,Color(0xFF3949AB)),
    TeamRankingUi(9, "Bangladesh", "BAN", 223, 14925,67,Color(0xFF00695C)),
    TeamRankingUi(10, "Afghanistan", "AFG", 220, 9895,45,Color(0xFFB71C1C))
)


