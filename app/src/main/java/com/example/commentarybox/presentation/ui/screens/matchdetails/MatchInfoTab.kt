package com.example.commentarybox.presentation.ui.screens.matchdetails

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.commentarybox.data.remote.models.Match

@Composable
fun MatchInfoTab(info: MatchInfoUi) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        /* ---------- MATCH SUMMARY CARD ---------- */
        item {
            InfoCard(title = "Match Details") {
                InfoRow("Venue", "${info.venueName}, ${info.venueCity}")
                InfoRow("Date & Time", info.dateTime)
                info.toss?.let { InfoRow("Toss", it) }
            }
        }

        /* ---------- OFFICIALS ---------- */
        if (info.umpires.isNotEmpty()) {
            item {
                InfoCard(title = "Match Officials") {
                    info.umpires.forEach {
                        BulletText(it)
                    }
                }
            }
        }

        /* ---------- SQUADS ---------- */
        item {
            InfoCard(title = "Playing Squads") {
                info.squads.forEach { squad ->
                    TeamSquadExpandable(squad)
                    Spacer(Modifier.height(12.dp))
                }
            }
        }
    }
}


@Composable
private fun InfoCard(
    title: String,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = Color(0xFF121212),
                shape = MaterialTheme.shapes.large
            )
            .padding(16.dp)
    ) {
        Text(
            text = title.uppercase(),
            style = MaterialTheme.typography.labelMedium,
            color = Color.Gray
        )
        Spacer(Modifier.height(12.dp))
        content()
    }
}


@Composable
private fun InfoRow(label: String, value: String?) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top
    ) {
        Text(
            text = label,
            modifier = Modifier.width(110.dp),
            style = MaterialTheme.typography.bodySmall,
            color = Color.White.copy(alpha = 0.6f)
        )
        Text(
            text = value?:"Unknown Location",
            style = MaterialTheme.typography.bodyMedium,
            color = Color.White
        )
    }
    Spacer(Modifier.height(6.dp))
}

@Composable
private fun BulletText(text: String) {
    Text(
        text = "• $text",
        style = MaterialTheme.typography.bodyMedium,
        color = Color.White.copy(alpha = 0.9f)
    )
    Spacer(Modifier.height(4.dp))
}

@Composable
private fun TeamSquadExpandable(squad: SquadUi) {
    var expanded by remember { mutableStateOf(false) }
    Column {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { expanded = !expanded },
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = squad.teamName,
                style = MaterialTheme.typography.titleSmall,
                color = Color.White,
                modifier = Modifier.weight(1f)
            )
            Text(
                text = if (expanded) "Hide" else "Show",
                style = MaterialTheme.typography.labelSmall,
                color = Color(0xFF4CAF50)
            )
        }
        if (expanded) {
            Spacer(Modifier.height(8.dp))
            squad.players.forEach { player ->
                Text(
                    text = "• ${player.name} ${player.badge ?: ""}",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.White.copy(alpha = 0.85f)
                )
            }
        }
    }
}

//@Composable
//fun MatchInfoTab(match: Match?) {
//    Column(
//        modifier = Modifier.fillMaxSize().padding(16.dp).verticalScroll(rememberScrollState()),
//        verticalArrangement = Arrangement.spacedBy(16.dp)
//    ) {
//        InfoSection("General Info") {
//            InfoRow("Venue ID", match?.venueId?.toString() ?: "N/A")
//            InfoRow("Date", match?.datetime ?: "N/A")
//            InfoRow("Result", match?.result ?: "Ongoing")
//        }
//
//        InfoSection("Toss Details") {
//            InfoRow("Winner ID", match?.tossWinnerTeamId?.toString() ?: "-")
//            InfoRow("Decision", match?.tossDecision ?: "-")
//        }
//    }
//}
//
//@Composable
//fun InfoSection(title: String, content: @Composable ColumnScope.() -> Unit) {
//    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
//        Text(title, color = Color.Gray, style = MaterialTheme.typography.labelMedium)
//        Column(
//            modifier = Modifier
//                .fillMaxWidth()
//                .clip(RoundedCornerShape(16.dp))
//                .background(Color(0xFF1C1C1E))
//                .padding(16.dp),
//            verticalArrangement = Arrangement.spacedBy(12.dp),
//            content = content
//        )
//    }
//}
//
//@Composable
//fun InfoRow(label: String, value: String) {
//    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
//        Text(label, color = Color.Gray)
//        Text(value, color = Color.White, fontWeight = FontWeight.Bold)
//    }
//}
