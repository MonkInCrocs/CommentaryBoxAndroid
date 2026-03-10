package com.example.commentarybox

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.commentarybox.presentation.navigation.AppNavGraph
import com.example.commentarybox.presentation.ui.theme.CommentaryBoxTheme
import com.google.android.gms.ads.MobileAds
import dagger.hilt.android.AndroidEntryPoint


@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        MobileAds.initialize(this)
        setContent {
            CommentaryBoxTheme {
                AppNavGraph()

            }
        }
    }
}
