package com.commentarybox.official

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.commentarybox.official.presentation.navigation.AppNavGraph
import com.commentarybox.official.presentation.ui.theme.CommentaryBoxTheme
import com.google.android.gms.ads.MobileAds
import dagger.hilt.android.AndroidEntryPoint


@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        MobileAds.initialize(this)
        setContent {
            CommentaryBoxTheme {
                AppNavGraph()

            }
        }
    }
}
