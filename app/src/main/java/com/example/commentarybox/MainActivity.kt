package com.example.commentarybox

import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.commentarybox.presentation.navigation.AppNavGraph
import com.example.commentarybox.presentation.ui.theme.CommentaryBoxTheme
import dagger.hilt.android.AndroidEntryPoint

val supabase = createSupabaseClient(
    supabaseUrl = "https://agnkvnnzusvhqtydjkae.supabase.co",
    supabaseKey = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6ImFnbmt2bm56dXN2aHF0eWRqa2FlIiwicm9sZSI6ImFub24iLCJpYXQiOjE3NjUwMjU4OTIsImV4cCI6MjA4MDYwMTg5Mn0.zsPQhEO0POqEku6Z6VeD5rNLS259ke-dPgsYilJ3uFk"
) {
    install(Postgrest)
}

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CommentaryBoxTheme {
                AppNavGraph()
            }
        }
    }
}
