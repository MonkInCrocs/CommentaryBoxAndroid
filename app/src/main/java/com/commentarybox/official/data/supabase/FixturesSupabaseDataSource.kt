package com.commentarybox.official.data.supabase

import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Columns
import io.github.jan.supabase.postgrest.query.Order
import javax.inject.Inject

class FixturesSupabaseDataSource @Inject constructor() {

    // Finished / completed
    suspend fun getRecentFixtures(
        limit: Int = 30
    ): List<FixtureSupabaseDto> {
        return SupabaseClient.client
            .from("previous_matches")   // ✅ changed
            .select {
                order("start_time", Order.DESCENDING)
                limit(limit.toLong())
            }
            .decodeList()
    }

    // Live
    suspend fun getLiveFixtures(): List<FixtureSupabaseDto> {
        return SupabaseClient.client
            .from("live_matches")   // ✅ changed
            .select {
                order("start_time", Order.DESCENDING)
            }
            .decodeList()
    }

    // Upcoming
    suspend fun getUpcomingFixtures(): List<FixtureSupabaseDto> {
        return SupabaseClient.client
            .from("upcoming_matches")   // ✅ changed
            .select {
                order("start_time", Order.ASCENDING)
            }
            .decodeList()
    }
}
