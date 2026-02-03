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
            .from("matches")
            .select()
            .decodeList()
    }

    // Fetch single match by ID
    suspend fun getMatchById(matchId: String): SupabaseMatch? {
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
}