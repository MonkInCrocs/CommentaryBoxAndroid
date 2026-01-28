package com.example.commentarybox.data.mapper

import android.util.Log
import com.example.commentarybox.data.remote.dto.BallDto
import com.example.commentarybox.data.remote.dto.BattingDto
import com.example.commentarybox.data.remote.dto.BowlingDto
import com.example.commentarybox.data.remote.dto.MatchDto
import com.example.commentarybox.data.remote.dto.TeamDto
import com.example.commentarybox.data.supabase.FixtureSupabaseDto
import com.example.commentarybox.data.supabase.SupabaseTeam
import com.example.commentarybox.domain.models.Ball
import com.example.commentarybox.domain.models.Batsman
import com.example.commentarybox.domain.models.Batter
import com.example.commentarybox.domain.models.BattingInnings
import com.example.commentarybox.domain.models.Bowler
import com.example.commentarybox.domain.models.BowlingInnings
import com.example.commentarybox.domain.models.InningsScorecard
import com.example.commentarybox.domain.models.LiveMatch
import com.example.commentarybox.domain.models.Match
import com.example.commentarybox.domain.models.PlayingSquad
import com.example.commentarybox.domain.models.Scorecard
import com.example.commentarybox.domain.models.Team

fun FixtureSupabaseDto.toDomain(): Match {
    return Match(
        matchId = id.toInt(),
        teamA = null,
        teamB = null,
        teamAId = localteam_id?.toInt() ?: -1,
        teamBId = visitorteam_id?.toInt() ?: -1,

        scoreA = localteam_dl_score?.let {
            "${it}/${localteam_dl_wickets ?: 0}"
        },
        oversA = localteam_dl_overs?.toString(),

        scoreB = visitorteam_dl_score?.let {
            "${it}/${visitorteam_dl_wickets ?: 0}"
        },
        oversB = visitorteam_dl_overs?.toString(),

        isLive = live == true,
        isUpcoming = status == "NS",

        startTime = starting_at ?: "",
        date = starting_at?.substringBefore("T"),

        venueName = null,
        venueCity = null,

        battingTeamId = null,
        battingScore = null,
        battingWickets = null,
        battingOvers = null,

        playingSquads = emptyList(),
        liveData = null,
        scorecard = null,

        teamALogo = "",
        teamBLogo = "",
        teamAShort = "",
        teamBShort = "",
        note = note,
        startTimeMillis = null,
        endTimeMillis = null
    )
}

fun MatchDto.toDomain(
    localTeam: TeamDto?,
    visitorTeam: TeamDto?
): Match {
    fun resolveTeam(teamId: Int): Team =
        when (teamId) {
            localteam_id -> localTeam!!.toDomain()
            visitorteam_id -> visitorTeam!!.toDomain()
            else -> Team(teamId, "Unknown", "", "", false, 0, format = "")
        }
    Log.d(
        "LIVE_DEBUG",
        """
        isLive=$live batting=${batting?.size}
        bowling=${bowling?.size} balls=${balls?.size}
        """.trimIndent()
    )
    val s1Batting = batting?.filter { it.scoreboard == "S1" } ?: emptyList()
    val s2Batting = batting?.filter { it.scoreboard == "S2" } ?: emptyList()

    val s1Bowling = bowling?.filter { it.scoreboard == "S1" } ?: emptyList()
    val s2Bowling = bowling?.filter { it.scoreboard == "S2" } ?: emptyList()

    val playerNameMap: Map<Int, String> =
        (lineup
            ?.map { it.toDomain() }
            ?.associate { player ->
                player.id to player.name
            }
            ?: emptyMap()
                )
    val innings = mutableListOf<InningsScorecard>()
    if (s1Batting.isNotEmpty() || s1Bowling.isNotEmpty()) {
        innings.add(
            buildInnings("S1", localteam_id,
                s1Batting, s1Bowling, localTeam, visitorTeam, playerNameMap
            )
        )
    }
    if (s2Batting.isNotEmpty() || s2Bowling.isNotEmpty()) {
        innings.add(
            buildInnings("S2", visitorteam_id,
                s2Batting, s2Bowling, localTeam, visitorTeam, playerNameMap
            )
        )
    }
    val localteam_dl_data = runs?.find { it.team_id == localteam_id }
    val visitorteam_dl_data = runs?.find { it.team_id == visitorteam_id }
    val localTeamPlayers = lineup
        ?.filter { it.lineup.team_id == localTeam?.id }
        ?.map { it.toDomain() }
        ?: emptyList()

    val visitorTeamPlayers = lineup
        ?.filter { it.lineup.team_id == visitorTeam?.id }
        ?.map { it.toDomain() }
        ?: emptyList()
    val activeBatting = batting?.filter { it.active } ?: emptyList()
    val strikerDto = activeBatting.firstOrNull { it.strike }
        ?: activeBatting.firstOrNull()
    val nonStrikerDto = activeBatting.firstOrNull { it.player_id != strikerDto?.player_id }
    val activeBattingTeamId = activeBatting.firstOrNull()?.team_id
    val liveBatting = batting?.filter { it.active } ?: emptyList()

    val heroTeam =
        if (activeBattingTeamId == localteam_id) localTeam?.toDomain()
        else visitorTeam?.toDomain()
    val liveTeamRuns = runs?.firstOrNull { it.team_id == activeBattingTeamId }

    val heroRuns = liveTeamRuns?.score
    val heroWickets = liveTeamRuns?.wickets
    val heroOvers = liveTeamRuns?.overs
    val activeBowling = bowling?.filter {
        it.team_id != activeBattingTeamId
    } ?: emptyList()
    val bowlerDto = activeBowling.firstOrNull()
    val liveRuns = runs?.find { it.team_id == activeBattingTeamId }
    val liveMatch = if (live) {
        LiveMatch(
            striker = strikerDto?.let {
                Batter(
                    playerName = playerNameMap[it.player_id] ?: "Player ${it.player_id}",
                    runs = it.score,
                    ballsFaced = it.ball,
                    isOnStrike = true
                )
            } ?: Batter("-", 0, 0, true),

            nonStriker = nonStrikerDto?.let {
                Batter(
                    playerName = playerNameMap[it.player_id] ?: "Player ${it.player_id}",
                    runs = it.score,
                    ballsFaced = it.ball,
                    isOnStrike = false
                )
            } ?: Batter("-", 0, 0, false),

            bowler = bowlerDto?.let {
                Bowler(
                    playerName = playerNameMap[it.player_id] ?: "Player ${it.player_id}",
                    overs = it.overs.toString(),
                    runs = it.runs,
                    wickets = it.wickets,
                    economy = it.rate
                )
            } ?: Bowler("-", "0.0", 0, 0, 0.0),
            thisOver = balls
                ?.takeLast(6)
                ?.map { ball ->
                    when {
                        ball.is_wicket == true -> "W"
                        ball.score?.isSix == true -> "6"
                        ball.score?.isFour == true -> "4"
                        else -> ball.score?.runs?.toString() ?: "•"
                    }
                }
                ?: emptyList(),
            balls = balls?.map { it.toDomain() } ?: emptyList()
        )
    } else null
    return Match(
        matchId = id,
        teamA = localTeam?.toDomain(),
        teamB = visitorTeam?.toDomain(),
        teamAId = localteam_id,
        teamBId = visitorteam_id,
        playingSquads = listOf(
            PlayingSquad(
                teamId = localteam_id,
                teamName = localTeam?.name ?: "",
                players = localTeamPlayers
            ),
            PlayingSquad(
                teamId = visitorteam_id,
                teamName = visitorTeam?.name ?: "",
                players = visitorTeamPlayers
            )
        ),
        scoreA = localteam_dl_data?.let { "${it.score}/${it.wickets}" },
        oversA = localteam_dl_data?.overs?.toString(),
        scoreB = visitorteam_dl_data?.let { "${it.score}/${it.wickets}" },
        oversB = visitorteam_dl_data?.overs?.toString(),
        battingTeamId = activeBattingTeamId,
        battingScore = heroRuns,
        battingWickets = heroWickets,
        battingOvers = heroOvers,
        teamALogo = localTeam?.imagePath ?: "",
        teamBLogo = visitorTeam?.imagePath ?: "",
        teamAShort = localTeam?.code ?: "T$localteam_id",
        teamBShort = visitorTeam?.code ?: "T$visitorteam_id",
        isUpcoming = status == "NS",
        isLive = live,
        startTime = starting_at ?: "Unknown Time",
        date = starting_at?.substringBefore("T"),
        venueName = venue?.name,
        venueCity = venue?.city,
        startTimeMillis = starting_at?.substringBefore("T")?.replace("-", "")?.toLong(),
        endTimeMillis = ending_at?.substringBefore("T")?.replace("-", "")?.toLong(),
        note = note,
        liveData = liveMatch,
        scorecard = if (innings.isNotEmpty()) Scorecard(innings) else null
    )
}

fun buildInnings(
    scoreboard: String,
    teamId: Int,
    batting: List<BattingDto>,
    bowling: List<BowlingDto>,
    localTeam: TeamDto?,
    visitorTeam: TeamDto?,
    playerNameMap: Map<Int, String>
): InningsScorecard {

    val team =
        if (teamId == localTeam?.id) localTeam.toDomain()
        else visitorTeam!!.toDomain()
    return InningsScorecard(
        team = team,
        inningsLabel = if (scoreboard == "S1") "1st Innings" else "2nd Innings",
        batting = BattingInnings(
            team = team,
            batsmen = batting.map {
                val isOut = (it.fowScore ?: 0) > 0 || (it.fowBalls ?: 0.0) > 0
                val dismissal = if (isOut) {
                    it.getDismissalText(playerNameMap)
                } else {
                    "not out"
                }
                Batsman(
                    name = playerNameMap[it.player_id] ?: "Player ${it.player_id}",
                    runs = it.score,
                    balls = it.ball,
                    fours = it.fours,
                    sixes = it.sixes,
                    strikeRate = it.strikeRate.toString(),
                    isOut = isOut,
                    dismissalText = dismissal
                )
            },
            extras = "",
            total = ""
        ),

        bowling = BowlingInnings(
            bowlers = bowling.map {
                Bowler(
                    playerName = playerNameMap[it.player_id] ?: "Player ${it.player_id}",
                    overs = it.overs.toString(),
                    runs = it.runs,
                    wickets = it.wickets,
                    economy = it.rate
                )
            }
        ),
        partnerships = emptyList(),
        fallOfWickets = emptyList()
    )
}

fun BallDto.toDomain(): Ball {
    return Ball(
        runs = score?.runs,
        isFour = score?.isFour == true,
        isSix = score?.isSix == true,
        isWicket = is_wicket == true
    )
}

private fun BattingDto.getDismissalText(playerNameMap: Map<Int, String>): String {
    val bowler = bowling_player_id?.let { playerNameMap[it] }
    val fielder = catch_stump_player_id?.let { playerNameMap[it] }
    return when {
        fielder != null && bowler != null -> "c $fielder b $bowler"
        bowler != null -> "b $bowler"
        else -> "not out"
    }
}
