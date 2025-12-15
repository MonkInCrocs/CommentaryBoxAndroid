package com.example.commentarybox.presentation.ui.components.cards

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.Column

@Composable
fun TeamScore(
    teamName: String,
    score: String?,
    overs: String?
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(teamName)
        if (score != null) Text(score)
        if (overs != null) Text("($overs)")
    }
}
