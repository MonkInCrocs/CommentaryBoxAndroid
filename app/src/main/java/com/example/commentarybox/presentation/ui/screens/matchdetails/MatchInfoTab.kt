package com.example.commentarybox.presentation.ui.screens.matchdetails

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun MatchInfoTab(info: MatchInfoUi) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        item {
            InfoSection(title = "Match Info") {
                InfoRow("Venue", info.venue)
                InfoRow("Date & Time", info.dateTime)
                info.toss?.let {
                    InfoRow("Toss", it)
                }
            }
        }
        item {
            Spacer(Modifier.height(16.dp))
            InfoSection(title = "Umpires") {
                info.umpires.forEach {
                    InfoRow(label = "", value = it)
                }
            }
        }
        item {
            Spacer(Modifier.height(16.dp))
            InfoSection(title = "Squads") {
                info.squads.forEach { squad ->
                    TeamSquadSection(squad)
                    Spacer(Modifier.height(12.dp))
                }
            }
        }
    }
}

@Composable
private fun InfoSection(
    title: String,
    content: @Composable ColumnScope.() -> Unit
) {
    Column {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = Color.White
        )
        Spacer(Modifier.height(8.dp))
        content()
    }
}

@Composable
private fun InfoRow(
    label: String,
    value: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
    ) {
        if (label.isNotEmpty()) {
            Text(
                text = "$label:",
                modifier = Modifier.width(100.dp),
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White.copy(alpha = 0.7f)
            )
        }
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            color = Color.White
        )
    }
}

@Composable
private fun TeamSquadSection(squad: TeamSquadUi) {
    Column {
        Text(
            text = squad.team.name,
            style = MaterialTheme.typography.labelLarge,
            color = Color.White
        )

        Spacer(Modifier.height(6.dp))

        squad.players.forEach { player ->
            Text(
                text = "• $player",
                style = MaterialTheme.typography.bodySmall,
                color = Color.White.copy(alpha = 0.85f)
            )
        }
    }
}
