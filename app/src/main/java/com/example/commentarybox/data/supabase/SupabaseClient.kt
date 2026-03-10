package com.example.commentarybox.data.supabase

import com.example.commentarybox.BuildConfig
import com.example.commentarybox.domain.models.*
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Columns
import io.github.jan.supabase.postgrest.query.Order

object SupabaseClient {

    val client = createSupabaseClient(
        supabaseUrl = BuildConfig.SUPABASE_URL,
        supabaseKey = BuildConfig.SUPABASE_ANON_KEY
    ) {
        install(Postgrest)
        install(Auth)
    }

    suspend fun getLiveMatches(): List<DBLiveMatch> {
        return client
            .from("live_matches")
            .select(columns = Columns.raw("*, venues:venues(name), team1:teams!team1_id(name, team_code, logo, team_flag), team2:teams!team2_id(name, team_code, logo, team_flag)")) {
                order("start_time", Order.DESCENDING)
            }
            .decodeList()
    }

    suspend fun getUpcomingMatches(): List<DBUpcomingMatch> {
        return client
            .from("upcoming_matches")
            .select(columns = Columns.raw("*, venues:venues(name), team1:teams!team1_id(name, team_code, logo, team_flag), team2:teams!team2_id(name, team_code, logo, team_flag)")) {
                order("start_time", Order.ASCENDING)
            }
            .decodeList()
    }

    suspend fun getPreviousMatches(): List<PreviousMatch> {
        return client
            .from("previous_matches")
            .select(columns = Columns.raw("*, venues:venues(name), toss_won:teams!tosswon_id(name, team_code, logo, team_flag), team1:teams!team1_id(name, team_code, logo, team_flag), team2:teams!team2_id(name, team_code, logo, team_flag)")) {
                order("start_time", Order.DESCENDING)
            }
            .decodeList()
    }

    suspend fun getDetailedMatchData(matchId: Int): DetailedMatchData? {
        // First try to check if it's a live match
        var isLive = false
        var isUpcoming = false
        var matchInfo = client.from("live_matches")
            .select(columns = Columns.raw("*, venues:venues(name), team1:teams!team1_id(name, team_code, logo, team_flag), team2:teams!team2_id(name, team_code, logo, team_flag)")) {
                filter { eq("match_id", matchId) }
            }.decodeSingleOrNull<DBLiveMatch>()

        if (matchInfo != null) {
            isLive = true
        } else {
            // Check if it's a previous match
            val prevMatch = client.from("previous_matches")
                .select(columns = Columns.raw("*, venues:venues(name), team1:teams!team1_id(name, team_code, logo, team_flag), team2:teams!team2_id(name, team_code, logo, team_flag)")) {
                    filter { eq("match_id", matchId) }
                }.decodeSingleOrNull<PreviousMatch>()
            
            if (prevMatch != null) {
                isLive = false
                matchInfo = DBLiveMatch(
                    matchId = prevMatch.matchId,
                    matchType = prevMatch.matchType,
                    startTimeString = prevMatch.startTimeString,
                    venueId = prevMatch.venueId,
                    venue = prevMatch.venue,
                    toss = null,
                    status = prevMatch.status ?: prevMatch.note,
                    lastUpdatedString = null,
                    team1Id = prevMatch.team1Id,
                    team2Id = prevMatch.team2Id,
                    team1 = prevMatch.team1,
                    team2 = prevMatch.team2,
                    team1Runs = prevMatch.team1Runs,
                    team1Wickets = prevMatch.team1Wickets,
                    team1Overs = prevMatch.team1Overs,
                    team2Runs = prevMatch.team2Runs,
                    team2Wickets = prevMatch.team2Wickets,
                    team2Overs = prevMatch.team2Overs,
                    overs = null,
                    live = false
                )
            } else {
                // Check if it's an upcoming match
                val upcomingMatch = client.from("upcoming_matches")
                    .select(columns = Columns.raw("*, venues:venues(name), team1:teams!team1_id(name, team_code, logo, team_flag), team2:teams!team2_id(name, team_code, logo, team_flag)")) {
                        filter { eq("match_id", matchId) }
                    }.decodeSingleOrNull<DBUpcomingMatch>() ?: return null
                
                isUpcoming = true
                matchInfo = DBLiveMatch(
                    matchId = upcomingMatch.matchId,
                    matchType = upcomingMatch.matchType,
                    startTimeString = upcomingMatch.startTimeString,
                    venueId = upcomingMatch.venueId,
                    venue = upcomingMatch.venue,
                    toss = null,
                    status = upcomingMatch.status ?: "Upcoming",
                    lastUpdatedString = null,
                    team1Id = upcomingMatch.team1Id,
                    team2Id = upcomingMatch.team2Id,
                    team1 = upcomingMatch.team1,
                    team2 = upcomingMatch.team2,
                    team1Runs = null,
                    team1Wickets = null,
                    team1Overs = null,
                    team2Runs = null,
                    team2Wickets = null,
                    team2Overs = null,
                    overs = null,
                    live = false
                )
            }
        }

        // Fetch stats if it's not an upcoming match
        val battingStats = if (isUpcoming) emptyList() else {
            try {
                val battingTable = if (isLive) "live_batting" else "previous_batting"
                client.from(battingTable)
                    .select(columns = Columns.raw("*, players(*)")) {
                        filter { eq("match_id", matchId) }
                    }.decodeList<BattingStat>()
            } catch (e: Exception) {
                try {
                    // Fallback to batting_stats if specific live/previous tables fail
                    client.from("batting_stats")
                        .select(columns = Columns.raw("*, players(*)")) {
                            filter { eq("match_id", matchId) }
                        }.decodeList<BattingStat>()
                } catch (e2: Exception) {
                    emptyList()
                }
            }
        }

        val bowlingStats = if (isUpcoming) emptyList() else {
            try {
                val bowlingTable = if (isLive) "live_bowling" else "previous_bowling"
                client.from(bowlingTable)
                    .select(columns = Columns.raw("*, players(*)")) {
                        filter { eq("match_id", matchId) }
                    }.decodeList<BowlingStat>()
            } catch (e: Exception) {
                try {
                    // Fallback to bowling_stats if specific live/previous tables fail
                    client.from("bowling_stats")
                        .select(columns = Columns.raw("*, players(*)")) {
                            filter { eq("match_id", matchId) }
                        }.decodeList<BowlingStat>()
                } catch (e2: Exception) {
                    emptyList()
                }
            }
        }

        return DetailedMatchData(
            matchId = matchId,
            matchType = matchInfo.matchType,
            team1Id = matchInfo.team1Id,
            team2Id = matchInfo.team2Id,
            venue = matchInfo.venueName,
            startTime = matchInfo.startTimeString,
            status = matchInfo.status,
            team1Name = matchInfo.team1?.name,
            team1Code = matchInfo.team1?.teamCode,
            team2Name = matchInfo.team2?.name,
            team2Code = matchInfo.team2?.teamCode,
            team1Runs = matchInfo.team1Runs,
            team1Wickets = matchInfo.team1Wickets,
            team1Overs = matchInfo.team1Overs,
            team2Runs = matchInfo.team2Runs,
            team2Wickets = matchInfo.team2Wickets,
            team2Overs = matchInfo.team2Overs,
            batting = battingStats,
            bowling = bowlingStats
        )
    }

    suspend fun getVenueById(id: Int): SupabaseVenue? {
        return client.from("venues")
            .select {
                filter { eq("id", id) }
            }.decodeSingleOrNull<SupabaseVenue>()
    }

    suspend fun getVenuesByIds(ids: List<Int>): List<SupabaseVenue> {
        return client.from("venues")
            .select {
                filter { isIn("id", ids) }
            }.decodeList<SupabaseVenue>()
    }

    suspend fun getAllVenues(): List<SupabaseVenue> {
        return client.from("venues")
            .select()
            .decodeList<SupabaseVenue>()
    }

    suspend fun getAllRules(): List<SupabaseRule> {
        return client.from("rules")
            .select()
            .decodeList<SupabaseRule>()
    }

    suspend fun getAllFacts(): List<SupabaseFact> {
        return client.from("facts")
            .select()
            .decodeList<SupabaseFact>()
    }

    suspend fun getTeamRankings(format: String): List<com.example.commentarybox.data.supabase.SupabaseTeamRanking> {
        return client.from("team_rankings")
            .select(columns = io.github.jan.supabase.postgrest.query.Columns.raw("*, team:teams!team_id(name, team_code, logo, team_flag)")) {
                filter { eq("format", format) }
            }
            .decodeList()
    }
}