package com.commentarybox.official.domain.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class DBLiveMatch(
    @SerialName("match_id") val matchId: Int,
    @SerialName("match_type") val matchType: String?,
    @SerialName("start_time") val startTimeString: String?,
    @SerialName("venue") val venueId: Int?,
    @SerialName("venues") val venue: MinimalVenue? = null,
    val toss: String?,
    val status: String?,
    @SerialName("last_updated") val lastUpdatedString: String?,
    @SerialName("team1_id") val team1Id: Int?,
    @SerialName("team2_id") val team2Id: Int?,
    @SerialName("team1") val team1: MinimalTeam? = null,
    @SerialName("team2") val team2: MinimalTeam? = null,
    @SerialName("team1_runs") val team1Runs: Int?,
    @SerialName("team1_wickets") val team1Wickets: Int?,
    @SerialName("team1_overs") val team1Overs: Double?,
    @SerialName("team2_runs") val team2Runs: Int?,
    @SerialName("team2_wickets") val team2Wickets: Int?,
    @SerialName("team2_overs") val team2Overs: Double?,
    val overs: Double?,
    val live: Boolean?
) {
    val venueName: String? get() = venue?.name
    val team1Name: String? get() = team1?.teamCode ?: team1?.name
    val team2Name: String? get() = team2?.teamCode ?: team2?.name
    val formattedScore: String get() = "${team1Runs ?: 0}/${team1Wickets ?: 0}"
}

@Serializable
data class DBUpcomingMatch(
    val id: Int,
    @SerialName("match_id") val matchId: Int,
    @SerialName("match_type") val matchType: String,
    @SerialName("start_time") val startTimeString: String,
    @SerialName("venue") val venueId: Int?,
    @SerialName("venues") val venue: MinimalVenue? = null,
    val status: String?,
    @SerialName("team1_id") val team1Id: Int?,
    @SerialName("team2_id") val team2Id: Int?,
    @SerialName("team1") val team1: MinimalTeam? = null,
    @SerialName("team2") val team2: MinimalTeam? = null,
    val live: Boolean?
) {
    val venueName: String? get() = venue?.name
    val team1Name: String? get() = team1?.teamCode ?: team1?.name
    val team2Name: String? get() = team2?.teamCode ?: team2?.name
}

@Serializable
data class PreviousMatch(
    val id: Int,
    @SerialName("match_id") val matchId: Int,
    @SerialName("match_type") val matchType: String?,
    @SerialName("start_time") val startTimeString: String?,
    @SerialName("venue") val venueId: Int?,
    @SerialName("venues") val venue: MinimalVenue? = null,
    val note: String?,
    @SerialName("team1_runs") val team1Runs: Int?,
    @SerialName("team2_runs") val team2Runs: Int?,
    @SerialName("team1_wickets") val team1Wickets: Int?,
    @SerialName("team2_wickets") val team2Wickets: Int?,
    @SerialName("team1_overs") val team1Overs: Double?,
    @SerialName("team2_overs") val team2Overs: Double?,
    @SerialName("tosswon_id") val tosswonId: Int?,
    @SerialName("toss_won") val tosswon: MinimalTeam? = null,
    @SerialName("archived_at") val archivedAtString: String?,
    @SerialName("team1_id") val team1Id: Int?,
    @SerialName("team2_id") val team2Id: Int?,
    @SerialName("team1") val team1: MinimalTeam? = null,
    @SerialName("team2") val team2: MinimalTeam? = null,
    @SerialName("winner") val winnerId: Int?,
    val status: String?
) {
    val venueName: String? get() = venue?.name
    val tossWinnerName: String? get() = tosswon?.teamCode ?: tosswon?.name
    val team1Name: String? get() = team1?.teamCode ?: team1?.name
    val team2Name: String? get() = team2?.teamCode ?: team2?.name
}

@Serializable
data class BattingStat(
    val id: Int,
    @SerialName("match_id") val matchId: Int?,
    @SerialName("team_id") val teamId: Int?,
    @SerialName("player_id") val playerId: Int?,
    val status: String?,
    val runs: Int?,
    val balls: Int?,
    val fours: Int?,
    val sixes: Int?,
    @SerialName("strike_rate") val strikeRate: Double?,
    @SerialName("players") val player: Player? = null
)

@Serializable
data class BowlingStat(
    val id: Int,
    @SerialName("match_id") val matchId: Int?,
    @SerialName("team_id") val teamId: Int?,
    @SerialName("player_id") val playerId: Int?,
    val overs: Double?,
    val maidens: Int?,
    val runs: Int?,
    val wickets: Int?,
    val nb: Int?,
    val wd: Int?,
    val eco: Double?,
    @SerialName("players") val player: Player? = null
)

@Serializable
data class Match(
    val matchId: Int,
    val teamAId: Int,
    val teamBId: Int,
    val teamA: MinimalTeam? = null,
    val teamB: MinimalTeam? = null,
    val matchName: String,
    val series: String? = null,
    val venueName: String?,
    val toss: String? = null,
    val umpires: String? = null,
    val referees: String? = null,
    val matchType: String?,
    val startTime: String,
    val isLive: Boolean,
    val isUpcoming: Boolean
)

data class DetailedMatchData(
    val matchId: Int,
    val matchType: String?,
    val team1Id: Int?,
    val team2Id: Int?,
    val venue: String?,
    val startTime: String?,
    val status: String?,
    val team1Name: String?,
    val team1Code: String?,
    val team2Name: String?,
    val team2Code: String?,
    val team1Runs: Int?,
    val team1Wickets: Int?,
    val team1Overs: Double?,
    val team2Runs: Int?,
    val team2Wickets: Int?,
    val team2Overs: Double?,
    val batting: List<BattingStat>,
    val bowling: List<BowlingStat>
)