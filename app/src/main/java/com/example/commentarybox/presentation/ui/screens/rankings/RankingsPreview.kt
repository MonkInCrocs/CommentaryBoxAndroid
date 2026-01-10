package com.example.commentarybox.presentation.ui.screens.rankings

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
import com.example.commentarybox.presentation.ui.components.navigation.CustomBottomNavBar
import com.example.commentarybox.presentation.ui.theme.CommentaryBoxTheme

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
                    players = previewPlayers,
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

val previewPlayers = listOf(
    // TEST BATSMEN
    PlayerRankingUi(1, "Joe Root", "England", 898, PlayerRole.BATSMAN, RankingFormat.TEST, Color(0xFF1565C0)),
    PlayerRankingUi(2, "Kane Williamson", "New Zealand", 827, PlayerRole.BATSMAN, RankingFormat.TEST, Color(0xFF90A4AE)),
    PlayerRankingUi(3, "Steve Smith", "Australia", 823, PlayerRole.BATSMAN, RankingFormat.TEST, Color(0xFFFFC107)),
    PlayerRankingUi(4, "Harry Brook", "England", 820, PlayerRole.BATSMAN, RankingFormat.TEST, Color(0xFF1565C0)),
    PlayerRankingUi(5, "Kamindu Mendis", "Sri Lanka", 781, PlayerRole.BATSMAN, RankingFormat.TEST, Color(0xFF3949AB)),
    PlayerRankingUi(6, "Temba Bavuma", "South Africa", 775, PlayerRole.BATSMAN, RankingFormat.TEST, Color(0xFF2E7D32)),
    PlayerRankingUi(7, "Travis Head", "Australia", 774, PlayerRole.BATSMAN, RankingFormat.TEST, Color(0xFFFFC107)),
    PlayerRankingUi(8, "Yashasvi Jaiswal", "India", 750, PlayerRole.BATSMAN, RankingFormat.TEST, Color(0xFF0D47A1)),
    PlayerRankingUi(9, "Saud Shakeel", "Pakistan", 734, PlayerRole.BATSMAN, RankingFormat.TEST, Color(0xFF1B5E20)),
    PlayerRankingUi(10, "Daryl Mitchell", "New Zealand", 730, PlayerRole.BATSMAN, RankingFormat.TEST, Color(0xFF90A4AE)),

    // ODI BATSMEN
    PlayerRankingUi(1, "Rohit Sharma", "India", 781, PlayerRole.BATSMAN, RankingFormat.ODI, Color(0xFF0D47A1)),
    PlayerRankingUi(2, "Virat Kohli", "India", 773, PlayerRole.BATSMAN, RankingFormat.ODI, Color(0xFF0D47A1)),
    PlayerRankingUi(3, "Daryl Mitchell", "New Zealand", 766, PlayerRole.BATSMAN, RankingFormat.ODI, Color(0xFF90A4AE)),
    PlayerRankingUi(4, "Ibrahim Zadran", "Afghanistan", 764, PlayerRole.BATSMAN, RankingFormat.ODI, Color(0xFFB71C1C)),
    PlayerRankingUi(5, "Shubman Gill", "India", 723, PlayerRole.BATSMAN, RankingFormat.ODI, Color(0xFF0D47A1)),
    PlayerRankingUi(6, "Babar Azam", "Pakistan", 722, PlayerRole.BATSMAN, RankingFormat.ODI, Color(0xFF1B5E20)),
    PlayerRankingUi(7, "Harry Tector", "Ireland", 708, PlayerRole.BATSMAN, RankingFormat.ODI, Color(0xFF169B62)),
    PlayerRankingUi(8, "Shai Hope", "West Indies", 701, PlayerRole.BATSMAN, RankingFormat.ODI, Color(0xFF4E342E)),
    PlayerRankingUi(9, "Charith Asalanka", "Sri Lanka", 690, PlayerRole.BATSMAN, RankingFormat.ODI, Color(0xFF3949AB)),
    PlayerRankingUi(10, "Shreyas Iyer", "India", 679, PlayerRole.BATSMAN, RankingFormat.ODI, Color(0xFF0D47A1)),

    // T20I BATSMEN
    PlayerRankingUi(1, "Abhishek Sharma", "India", 909, PlayerRole.BATSMAN, RankingFormat.T20I, Color(0xFF0D47A1)),
    PlayerRankingUi(2, "Phil Salt", "England", 849, PlayerRole.BATSMAN, RankingFormat.T20I, Color(0xFF1565C0)),
    PlayerRankingUi(3, "Pathum Nissanka", "Sri Lanka", 779, PlayerRole.BATSMAN, RankingFormat.T20I, Color(0xFF3949AB)),
    PlayerRankingUi(4, "Tilak Verma", "India", 774, PlayerRole.BATSMAN, RankingFormat.T20I, Color(0xFF0D47A1)),
    PlayerRankingUi(5, "Jos Buttler", "England", 770, PlayerRole.BATSMAN, RankingFormat.T20I, Color(0xFF1565C0)),
    PlayerRankingUi(6, "Sahibzada Farhan", "Pakistan", 752, PlayerRole.BATSMAN, RankingFormat.T20I, Color(0xFF1B5E20)),
    PlayerRankingUi(7, "Travis Head", "Australia", 713, PlayerRole.BATSMAN, RankingFormat.T20I, Color(0xFFFFC107)),
    PlayerRankingUi(8, "Mitchell Marsh", "Australia", 684, PlayerRole.BATSMAN, RankingFormat.T20I, Color(0xFFFFC107)),
    PlayerRankingUi(9, "Tim Seifert", "New Zealand", 683, PlayerRole.BATSMAN, RankingFormat.T20I, Color(0xFF90A4AE)),
    PlayerRankingUi(10, "Suryakumar Yadav", "India", 669, PlayerRole.BATSMAN, RankingFormat.T20I, Color(0xFF0D47A1)),

    // TEST BOWLERS
    PlayerRankingUi(1, "Jasprit Bumrah", "India", 879, PlayerRole.BOWLER, RankingFormat.TEST, Color(0xFF0D47A1)),
    PlayerRankingUi(2, "Mitchell Starc", "Australia", 852, PlayerRole.BOWLER, RankingFormat.TEST, Color(0xFFFFC107)),
    PlayerRankingUi(3, "Matt Henry", "New Zealand", 844, PlayerRole.BOWLER, RankingFormat.TEST, Color(0xFF90A4AE)),
    PlayerRankingUi(4, "Noman Ali", "Pakistan", 843, PlayerRole.BOWLER, RankingFormat.TEST, Color(0xFF1B5E20)),
    PlayerRankingUi(5, "Marco Jansen", "South Africa", 825, PlayerRole.BOWLER, RankingFormat.TEST, Color(0xFF2E7D32)),
    PlayerRankingUi(6, "Pat Cummins", "Australia", 821, PlayerRole.BOWLER, RankingFormat.TEST, Color(0xFFFFC107)),
    PlayerRankingUi(7, "Kagiso Rabada", "South Africa", 807, PlayerRole.BOWLER, RankingFormat.TEST, Color(0xFF2E7D32)),
    PlayerRankingUi(8, "Josh Hazlewood", "Australia", 799, PlayerRole.BOWLER, RankingFormat.TEST, Color(0xFFFFC107)),
    PlayerRankingUi(9, "Scott Boland", "Australia", 770, PlayerRole.BOWLER, RankingFormat.TEST, Color(0xFFFFC107)),
    PlayerRankingUi(10, "Nathan Lyon", "Australia", 757, PlayerRole.BOWLER, RankingFormat.TEST, Color(0xFFFFC107)),

    // ODI BOWLERS
    PlayerRankingUi(1, "Rashid Khan", "Afghanistan", 710, PlayerRole.BOWLER, RankingFormat.ODI, Color(0xFFB71C1C)),
    PlayerRankingUi(2, "Jofra Archer", "England", 670, PlayerRole.BOWLER, RankingFormat.ODI, Color(0xFF1565C0)),
    PlayerRankingUi(3, "Kuldeep Yadav", "India", 655, PlayerRole.BOWLER, RankingFormat.ODI, Color(0xFF0D47A1)),
    PlayerRankingUi(4, "Maheesh Theekshana", "Sri Lanka", 647, PlayerRole.BOWLER, RankingFormat.ODI, Color(0xFF3949AB)),
    PlayerRankingUi(5, "Keshav Maharaj", "South Africa", 646, PlayerRole.BOWLER, RankingFormat.ODI, Color(0xFF2E7D32)),
    PlayerRankingUi(6, "Bernard Scholtz", "Namibia", 645, PlayerRole.BOWLER, RankingFormat.ODI, Color(0xFF003580)),
    PlayerRankingUi(7, "Mitchell Santner", "New Zealand", 636, PlayerRole.BOWLER, RankingFormat.ODI, Color(0xFF90A4AE)),
    PlayerRankingUi(8, "Josh Hazlewood", "Australia", 628, PlayerRole.BOWLER, RankingFormat.ODI, Color(0xFFFFC107)),
    PlayerRankingUi(9, "Abrar Ahmed", "Pakistan", 624, PlayerRole.BOWLER, RankingFormat.ODI, Color(0xFF1B5E20)),
    PlayerRankingUi(10, "Matt Henry", "New Zealand", 619, PlayerRole.BOWLER, RankingFormat.ODI, Color(0xFF90A4AE)),

    // T20I BOWLERS
    PlayerRankingUi(1, "Varun Chakravarthy", "India", 818, PlayerRole.BOWLER, RankingFormat.T20I, Color(0xFF0D47A1)),
    PlayerRankingUi(2, "Jacob Duffy", "New Zealand", 699, PlayerRole.BOWLER, RankingFormat.T20I, Color(0xFF90A4AE)),
    PlayerRankingUi(3, "Rashid Khan", "Afghanistan", 694, PlayerRole.BOWLER, RankingFormat.T20I, Color(0xFFB71C1C)),
    PlayerRankingUi(4, "Abrar Ahmed", "Pakistan", 691, PlayerRole.BOWLER, RankingFormat.T20I, Color(0xFF1B5E20)),
    PlayerRankingUi(5, "Wanindu Hasaranga", "Sri Lanka", 687, PlayerRole.BOWLER, RankingFormat.T20I, Color(0xFF3949AB)),
    PlayerRankingUi(6, "Adil Rashid", "England", 686, PlayerRole.BOWLER, RankingFormat.T20I, Color(0xFF1565C0)),
    PlayerRankingUi(7, "Akeal Hosein", "West Indies", 675, PlayerRole.BOWLER, RankingFormat.T20I, Color(0xFF4E342E)),
    PlayerRankingUi(8, "Mustafizur Rahman", "Bangladesh", 665, PlayerRole.BOWLER, RankingFormat.T20I, Color(0xFF00695C)),
    PlayerRankingUi(9, "Nathan Ellis", "Australia", 660, PlayerRole.BOWLER, RankingFormat.T20I, Color(0xFFFFC107)),
    PlayerRankingUi(10, "Adam Zampa", "Australia", 655, PlayerRole.BOWLER, RankingFormat.T20I, Color(0xFFFFC107)),

    // TEST ALL-ROUNDERS
    PlayerRankingUi(1, "Ravindra Jadeja", "India", 455, PlayerRole.ALL_ROUNDER, RankingFormat.TEST, Color(0xFF0D47A1)),
    PlayerRankingUi(2, "Marco Jansen", "South Africa", 344, PlayerRole.ALL_ROUNDER, RankingFormat.TEST, Color(0xFF2E7D32)),
    PlayerRankingUi(3, "Ben Stokes", "England", 308, PlayerRole.ALL_ROUNDER, RankingFormat.TEST, Color(0xFF1565C0)),
    PlayerRankingUi(4, "Mehidy Hasan Miraz", "Bangladesh", 299, PlayerRole.ALL_ROUNDER, RankingFormat.TEST, Color(0xFF00695C)),
    PlayerRankingUi(5, "Mitchell Starc", "Australia", 295, PlayerRole.ALL_ROUNDER, RankingFormat.TEST, Color(0xFFFFC107)),
    PlayerRankingUi(6, "Pat Cummins", "Australia", 260, PlayerRole.ALL_ROUNDER, RankingFormat.TEST, Color(0xFFFFC107)),
    PlayerRankingUi(7, "Wiaan Mulder", "South Africa", 245, PlayerRole.ALL_ROUNDER, RankingFormat.TEST, Color(0xFF2E7D32)),
    PlayerRankingUi(8, "Joe Root", "England", 231, PlayerRole.ALL_ROUNDER, RankingFormat.TEST, Color(0xFF1565C0)),
    PlayerRankingUi(9, "Mitchell Santner", "New Zealand", 216, PlayerRole.ALL_ROUNDER, RankingFormat.TEST, Color(0xFF90A4AE)),
    PlayerRankingUi(10, "Gus Atkinson", "England", 211, PlayerRole.ALL_ROUNDER, RankingFormat.TEST, Color(0xFF1565C0)),

    // ODI ALL-ROUNDERS
    PlayerRankingUi(1, "Azmatullah Omarzai", "Afghanistan", 334, PlayerRole.ALL_ROUNDER, RankingFormat.ODI, Color(0xFFB71C1C)),
    PlayerRankingUi(2, "Sikandar Raza", "Zimbabwe", 302, PlayerRole.ALL_ROUNDER, RankingFormat.ODI, Color(0xFFE63946)),
    PlayerRankingUi(3, "Mohammad Nabi", "Afghanistan", 285, PlayerRole.ALL_ROUNDER, RankingFormat.ODI, Color(0xFFB71C1C)),
    PlayerRankingUi(4, "Mehidy Hasan Miraz", "Bangladesh", 273, PlayerRole.ALL_ROUNDER, RankingFormat.ODI, Color(0xFF00695C)),
    PlayerRankingUi(5, "Rashid Khan", "Afghanistan", 257, PlayerRole.ALL_ROUNDER, RankingFormat.ODI, Color(0xFFB71C1C)),
    PlayerRankingUi(6, "Mitchell Santner", "New Zealand", 255, PlayerRole.ALL_ROUNDER, RankingFormat.ODI, Color(0xFF90A4AE)),
    PlayerRankingUi(7, "Michael Bracewell", "New Zealand", 239, PlayerRole.ALL_ROUNDER, RankingFormat.ODI, Color(0xFF90A4AE)),
    PlayerRankingUi(8, "Wanindu Hasaranga", "Sri Lanka", 234, PlayerRole.ALL_ROUNDER, RankingFormat.ODI, Color(0xFF3949AB)),
    PlayerRankingUi(9, "Brandon McMullen", "Scotland", 228, PlayerRole.ALL_ROUNDER, RankingFormat.ODI, Color(0xFF005EB8)),
    PlayerRankingUi(10, "Axar Patel", "India", 215, PlayerRole.ALL_ROUNDER, RankingFormat.ODI, Color(0xFF0D47A1)),

    // T20I ALL-ROUNDERS
    PlayerRankingUi(1, "Hardik Pandya", "India", 252, PlayerRole.ALL_ROUNDER, RankingFormat.T20I, Color(0xFF0D47A1)),
    PlayerRankingUi(2, "Dipendra Singh Airee", "Nepal", 209, PlayerRole.ALL_ROUNDER, RankingFormat.T20I, Color(0xFFDC143C)),
    PlayerRankingUi(3, "Mohammad Nabi", "Afghanistan", 207, PlayerRole.ALL_ROUNDER, RankingFormat.T20I, Color(0xFFB71C1C)),
    PlayerRankingUi(4, "Roston Chase", "West Indies", 200, PlayerRole.ALL_ROUNDER, RankingFormat.T20I, Color(0xFF4E342E)),
    PlayerRankingUi(5, "Liam Livingstone", "England", 196, PlayerRole.ALL_ROUNDER, RankingFormat.T20I, Color(0xFF1565C0)),
    PlayerRankingUi(6, "Wanindu Hasaranga", "Sri Lanka", 192, PlayerRole.ALL_ROUNDER, RankingFormat.T20I, Color(0xFF3949AB)),
    PlayerRankingUi(7, "Sikandar Raza", "Zimbabwe", 189, PlayerRole.ALL_ROUNDER, RankingFormat.T20I, Color(0xFFE63946)),
    PlayerRankingUi(8, "Romario Shepherd", "West Indies", 183, PlayerRole.ALL_ROUNDER, RankingFormat.T20I, Color(0xFF4E342E)),
    PlayerRankingUi(9, "Marcus Stoinis", "Australia", 179, PlayerRole.ALL_ROUNDER, RankingFormat.T20I, Color(0xFFFFC107)),
    PlayerRankingUi(10, "Aiden Markram", "South Africa", 168, PlayerRole.ALL_ROUNDER, RankingFormat.T20I, Color(0xFF2E7D32))
)
