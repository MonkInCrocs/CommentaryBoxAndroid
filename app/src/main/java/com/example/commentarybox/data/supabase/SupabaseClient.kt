package com.example.commentarybox.data.supabase

import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest

object SupabaseClient {
    val client = createSupabaseClient(
        supabaseUrl = "https://agnkvnnzusvhqtydjkae.supabase.co",
        supabaseKey = "YOUR_PUBLIC_ANON_KEY"
    ) {
        install(Postgrest)
    }
}