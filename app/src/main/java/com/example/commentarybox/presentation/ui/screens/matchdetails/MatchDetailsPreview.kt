package com.example.commentarybox.presentation.ui.screens.matchdetails

import android.content.res.Configuration
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.example.commentarybox.presentation.ui.theme.CommentaryBoxTheme

private val previewLiveUi = LiveMatchUi(
    striker = BatterUi(
        name = "Virat Kohli",
        runs = 82,
        balls = 74,
        isOnStrike = true
    ),
    nonStriker = BatterUi(
        name = "Rohit Sharma",
        runs = 34,
        balls = 29,
        isOnStrike = false
    ),
    bowler = BowlerUi(
        name = "Mitchell Starc",
        overs = "8.2",
        runs = 48,
        wickets = 2,
        economy = "5.85"
    ),
    thisOver = ThisOverUi(
        balls = listOf("1", "4", "W", "0", "6", "0")
    ),
    winProbability = WinProbabilityUi(
        teamA = 50,
        draw = 20,
        teamB = 30
    )
)


@Preview(
    name = "Match Details – Full (Dark)",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun MatchDetailsFullPreview() {
    val india = TeamUi(
        name = "India",
        shortName = "IND",
        logoKey = "IND"
    )
    val australia = TeamUi(
        name = "Australia",
        shortName = "AUS",
        logoKey = "AUS"
    )
    var previewState by remember {
        mutableStateOf(
            MatchDetailsUiState(
                matchId = "IND_AUS_01",
                header = MatchHeaderUi(title = "IND vs AUS", isLive = true),
                hero = ScoreHeroUi(
                    battingTeam = india,
                    inningsText = "2nd Innings",
                    score = "266/4",
                    overs = "45.0/50",
                    runRate = "5.91",
                    requiredRate = "8.40",
                    statusText = "India need 45 runs in 30 balls",
                    isLive = true,
                    heroColor = Color(0xFF1E88E5) // India blue
                ),
                tabs = listOf(
                    MatchTab.INFO,
                    MatchTab.LIVE,
                    MatchTab.SCORECARD,
                    MatchTab.COMMENTARY
                ),
                selectedTab = MatchTab.LIVE,
                info = MatchInfoUi(
                    venue = "Wankhede Stadium, Mumbai",
                    dateTime = "12 April 2025 • 7:30 PM IST",
                    umpires = listOf(
                        "Nitin Menon",
                        "Marais Erasmus"
                    ),
                    toss = "India won the toss and elected to bat",
                    squads = listOf(
                        TeamSquadUi(
                            team = india,
                            players = listOf(
                                "Rohit Sharma",
                                "Shubman Gill",
                                "Virat Kohli",
                                "KL Rahul",
                                "Hardik Pandya",
                                "Ravindra Jadeja",
                                "Kuldeep Yadav",
                                "Jasprit Bumrah"
                            )
                        ),
                        TeamSquadUi(
                            team = australia,
                            players = listOf(
                                "David Warner",
                                "Travis Head",
                                "Steve Smith",
                                "Marnus Labuschagne",
                                "Glenn Maxwell",
                                "Mitchell Starc",
                                "Pat Cummins",
                                "Adam Zampa"
                            )
                        )
                    )
                ),
                scorecard = ScorecardUi(
                    batting = BattingInningsUi(
                        team = india,
                        batsmen = listOf(
                            BatsmanUi(
                                name = "Virat Kohli",
                                runs = 82,
                                balls = 74,
                                fours = 6,
                                sixes = 2,
                                strikeRate = "110.8",
                                isOut = false
                            ),
                            BatsmanUi(
                                name = "KL Rahul",
                                runs = 45,
                                balls = 38,
                                fours = 3,
                                sixes = 1,
                                strikeRate = "118.4",
                                isOut = true
                            )
                        )
                    ),
                    bowling = BowlingInningsUi(
                        bowlers = listOf(
                            BowlerUi(
                                name = "Mitchell Starc",
                                overs = "9.0",
                                runs = 54,
                                wickets = 2,
                                economy = "6.00"
                            ),
                            BowlerUi(
                                name = "Pat Cummins",
                                overs = "8.0",
                                runs = 46,
                                wickets = 1,
                                economy = "5.75"
                            )
                        )
                    ),
                    partnerships = listOf(
                        PartnershipUi(
                            players = "Kohli & Rahul",
                            runs = "78 (64)"
                        )
                    ),
                    fallOfWickets = listOf(
                        FallOfWicketUi(
                            score = "124/3",
                            batsman = "Shubman Gill"
                        ),
                        FallOfWicketUi(
                            score = "201/4",
                            batsman = "KL Rahul"
                        )
                    )
                ),
                commentary = listOf(
                    CommentaryBallUi(
                        over = "45.1",
                        text = "FOUR! Kohli drives through covers.",
                        type = CommentaryType.FOUR
                    ),
                    CommentaryBallUi(
                        over = "45.2",
                        text = "Wide ball down the leg side.",
                        type = CommentaryType.WIDE
                    ),
                    CommentaryBallUi(
                        over = "45.3",
                        text = "SIX! Massive hit over long-on.",
                        type = CommentaryType.SIX
                    ),
                    CommentaryBallUi(
                        over = "45.4",
                        text = "WICKET! Rahul edges behind.",
                        type = CommentaryType.WICKET
                    ),
                    CommentaryBallUi(
                        over = "45.5",
                        text = "FIFTY for Virat Kohli!",
                        type = CommentaryType.FIFTY
                    )
                ),
                isLoading = false,
                live = previewLiveUi
            )
        )
    }
    CommentaryBoxTheme {
        MatchDetailsScreen(
            ui = previewState,
            onBack = {},
            onTabSelected = { tab -> previewState = previewState.copy(selectedTab = tab) }
        )
    }
}
