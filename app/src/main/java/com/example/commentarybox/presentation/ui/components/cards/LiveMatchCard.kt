package com.example.commentarybox.presentation.ui.components.cards

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.commentarybox.presentation.ui.screens.home.LiveMatchUi
import com.example.commentarybox.presentation.ui.screens.home.LiveSectionItemType

@Composable
fun LiveMatchCard(match: LiveMatchUi, modifier: Modifier = Modifier, onClick: (Int) -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                brush = matchCardGradient(
                    leftColor = match.teamAColor,
                    rightColor = match.teamBColor
                ),
                shape = RoundedCornerShape(24.dp)
            )
            .padding(20.dp)
            .clickable{ onClick(match.matchId) }
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                if (match.sectionType == LiveSectionItemType.LIVE) {
                    LiveBadge()
                } else{
                    CompletedBadge()
                }
                Spacer(Modifier.width(8.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    TeamLiveBadge(match.teamAShort)
                    Spacer(Modifier.width(6.dp))
                    Text(
                        "VS",
                        style = MaterialTheme.typography.labelMedium,
                        color = Color.White.copy(alpha = 0.7f)
                    )
                    Spacer(Modifier.width(6.dp))
                    TeamLiveBadge(match.teamBShort)
                }

            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                TeamScoreBlock(
                    team = match.teamAName,
                    score = match.scoreA,
                    overs = match.oversA
                )
                TeamScoreBlock(
                    team = match.teamBName,
                    score = match.scoreB,
                    overs = match.oversB,
                    alignEnd = true
                )
            }
            if(!match.statusNote.isNullOrBlank()) {
                StatusPill(
                    match.statusNote,
                    Modifier.align(Alignment.CenterHorizontally)
                )
            } else if (!match.requiredRuns.isNullOrBlank()) {
                StatusPill(
                    match.requiredRuns,
                    Modifier.align(Alignment.CenterHorizontally)
                )
            }
            /* Footer */
            Text(
                "Striker: ${match.striker}  •  Bowler: ${match.bowler}",
                style = MaterialTheme.typography.bodySmall,
                color = Color.Gray
            )
        }
    }
}

@Composable
fun LiveBadge(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .background(
                color = Color.Red,
                shape = RoundedCornerShape(12.dp)
            )
            .padding(horizontal = 10.dp, vertical = 4.dp)
    ) {
        Text(
            text = "LIVE",
            color = Color.White,
            style = MaterialTheme.typography.labelMedium
        )
    }
}

@Composable
fun CompletedBadge(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .background(
                color = Color(0xFF2E7D32), // Dark Green
                shape = RoundedCornerShape(12.dp)
            )
            .padding(horizontal = 10.dp, vertical = 4.dp)
    ) {
        Text(
            text = "COMPLETED",
            color = Color.White,
            style = MaterialTheme.typography.labelMedium
        )
    }
}

@Composable
fun TeamScoreBlock(
    team: String,
    score: String?,
    overs: String?,
    alignEnd: Boolean = false
) {
    Column(horizontalAlignment = if (alignEnd) Alignment.End else Alignment.Start) {
        Text(team, color = Color.White, style = MaterialTheme.typography.labelMedium)
        Text(
            score ?: "--",
            style = MaterialTheme.typography.headlineSmall,
            color = Color.White,
            fontWeight = FontWeight.Bold
        )
        Text(
            "${overs ?: ""} ov",
            style = MaterialTheme.typography.bodySmall,
            color = Color.White
        )
    }
}

@Composable
fun TeamLiveBadge(shortName: String) {
    Box(
        modifier = Modifier
            .background(
                Color.White.copy(alpha = 0.12f),
                RoundedCornerShape(8.dp)
            )
            .padding(horizontal = 10.dp, vertical = 4.dp)
    ) {
        Text(
            text = shortName,
            style = MaterialTheme.typography.labelLarge,
            color = Color.White
        )
    }
}

@Composable
fun StatusPill(
    text: String,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .background(
                color = Color.Black.copy(alpha = 0.35f),
                shape = RoundedCornerShape(20.dp)
            )
            .padding(horizontal = 14.dp, vertical = 6.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelMedium,
            color = Color.White
        )
    }
}

fun matchCardGradient(
    leftColor: Color,
    rightColor: Color
): Brush = Brush.horizontalGradient(
    colorStops = arrayOf(
        0.0f to leftColor.copy(alpha = 0.85f),
        0.45f to Color(0xFF0E0E0E),
        0.55f to Color(0xFF0E0E0E),
        1.0f to rightColor.copy(alpha = 0.85f)
    )
)
