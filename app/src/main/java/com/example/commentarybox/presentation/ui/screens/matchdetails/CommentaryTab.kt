package com.example.commentarybox.presentation.ui.screens.matchdetails

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun CommentaryTab(
    balls: List<CommentaryBallUi>
) {
    val grouped = balls.groupBy { it.over.substringBefore(".") }
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        grouped.forEach { (over, deliveries) ->
            Text(
                text = "Over $over",
                style = MaterialTheme.typography.labelLarge,
                color = Color.White,
                modifier = Modifier.padding(vertical = 8.dp)
            )
            deliveries.forEach { ball ->
                CommentaryBallItem(ball)
            }
        }
    }
}


@Composable
private fun CommentaryItem(ball: CommentaryBallUi) {
    val highlightColor = commentaryColor(ball.type)

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top
    ) {

        /* Over */
        Text(
            text = ball.over,
            style = MaterialTheme.typography.labelMedium,
            color = Color.White.copy(alpha = 0.6f),
            modifier = Modifier.width(48.dp)
        )

        Spacer(Modifier.width(8.dp))

        /* Commentary Bubble */
        Column(
            modifier = Modifier
                .weight(1f)
                .background(
                    highlightColor.copy(alpha = 0.15f),
                    shape = MaterialTheme.shapes.medium
                )
                .padding(10.dp)
        ) {
            Text(
                text = ball.text,
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White
            )
        }
    }
}

@Composable
private fun OverHeader(over: String) {
    Text(
        text = "$over Over",
        style = MaterialTheme.typography.labelLarge,
        color = Color.White.copy(alpha = 0.9f),
        modifier = Modifier.padding(vertical = 4.dp)
    )
}

@Composable
private fun CommentaryBallItem(ball: CommentaryBallUi) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = Color.Black.copy(alpha = 0.35f),
                shape = MaterialTheme.shapes.medium
            )
            .padding(12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        /* Ball Number */
        Text(
            text = ball.over.substringAfter("."),
            style = MaterialTheme.typography.labelMedium,
            color = Color.Gray
        )

        /* Commentary Text */
        Text(
            text = ball.text,
            style = MaterialTheme.typography.bodyMedium,
            color = commentaryColor(ball.type),
            modifier = Modifier.weight(1f)
        )
    }
}


private fun commentaryColor(type: CommentaryType): Color {
    return when (type) {
        CommentaryType.SIX -> Color(0xFF2F80FF)
        CommentaryType.FOUR -> Color(0xFF27AE60)
        CommentaryType.WICKET -> Color(0xFFEB5757)

        /* Extras */
        CommentaryType.WIDE,
        CommentaryType.NO_BALL,
        CommentaryType.BYE,
        CommentaryType.LEG_BYE -> Color(0xFFF2C94C)

        /* Milestones */
        CommentaryType.FIFTY -> Color(0xFF9B51E0)
        CommentaryType.CENTURY -> Color(0xFFFF8C00)

        CommentaryType.NORMAL -> Color.White
    }
}
