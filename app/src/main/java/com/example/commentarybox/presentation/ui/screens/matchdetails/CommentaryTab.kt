package com.example.commentarybox.presentation.ui.screens.matchdetails

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun CommentaryTab(
    commentary: List<CommentaryBallUi>,
    modifier: Modifier = Modifier
) {
    // Group balls by over number ("45" from "45.3")
    val grouped = commentary.groupBy { it.over.substringBefore('.') }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Black),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        grouped.forEach { (over, balls) ->
            item {
                OverHeader(over = over)
            }

            items(balls) { ball ->
                CommentaryCard(ball)
            }
        }
    }
}

@Composable
private fun OverHeader(over: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "${over}TH OVER",
            style = MaterialTheme.typography.labelLarge,
            color = Color.White.copy(alpha = 0.8f)
        )
    }
}

@Composable
private fun CommentaryCard(ball: CommentaryBallUi) {
    val badgeColor = when (ball.type) {
        CommentaryType.FOUR -> Color(0xFF2E7D32)
        CommentaryType.SIX -> Color(0xFF1565C0)
        CommentaryType.WICKET -> Color(0xFFC62828)
        CommentaryType.WIDE -> Color(0xFF4C8BF5)
        CommentaryType.NO_BALL -> Color(0xFFFF8A00)
        CommentaryType.BYE -> Color(0xFF00B8A9)
        CommentaryType.LEG_BYE -> Color(0xFF9C6BFF)
        CommentaryType.FIFTY -> Color(0xFF6A1B9A)
        CommentaryType.CENTURY -> Color(0xFFF9A825)
        else -> Color.DarkGray
    }
    Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF151A20)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.Top
        ) {
            // Ball badge
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .background(badgeColor, RoundedCornerShape(8.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = ball.type.shortLabel,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(Modifier.width(12.dp))

            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "${ball.over}  ${ball.summary}",
                    color = Color.White,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.SemiBold
                )

                ball.text.takeIf { it.isNotBlank() }?.let {
                    Text(
                        text = it,
                        color = Color.White.copy(alpha = 0.75f),
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }
    }
}

/* ---------- Helpers ---------- */

private val CommentaryType.shortLabel: String
    get() = when (this) {
        CommentaryType.FOUR -> "4"
        CommentaryType.SIX -> "6"
        CommentaryType.WICKET -> "W"
        CommentaryType.WIDE -> "Wd"
        CommentaryType.FIFTY -> "50"
        else -> "•"
    }

