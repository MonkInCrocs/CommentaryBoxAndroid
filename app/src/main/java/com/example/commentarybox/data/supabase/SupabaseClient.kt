package com.example.commentarybox.data.supabase

import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest

object SupabaseClient {
    val client = createSupabaseClient(
        supabaseUrl = "https://agnkvnnzusvhqtydjkae.supabase.co",
        supabaseKey = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6ImFnbmt2bm56dXN2aHF0eWRqa2FlIiwicm9sZSI6ImFub24iLCJpYXQiOjE3NjUwMjU4OTIsImV4cCI6MjA4MDYwMTg5Mn0.zsPQhEO0POqEku6Z6VeD5rNLS259ke-dPgsYilJ3uFk"
    ) {
        install(Postgrest)
    }
}