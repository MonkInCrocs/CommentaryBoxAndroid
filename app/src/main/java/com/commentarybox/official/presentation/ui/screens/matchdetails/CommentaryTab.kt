package com.commentarybox.official.presentation.ui.screens.matchdetails

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CommentaryTab(
    commentary: List<CommentaryBallUi>,
    modifier: Modifier = Modifier
) {
    val groupedByOver = commentary.groupBy { it.over.substringBefore('.') }
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Black),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        groupedByOver.forEach { (over, balls) ->
            items(balls) { ball ->
                CommentaryBallCard(ball)
            }
            // After last ball → show over summary
            val summary = balls.firstNotNullOfOrNull { it.overSummary }
            if (summary != null) {
                item { OverSummaryCard(over = over, summary = summary) }
            }
        }
    }
}

@Composable
private fun OverSummaryCard(
    over: String,
    summary: OverSummaryUi
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF0F1419)
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            /* ---------- HEADER ---------- */
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "OVER $over",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.labelLarge
                )
                Text(
                    text = summary.ballsSummary.joinToString(" • "),
                    color = Color.White.copy(alpha = 0.9f),
                    style = MaterialTheme.typography.labelLarge
                )
            }
            HorizontalDivider(
                color = Color.White.copy(alpha = 0.15f),
                thickness = 1.dp
            )
            /* ---------- SCORE ---------- */
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Bottom,
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    text = summary.teamShortName,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.titleLarge
                )
                Spacer(Modifier.width(10.dp))
                Text(
                    text = summary.score,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.titleLarge
                )
            }
            /* ---------- BATTERS ---------- */
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = "${summary.striker}*",
                        color = Color.White,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = summary.nonStriker,
                        color = Color.White.copy(alpha = 0.85f)
                    )
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = summary.strikerScore,
                        color = Color.White,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = summary.nonStrikerScore,
                        color = Color.White.copy(alpha = 0.85f)
                    )
                }
            }
            /* ---------- BOWLER ---------- */
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = summary.bowler.uppercase(),
                    color = Color.White.copy(alpha = 0.85f),
                    fontWeight = FontWeight.Medium
                )
                Text(
                    text = summary.bowlerFigures,
                    color = Color.White.copy(alpha = 0.85f),
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}


@Composable
private fun CommentaryBallCard(ball: CommentaryBallUi) {
    val badgeColor = when (ball.type) {
        CommentaryType.ONE -> Color(0xFF4FC3F7)
        CommentaryType.TWO -> Color(0xFF29B6F6)
        CommentaryType.THREE -> Color(0xFF26A69A)
        CommentaryType.FOUR -> Color(0xFF2979FF)
        CommentaryType.SIX -> Color(0xFFAA00FF)
        CommentaryType.WICKET -> Color(0xFFFF5252)
        CommentaryType.WIDE -> Color(0xFFFF9800)
        CommentaryType.NO_BALL -> Color(0xFFFFC107)
        CommentaryType.BYE, CommentaryType.LEG_BYE -> Color(0xFFFFEB3B)
        CommentaryType.CENTURY -> Color(0xFF00E676)
        CommentaryType.FIFTY -> Color(0xFFFFD700)
        else -> Color(0xFF9E9E9E)
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF151A20))
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.Top
        ) {
            // Outcome badge
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .background(badgeColor, RoundedCornerShape(10.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = ball.type.shortLabel,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(Modifier.width(12.dp))
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                // Header line
                Column(
                    verticalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    Text(
                        text = "${ball.over} – ${ball.bowler} to ${ball.striker}",
                        color = Color.White,
                        fontWeight = FontWeight.SemiBold,
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Text(
                        text = ball.timeAgo ?: "",
                        color = Color.White.copy(alpha = 0.5f),
                        style = MaterialTheme.typography.labelSmall
                    )
                }
                // Commentary text
                if (ball.text.isNotBlank()) {
                    Text(
                        text = ball.text,
                        color = Color.White.copy(alpha = 0.75f),
                        style = MaterialTheme.typography.bodySmall,
                        lineHeight = 18.sp
                    )
                }
            }
        }
    }
}

/* ---------- Helpers ---------- */

private val CommentaryType.shortLabel: String
    get() = when (this) {
        CommentaryType.ONE -> "1"
        CommentaryType.TWO -> "2"
        CommentaryType.THREE -> "3"
        CommentaryType.FOUR -> "4"
        CommentaryType.SIX -> "6"
        CommentaryType.WICKET -> "W"
        CommentaryType.WIDE -> "Wd"
        CommentaryType.NO_BALL -> "Nb"
        CommentaryType.BYE -> "B"
        CommentaryType.LEG_BYE -> "LB"
        else -> "•"
    }
