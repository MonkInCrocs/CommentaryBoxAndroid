package com.example.commentarybox.presentation.ui.screens.matchdetails

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun ScorecardTab(scorecard: ScorecardUi) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        /* ---------- Batting ---------- */
        item {
            SectionTitle("${scorecard.batting.team.name} Batting")
            BattingTable(scorecard.batting.batsmen)
        }

        item {
            Spacer(Modifier.height(24.dp))
            SectionTitle("Bowling")
            BowlingTable(scorecard.bowling.bowlers)
        }

        item {
            Spacer(Modifier.height(24.dp))
            SectionTitle("Partnerships")
            PartnershipsSection(scorecard.partnerships)
        }

        item {
            Spacer(Modifier.height(24.dp))
            SectionTitle("Fall of Wickets")
            FallOfWicketsSection(scorecard.fallOfWickets)
        }
    }
}

@Composable
private fun SectionTitle(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.titleMedium,
        color = Color.White
    )
    Spacer(Modifier.height(8.dp))
}

@Composable
private fun BattingTable(batsmen: List<BatsmanUi>) {
    Column {
        TableHeader(listOf("Batsman", "R", "B", "4s", "6s", "SR"))
        batsmen.forEach {
            TableRow(
                cells = listOf(
                    if (it.isOut) it.name else "${it.name}*",
                    it.runs.toString(),
                    it.balls.toString(),
                    it.fours.toString(),
                    it.sixes.toString(),
                    it.strikeRate
                )
            )
        }
    }
}

@Composable
private fun BowlingTable(bowlers: List<BowlerUi>) {
    Column {
        TableHeader(listOf("Bowler", "O", "R", "W", "Econ"))
        bowlers.forEach {
            TableRow(
                cells = listOf(
                    it.name,
                    it.overs,
                    it.runs.toString(),
                    it.wickets.toString(),
                    it.economy
                )
            )
        }
    }
}

@Composable
private fun PartnershipsSection(partnerships: List<PartnershipUi>) {
    partnerships.forEach {
        InfoLine("${it.players} — ${it.runs}")
    }
}

@Composable
private fun FallOfWicketsSection(falls: List<FallOfWicketUi>) {
    falls.forEach {
        InfoLine("${it.score} • ${it.batsman}")
    }
}

@Composable
private fun TableHeader(headers: List<String>) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        headers.forEach {
            Text(
                text = it,
                modifier = Modifier.weight(1f),
                style = MaterialTheme.typography.labelMedium,
                color = Color.White.copy(alpha = 0.7f)
            )
        }
    }
    Divider(
        modifier = Modifier.padding(vertical = 6.dp),
        color = Color.White.copy(alpha = 0.2f)
    )
}

@Composable
private fun TableRow(cells: List<String>) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        cells.forEach {
            Text(
                text = it,
                modifier = Modifier.weight(1f),
                style = MaterialTheme.typography.bodySmall,
                color = Color.White
            )
        }
    }
}

@Composable
private fun InfoLine(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.bodySmall,
        color = Color.White.copy(alpha = 0.85f),
        modifier = Modifier.padding(vertical = 2.dp)
    )
}
