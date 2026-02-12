package com.example.commentarybox.data.supabase

import com.example.commentarybox.BuildConfig
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.postgrest.from

object SupabaseClient {

    val client = createSupabaseClient(
        supabaseUrl = BuildConfig.SUPABASE_URL,
        supabaseKey = BuildConfig.SUPABASE_ANON_KEY
    ) {
        install(Postgrest)
        install(Auth)
    }

    // Fetch all matches
    suspend fun getMatches(): List<SupabaseMatch> {
        return client
            .from("live_matches")
            .select()
            .decodeList()
    }

    // Fetch single match by ID
    suspend fun getMatchById(matchId: Int): SupabaseMatch? {
        return client
            .from("matches")
            .select {
                filter {
                    eq("id", matchId)
                }
            }
            .decodeList<SupabaseMatch>()
            .firstOrNull()
    }

    // get one
    suspend fun getVenueById(id: Int): SupabaseVenue? {
        return client
            .from("venues")
            .select {
                filter { eq("id", id) }
            }
            .decodeList<SupabaseVenue>()
            .firstOrNull()
    }

    // get many
    suspend fun getVenuesByIds(ids: List<Int>): List<SupabaseVenue> {
        return client
            .from("venues")
            .select {
                filter { isIn("id", ids) }
            }
            .decodeList()
    }

    // get all
    suspend fun getAllVenues(): List<SupabaseVenue> {
        return client
            .from("venues")
            .select()
            .decodeList()
    }

}