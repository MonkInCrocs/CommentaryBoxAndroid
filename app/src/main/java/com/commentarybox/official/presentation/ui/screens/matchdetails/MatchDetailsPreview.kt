package com.commentarybox.official.presentation.ui.screens.matchdetails

import com.commentarybox.official.domain.models.DetailedMatchData

import android.content.res.Configuration
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.commentarybox.official.presentation.ui.theme.CommentaryBoxTheme

private val previewLiveUi = LiveMatchTabUi(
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
        economy = 5.85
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
        id = 1001,
        name = "India",
        teamType = "International",
        logoUrl = "IND"
    )
    val australia = TeamUi(
        id = 1002,
        name = "Australia",
        teamType = "International",
        logoUrl = "AUS"
    )
    val firstInnings = InningsScorecardUi(
        team = india,
        inningsLabel = "1st Innings",
        batting = BattingInningsUi(
            team = india,
            batsmen = listOf(
                BatsmanUi("Rohit Sharma", 54, 43, 6, 1, "125.6", true, dismissalText = "b Starc"),
                BatsmanUi("Virat Kohli", 78, 65, 7, 2, "120.0", true, dismissalText = "c Starc b Hazlewood"),
                BatsmanUi("KL Rahul", 32, 28, 3, 1, "114.2", false, dismissalText = "Not Out")
            ),
            extras = "12 (wd 5, nb 2, lb 3, b 2)",
            total = "276/7 (50)"
        ),
        bowling = BowlingInningsUi(
            bowlers = listOf(
                BowlerUi("Mitchell Starc", "10", 56, 2, 5.60),
                BowlerUi("Pat Cummins", "10", 48, 1, 4.80),
                BowlerUi("Adam Zampa", "10", 52, 3, 5.20)
            )
        ),
        partnerships = listOf(
            PartnershipUi("Rohit & Kohli", "96 (88)"),
            PartnershipUi("Kohli & Rahul", "54 (42)")
        ),
        fallOfWickets = listOf(
            FallOfWicketUi("112/1", "Rohit Sharma"),
            FallOfWicketUi("198/3", "KL Rahul")
        )
    )
    val secondInnings = InningsScorecardUi(
        team = australia,
        inningsLabel = "2nd Innings",
        batting = BattingInningsUi(
            team = australia,
            batsmen = listOf(
                BatsmanUi("David Warner", 44, 38, 5, 1, "115.7", true, dismissalText = "b Bumrah"),
                BatsmanUi("Steve Smith", 61, 52, 4, 2, "117.3", true, dismissalText = "c Rohit b Bumrah"),
                BatsmanUi("Glenn Maxwell", 29, 18, 2, 2, "161.1", false, dismissalText = "Not Out")
            ),
            extras = "10 (wd 6, nb 1, lb 2, b 1)",
            total = "266/8 (48.3)"
        ),
        bowling = BowlingInningsUi(
            bowlers = listOf(
                BowlerUi("Jasprit Bumrah", "10", 46, 3, 4.60),
                BowlerUi("Kuldeep Yadav", "10", 42, 2, 4.20),
                BowlerUi("Hardik Pandya", "8.3", 38, 1, 4.47)
            )
        ),
        partnerships = listOf(
            PartnershipUi("Warner & Smith", "72 (68)"),
            PartnershipUi("Smith & Maxwell", "48 (31)")
        ),
        fallOfWickets = listOf(
            FallOfWicketUi("89/2", "Warner"),
            FallOfWicketUi("178/5", "Maxwell")
        )
    )
    val over46Summary = OverSummaryUi(
        over = "46th Over",
        ballsSummary = listOf("1", "4", "2", "0", "1", "0"),
        runsInOver = 8,
        teamShortName = "IND",
        score = "266/4",
        striker = "Virat Kohli",
        strikerScore = "85(89)",
        nonStriker = "Hardik Pandya",
        nonStrikerScore = "37(41)",
        bowler = "Josh Hazlewood",
        bowlerFigures = "8-2-45-1"
    )
    var previewState by remember {
        mutableStateOf(
            MatchDetailsUiState(
                matchId = 101,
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
                selectedTab = MatchTab.SCORECARD,
                info = MatchInfoUi(
                    venueName = "Wankhede Stadium",
                    venueCity = "Mumbai, India",
                    dateTime = "12 April 2025 • 7:30 PM IST",
                    umpires = listOf(
                        "Nitin Menon",
                        "Marais Erasmus"
                    ),
                    toss = "India won the toss and elected to bat",
                    squads = listOf(
                        SquadUi(
                            teamName = "India",
                            players = listOf(
                                PlayerUi("Rohit Sharma", "Batsman", "", "C"),
                                PlayerUi("Shubman Gill", "Batsman", "", null),
                                PlayerUi("Virat Kohli", "Batsman", "", null),
                                PlayerUi("Shreyas Iyer", "Batsman", "", null),
                                PlayerUi("KL Rahul", "Batsman", "", "WK"),
                                PlayerUi("Hardik Pandya", "All-Rounder", "", null),
                                PlayerUi("Ravindra Jadeja", "All-Rounder", "", null),
                                PlayerUi("Kuldeep Yadav", "Bowler", "", null),
                                PlayerUi("Mohammed Shami", "Bowler", "", null),
                                PlayerUi("Mohammed Siraj", "Bowler", "", null),
                                PlayerUi("Jasprit Bumrah", "Bowler", "", null)
                            )
                        ),
                        SquadUi(
                            teamName = "Australia",
                            players = listOf(
                                PlayerUi("David Warner", "Batsman", "", null),
                                PlayerUi("Travis Head", "Batsman", "", null),
                                PlayerUi("Mitchell Marsh", "Batsman", "", null),
                                PlayerUi("Steve Smith", "Batsman", "", null),
                                PlayerUi("Marnus Labuschagne", "Batsman", "", null),
                                PlayerUi("Glenn Maxwell", "All-Rounder", "", null),
                                PlayerUi("Josh Inglis", "Batsman", "", "WK"),
                                PlayerUi("Mitchell Starc", "Bowler", "", null),
                                PlayerUi("Pat Cummins", "Bowler", "", "C"),
                                PlayerUi("Josh Hazlewood", "Bowler", "", null),
                                PlayerUi("Adam Zampa", "Bowler", "", null)
                            )
                        )
                    )
                ),
                commentary = listOf(
                    CommentaryBallUi(
                        over = "45.6",
                        bowler = "Josh Hazlewood",
                        striker = "Hardik Pandya",
                        nonStriker = "Virat Kohli",
                        strikerScore = "37(41)",
                        nonStrikerScore = "85(89)",
                        summary = "0",
                        text = "DOT! Eight off the over, and India remain comfortably on course.",
                        type = CommentaryType.DOT,
                        timeAgo = "1 min ago",
                        overSummary = over46Summary
                    ),
                    CommentaryBallUi(
                        over = "45.5",
                        bowler = "Josh Hazlewood",
                        striker = "Virat Kohli",
                        nonStriker = "Hardik Pandya",
                        strikerScore = "85(89)",
                        nonStrikerScore = "37(40)",
                        summary = "1",
                        text = "ONE! India know they can’t afford a collapse from here.",
                        type = CommentaryType.ONE,
                        timeAgo = "2 min ago"
                    )
                    ,
                    CommentaryBallUi(
                        over = "45.4",
                        bowler = "Josh Hazlewood",
                        striker = "Virat Kohli",
                        nonStriker = "Hardik Pandya",
                        strikerScore = "84(88)",
                        nonStrikerScore = "37(40)",
                        summary = "0",
                        text = "DOT! Well bowled, keeps it tight and denies the big shot.",
                        type = CommentaryType.DOT,
                        timeAgo = "2 min ago"
                    )
                    ,
                    CommentaryBallUi(
                        over = "45.3",
                        bowler = "Josh Hazlewood",
                        striker = "Virat Kohli",
                        nonStriker = "Hardik Pandya",
                        strikerScore = "84 (87)",
                        nonStrikerScore = "37 (40)",
                        summary = "2",
                        text = "TWO! This partnership is turning the tide firmly in India’s favour.",
                        type = CommentaryType.TWO,
                        timeAgo = "3 min ago"
                    ),
                    CommentaryBallUi(
                        over = "45.2",
                        bowler = "Josh Hazlewood",
                        striker = "Virat Kohli",
                        nonStriker = "Hardik Pandya",
                        strikerScore = "82 (86)",
                        nonStrikerScore = "37 (40)",
                        summary = "4",
                        text = "FOUR! That was right off the middle — Kohli finds the gap with precision.",
                        type = CommentaryType.FOUR,
                        timeAgo = "4 min ago"
                    ),
                    CommentaryBallUi(
                        over = "45.1",
                        bowler = "Josh Hazlewood",
                        striker = "Hardik Pandya",
                        nonStriker = "Virat Kohli",
                        strikerScore = "37 (40)",
                        nonStrikerScore = "78 (85)",
                        summary = "1",
                        text = "ONE! Good cricket all around — sensible placement and sharp running",
                        type = CommentaryType.ONE,
                        timeAgo = "5 min ago"
                    )
                ),
                isLoading = false,
                live = previewLiveUi,
                scorecard = ScorecardUi(
                    innings = listOf(firstInnings, secondInnings)
                )
            )
        )
    }
    val detailedData = DetailedMatchData(
        matchId = 101,
        matchType = "ODI Match",
        team1Id = 1001,
        team2Id = 1002,
        venue = "Wankhede Stadium, Mumbai",
        startTime = "12 April 2025 • 7:30 PM IST",
        status = "India need 45 runs in 30 balls",
        team1Name = "India",
        team1Code = "IND",
        team2Name = "Australia",
        team2Code = "AUS",
        team1Runs = 276,
        team1Wickets = 7,
        team1Overs = 50.0,
        team2Runs = 266,
        team2Wickets = 4,
        team2Overs = 45.0,
        batting = emptyList(),
        bowling = emptyList()
    )

    CommentaryBoxTheme {
        MatchDetailsContent(
            data = detailedData
        )
    }
}
