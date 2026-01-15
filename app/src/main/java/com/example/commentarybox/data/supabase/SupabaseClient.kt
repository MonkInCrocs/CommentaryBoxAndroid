package com.example.commentarybox.data.supabase

import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest

object SupabaseClient {
    val client = createSupabaseClient(
        supabaseUrl = "https://vgcfmpmgfcdtorxcwbrv.supabase.co/",
        supabaseKey = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6InZnY2ZtcG1nZmNkdG9yeGN3YnJ2Iiwicm9sZSI6InNlcnZpY2Vfcm9sZSIsImlhdCI6MTc2NzYxNzI2MCwiZXhwIjoyMDgzMTkzMjYwfQ.aEAKKUderbddUy5UkoFwRQ_o8xDtuT-qBe_WALq1imI"
    ) {
        install(Postgrest)
    }
}