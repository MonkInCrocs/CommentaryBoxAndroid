package com.commentarybox.official.presentation.ui.components.cards

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme

@Composable
fun TeamScore(
    teamName: String,
    score: String?,
    overs: String?
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(teamName, color = MaterialTheme.colorScheme.onSurface)
        if (score != null) Text(score, color = MaterialTheme.colorScheme.onSurface)
        if (overs != null) Text("($overs)", color = MaterialTheme.colorScheme.onSurface)
    }
}
