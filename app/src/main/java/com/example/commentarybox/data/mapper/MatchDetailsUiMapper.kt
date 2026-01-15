package com.example.commentarybox.data.mapper

import androidx.compose.ui.graphics.Color
import com.example.commentarybox.data.remote.dto.BallDto
import com.example.commentarybox.data.remote.dto.BattingDto
import com.example.commentarybox.data.remote.dto.MatchDto
import com.example.commentarybox.domain.models.Ball
import com.example.commentarybox.domain.models.LiveMatch
import com.example.commentarybox.domain.models.Match
import com.example.commentarybox.presentation.ui.mappers.toLiveMatchUi
import com.example.commentarybox.presentation.ui.mappers.toUi
import com.example.commentarybox.presentation.ui.screens.matchdetails.*
import com.example.commentarybox.presentation.ui.theme.TeamColors

fun Match.toMatchDetailsUi(): MatchDetailsUiState {
    val isLiveMatch = isLive
    val squadsUi = playingSquads.map { squad ->
        SquadUi(
            teamName = squad.teamName,
            players = squad.players.map { player ->
                PlayerUi(
                    name = player.name,
                    role = player.role,
                    imageUrl = player.imageUrl,
                    badge = when {
                        player.isCaptain -> "(C)"
                        player.isWicketKeeper -> "(WK)"
                        else -> null
                    }
                )
            }
        )
    }
    val battingTeam =
        if (battingTeamId == teamAId) teamA else teamB
    val heroScore =
        if (battingScore != null && battingWickets != null)
            "${battingScore}/${battingWickets}"
        else null
    val heroOvers = battingOvers?.toString()
    val heroCRR =
        if (battingOvers != null && battingOvers > 0 && battingScore != null)
            String.format("%.2f", battingScore / battingOvers)
        else null
    return MatchDetailsUiState(
        matchId = matchId,
        header = MatchHeaderUi(
            title = "$teamAShort vs $teamBShort",
            isLive = isLiveMatch
        ),
        hero = ScoreHeroUi(
            battingTeam = TeamUi(
                name = battingTeam?.name ?: "",
                shortName = battingTeam?.shortCode ?: "",
                logoKey = battingTeam?.logoUrl ?: ""
            ),
            score = heroScore,
            overs = heroOvers,
            runRate = heroCRR,
            requiredRate = null,
            statusText = note ?: "",
            heroColor = TeamColors.get(battingTeam?.shortCode ?: "")
        ),
        tabs = if (isLiveMatch) {
            listOf(
                MatchTab.INFO,
                MatchTab.LIVE,
                MatchTab.SCORECARD,
                MatchTab.COMMENTARY
            )
        } else {
            listOf(
                MatchTab.INFO,
                MatchTab.SCORECARD
            )
        },
        selectedTab = if (isLiveMatch) MatchTab.LIVE else MatchTab.SCORECARD,
        info = MatchInfoUi(
            venueName = venueName,
            venueCity = venueCity,
            dateTime = "${startTime.substringBefore("T")} • ${startTime.substringAfter("T").substringBeforeLast(":")}",
            umpires = emptyList(),
            squads = squadsUi,
            toss = null
        ),
        scorecard = scorecard?.toUi(),
        commentary = emptyList(),
        isLoading = false,
        live = liveData?.toUi()
    )
}

fun LiveMatch.toUi(): LiveMatchUi {
    return LiveMatchUi(
        thisOver = ThisOverUi(thisOver),
        striker = BatterUi(
            name = striker.playerName,
            runs = striker.runs,
            balls = striker.ballsFaced,
            isOnStrike = striker.isOnStrike
        ),
        nonStriker = BatterUi(
            name = nonStriker.playerName,
            runs = nonStriker.runs,
            balls = nonStriker.ballsFaced,
            isOnStrike = false
        ),
        bowler = BowlerUi(
            name = bowler.playerName,
            overs = bowler.overs,
            runs = bowler.runs,
            wickets = bowler.wickets,
            economy = bowler.economy
        ),
        winProbability = WinProbabilityUi(
            teamA = 50,
            teamB = 50,
            draw = 0
        )
    )
}
