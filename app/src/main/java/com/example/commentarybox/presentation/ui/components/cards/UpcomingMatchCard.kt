package com.example.commentarybox.presentation.ui.components.cards

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.commentarybox.presentation.ui.screens.home.MatchSummary

@Composable
fun UpcomingMatchCard(match: MatchSummary) {
    Column(
        modifier = Modifier
            .padding(16.dp)
            .background(
                Color(0xFF0B3C78),
                RoundedCornerShape(24.dp)
            )
            .padding(16.dp)
    ) {
        Text("UPCOMING MATCH", color = MaterialTheme.colorScheme.onSurface)
        Text(
            "${match.teamA.name} vs ${match.teamB.name}",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
        Text(match.startTime, color = MaterialTheme.colorScheme.onSurface)
        Text(match.venue, color = MaterialTheme.colorScheme.onSurface)
    }
}