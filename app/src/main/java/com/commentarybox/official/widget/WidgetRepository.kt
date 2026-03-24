package com.commentarybox.official.widget

import com.commentarybox.official.BuildConfig
import com.commentarybox.official.data.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.postgrest
import io.github.jan.supabase.postgrest.query.Columns
import io.github.jan.supabase.postgrest.query.Order
import io.github.jan.supabase.postgrest.query.filter.FilterOperator
import android.util.Log
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import java.text.SimpleDateFormat
import java.util.Locale
import java.util.TimeZone



object WidgetRepository {
    private val client = SupabaseClient.client

    private fun parseDateToMillis(dateString: String?): Long {
        if (dateString.isNullOrEmpty()) return 0L
        return try {
            val format = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.getDefault())
            format.timeZone = TimeZone.getTimeZone("UTC")
            format.parse(dateString)?.time ?: 0L
        } catch (e: Exception) {
            0L
        }
    }

    suspend fun getUpcomingMatches(limit: Int): List<WidgetUpcomingMatch> {
        if (BuildConfig.SUPABASE_URL.isEmpty() || BuildConfig.SUPABASE_URL == "https://your-project.supabase.co") {
            throw Exception("Supabase URL is not configured")
        }
        Log.d("WidgetRepository", "Getting upcoming matches with limit $limit")
        val matches = SupabaseClient.getUpcomingMatches()
        return matches.take(limit).map { match ->
            WidgetUpcomingMatch(
                team1Code = match.team1?.teamCode ?: "T1",
                team1FlagUrl = match.team1?.teamFlag,
                team2Code = match.team2?.teamCode ?: "T2",
                team2FlagUrl = match.team2?.teamFlag,
                startTimeMs = parseDateToMillis(match.startTimeString),
                venue = match.venue?.name
            )
        }
    }

    suspend fun getPreviousMatches(limit: Int): List<WidgetPreviousMatch> {
        if (BuildConfig.SUPABASE_URL.isEmpty() || BuildConfig.SUPABASE_URL == "https://your-project.supabase.co") {
            throw Exception("Supabase URL is not configured")
        }
        val matches = SupabaseClient.getPreviousMatches()
        return matches.take(limit).map { match ->
            val winnerCode = when (match.winnerId) {
                match.team1Id -> match.team1?.teamCode
                match.team2Id -> match.team2?.teamCode
                else -> null
            }
            val t1s = "${match.team1Runs ?: 0} (${match.team1Overs ?: 0.0})"
            val t2s = "${match.team2Runs ?: 0} (${match.team2Overs ?: 0.0})"

            WidgetPreviousMatch(
                team1Code = match.team1?.teamCode ?: "T1",
                team1FlagUrl = match.team1?.teamFlag,
                team2Code = match.team2?.teamCode ?: "T2",
                team2FlagUrl = match.team2?.teamFlag,
                winnerCode = winnerCode,
                team1Score = t1s,
                team2Score = t2s
            )
        }
    }

}
