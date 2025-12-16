package com.example.commentarybox.presentation.ui.components.cards

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.commentarybox.presentation.ui.screens.home.MatchSummary

@Composable
fun LiveMatchCard(match: MatchSummary) {
    Column(
        modifier = Modifier
            .padding(16.dp)
            .background(
                brush = Brush.verticalGradient(
                    listOf(Color(0xFF0B1A3A), Color.Black)
                ),
                shape = RoundedCornerShape(24.dp)
            )
            .padding(16.dp)
    ) {
        Text("LIVE", color = Color.Red)

        Text(
            "${match.teamA.name} vs ${match.teamB.name}",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
        Spacer(Modifier.height(8.dp))
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            TeamScore(match.teamA.name, match.scoreA, match.oversA)
            TeamScore(match.teamB.name, match.scoreB, match.oversB)
        }
        Spacer(Modifier.height(8.dp))
        match.requiredRuns?.let {
            Text("Need $it to win", color = MaterialTheme.colorScheme.onSurface)
        }
        match.striker?.let {
            Text("Striker: $it", color = MaterialTheme.colorScheme.onSurface)
        }
        match.bowler?.let {
            Text("Bowler: $it", color = MaterialTheme.colorScheme.onSurface)
        }
    }
}
