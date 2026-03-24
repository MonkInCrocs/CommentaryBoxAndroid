package com.commentarybox.official.presentation.ui.mappers

import com.commentarybox.official.domain.models.Scorecard
import com.commentarybox.official.domain.models.InningsScorecard
import com.commentarybox.official.domain.models.BattingInnings
import com.commentarybox.official.domain.models.BowlingInnings
import com.commentarybox.official.domain.models.Team
import com.commentarybox.official.presentation.ui.screens.matchdetails.*

fun Scorecard.toScorecardUi(): ScorecardUi =
    ScorecardUi(
        innings = innings.map { it.toUi() }
    )

fun InningsScorecard.toUi(): InningsScorecardUi =
    InningsScorecardUi(
        team = team.toUi(),
        inningsLabel = inningsLabel,
        batting = batting.toUi(),
        bowling = bowling.toUi(),
        partnerships = partnerships.map {
            PartnershipUi(
                players = it.players,
                runs = it.runs
            )
        },
        fallOfWickets = fallOfWickets.map {
            FallOfWicketUi(
                score = it.score,
                batsman = it.batsman
            )
        }
    )

fun BattingInnings.toUi(): BattingInningsUi =
    BattingInningsUi(
        team = team.toUi(),
        batsmen = batsmen.map {
            BatsmanUi(
                name = it.name,
                runs = it.runs,
                balls = it.balls,
                fours = it.fours,
                sixes = it.sixes,
                strikeRate = it.strikeRate,
                isOut = it.isOut,
                dismissalText = it.dismissalText
            )
        },
        extras = extras,
        total = total
    )

fun BowlingInnings.toUi(): BowlingInningsUi =
    BowlingInningsUi(
        bowlers = bowlers.map {
            BowlerUi(
                name = it.playerName,
                overs = it.overs,
                runs = it.runs,
                wickets = it.wickets,
                economy = it.economy
            )
        }
    )
