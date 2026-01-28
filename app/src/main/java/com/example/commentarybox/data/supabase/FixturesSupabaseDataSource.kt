package com.example.commentarybox.data.supabase

import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Columns
import io.github.jan.supabase.postgrest.query.Order
import javax.inject.Inject

class FixturesSupabaseDataSource @Inject constructor() {
    suspend fun getRecentFixtures(limit: Int = 30):
            List<FixtureSupabaseDto> {
        return SupabaseClient.client
            .from("fixtures")
            .select(columns = Columns.list("live", "status")) {
                filter {
                    eq("live", false)
                    isIn("status", listOf("Finished", "Completed"))
                }
                order("starting_at",Order.DESCENDING)
                limit(limit.toLong())
            }
            .decodeList()
    }
    suspend fun getLiveFixtures():
            List<FixtureSupabaseDto> {
        return SupabaseClient.client
            .from("livescores")
            .select {
                order("starting_at", Order.DESCENDING)
            }
            .decodeList()
    }
    suspend fun getUpcomingFixtures():
            List<FixtureSupabaseDto> {
        return SupabaseClient.client
            .from("fixtures")
            .select {
                order("starting_at", Order.ASCENDING)
            }
            .decodeList()
    }
}
