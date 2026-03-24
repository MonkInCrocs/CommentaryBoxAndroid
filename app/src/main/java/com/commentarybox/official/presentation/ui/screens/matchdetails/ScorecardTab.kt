package com.commentarybox.official.presentation.ui.screens.matchdetails

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@Composable
fun ScorecardTab(scorecard: ScorecardUi) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        scorecard.innings.forEachIndexed { index, innings ->
            item {
                InningsScorecardSection(
                    title = "${innings.batting.team.name} Innings",
                    innings = innings
                )
            }

            item { Spacer(Modifier.height(32.dp)) }
        }
    }
}


@Composable
fun InningsScorecardSection(
    title: String,
    innings: InningsScorecardUi
) {
    var expanded by remember { mutableStateOf(true) }
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.Black)
    ) {
        /* ---------- Innings Header (Clickable) ---------- */
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { expanded = !expanded }
                .padding(vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                color = Color.White,
                modifier = Modifier.weight(1f)
            )
            Text(
                text = if (expanded) "HIDE" else "SHOW",
                style = MaterialTheme.typography.labelMedium,
                color = Color(0xFF4CAF50)
            )
        }
        HorizontalDivider(color = Color.White.copy(alpha = 0.15f))
        /* ---------- Collapsible Content ---------- */
        if (expanded) {
            Spacer(Modifier.height(12.dp))

            ScorecardSection(title = "Batting") {
                BattingTable(innings.batting.batsmen)
            }
            Spacer(Modifier.height(24.dp))
            ScorecardSection(title = "Bowling") {
                BowlingTable(innings.bowling.bowlers)
            }
            if (innings.partnerships.isNotEmpty()) {
                Spacer(Modifier.height(24.dp))
                PartnershipsSection(innings.partnerships)
            }
            if (innings.fallOfWickets.isNotEmpty()) {
                Spacer(Modifier.height(24.dp))
                FallOfWicketsSection(innings.fallOfWickets)
            }
        }
    }
}


@Composable
private fun ScorecardSection(
    title: String,
    content: @Composable ColumnScope.() -> Unit
) {
    Column {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = Color.White
        )
        Spacer(Modifier.height(12.dp))
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
        ) {
            content()
        }
    }
}

@Composable
private fun BattingTable(batsmen: List<BatsmanUi>) {
    Column {
        TableHeader(
            listOf("Batsman", "R", "B", "4s", "6s", "SR"),
            highlightIndex = 1,
        )
        batsmen.forEach { batsman ->
            BattingRow(batsman = batsman)
            HorizontalDivider(
                modifier = Modifier.padding(top = 8.dp),
                color = Color.White.copy(alpha = 0.08f),
                thickness = 1.dp
            )
        }
    }
}

@Composable
fun BattingRow(batsman: BatsmanUi) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.Top
    ) {
        /* ---------- Batter Name + Dismissal ---------- */
        Column(
            modifier = Modifier.weight(1.6f)
        ) {
            Text(
                text = batsman.name,
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White
            )
            val dismissalColor =
                if (batsman.dismissalText.equals("not out", ignoreCase = true))
                    Color(0xFF4CAF50) // green
                else
                    Color.Gray
            Text(
                text = batsman.dismissalText,
                style = MaterialTheme.typography.bodySmall,
                color = dismissalColor
            )

        }
        /* ---------- Runs ---------- */
        Text(
            text = batsman.runs.toString(),
            modifier = Modifier.weight(0.6f),
            color = Color.White,
            textAlign = TextAlign.End,
            fontWeight = FontWeight.SemiBold
        )
        Text(
            text = batsman.balls.toString(),
            modifier = Modifier.weight(0.6f),
            color = Color.White.copy(alpha = 0.75f),
            textAlign = TextAlign.End
        )
        Text(
            text = batsman.fours.toString(),
            modifier = Modifier.weight(0.6f),
            color = Color.White.copy(alpha = 0.75f),
            textAlign = TextAlign.End
        )
        Text(
            text = batsman.sixes.toString(),
            modifier = Modifier.weight(0.6f),
            color = Color.White.copy(alpha = 0.75f),
            textAlign = TextAlign.End
        )
        Text(
            text = batsman.strikeRate,
            modifier = Modifier.weight(0.8f),
            color = Color.White.copy(alpha = 0.75f),
            textAlign = TextAlign.End
        )
    }
}

@Composable
private fun BowlingTable(bowlers: List<BowlerUi>) {
    Column {
        TableHeader(
            listOf("Bowler", "O", "R", "W", "Econ"),
            highlightIndex = 3
        )

        bowlers.forEach { bowler ->
            TableRow(
                cells = listOf(
                    bowler.name,
                    bowler.overs,
                    bowler.runs.toString(),
                    bowler.wickets.toString(),
                    bowler.economy.toString()
                ),
                highlightIndex = 3
            )
        }
    }
}


@Composable
fun PartnershipsSection(partnerships: List<PartnershipUi>) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 20.dp)
    ) {
        SectionTitle("Partnerships")
        Card(
            colors = CardDefaults.cardColors(containerColor = Color(0xFF121212)),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                partnerships.forEachIndexed { index, p ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = p.players,
                            color = Color.White,
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = p.runs.substringBefore(" "),
                                color = Color(0xFF4CAF50),
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(Modifier.width(4.dp))
                            Text(
                                text = p.runs.substringAfter(" ", ""),
                                color = Color.Gray,
                                style = MaterialTheme.typography.labelSmall
                            )
                        }
                    }
                    if (index != partnerships.lastIndex) {
                        HorizontalDivider(
                            modifier = Modifier.padding(vertical = 12.dp),
                            color = Color.White.copy(alpha = 0.08f)
                        )
                    }
                }
            }
        }
    }
}


@Composable
fun FallOfWicketsSection(wickets: List<FallOfWicketUi>) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 24.dp)
    ) {
        SectionTitle("Fall of Wickets")
        Card(
            colors = CardDefaults.cardColors(containerColor = Color(0xFF121212)),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                wickets.forEachIndexed { index, wicket ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.Top
                    ) {
                        // Timeline
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Box(
                                modifier = Modifier
                                    .size(10.dp)
                                    .background(Color.Red, CircleShape)
                            )
                            if (index != wickets.lastIndex) {
                                Spacer(
                                    modifier = Modifier
                                        .width(2.dp)
                                        .height(32.dp)
                                        .background(Color.White.copy(alpha = 0.2f))
                                )
                            }
                        }
                        Spacer(Modifier.width(12.dp))
                        Column {
                            Text(
                                text = wicket.score,
                                color = Color.White,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.SemiBold
                            )
                            Text(
                                text = wicket.batsman,
                                color = Color.Gray,
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                }
            }
        }
    }
}


@Composable
private fun TableHeader(
    headers: List<String>,
    highlightIndex: Int? = null
) {
    Row(Modifier.fillMaxWidth()) {
        headers.forEachIndexed { index, text ->
            Text(
                text = text,
                modifier = Modifier.weight(if (index == 0) 3.5f else 1f),
                style = MaterialTheme.typography.labelMedium,
                color = Color.White.copy(
                    alpha = if (index == highlightIndex) 1f else 0.6f
                )
            )
        }
    }
    HorizontalDivider(
        modifier = Modifier.padding(vertical = 8.dp),
        color = Color.White.copy(alpha = 0.15f)
    )
}

@Composable
private fun TableRow(
    cells: List<String>,
    highlightIndex: Int? = null
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
    ) {
        cells.forEachIndexed { index, text ->
            Text(
                text = text,
                modifier = Modifier.weight(if (index == 0) 2f else 1f),
                style = MaterialTheme.typography.bodyMedium,
                color = when (index) {
                    highlightIndex -> Color(0xFF4CAF50) // highlight
                    else -> Color.White
                }
            )
        }
    }
}

@Composable
fun SectionTitle(text: String) {
    Text(
        text = text.uppercase(),
        modifier = Modifier.padding(bottom = 8.dp),
        color = Color.White,
        style = MaterialTheme.typography.labelLarge,
        fontWeight = FontWeight.SemiBold
    )
}


@Composable
private fun InfoLine(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.bodySmall,
        color = Color.White.copy(alpha = 0.85f),
        modifier = Modifier.padding(vertical = 4.dp)
    )
}
