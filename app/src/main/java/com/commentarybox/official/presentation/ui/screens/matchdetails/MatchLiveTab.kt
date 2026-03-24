package com.commentarybox.official.presentation.ui.screens.matchdetails

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/* -------------------- ENTRY POINT -------------------- */

@Composable
fun MatchLiveTab(
    live: LiveMatchTabUi?,
    isLoading: Boolean
) {
    if (isLoading) {
        LiveTabShimmer()
        return
    }
    live ?: return
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        ThisOverPill(live.thisOver)
        BattingCard(
            striker = live.striker,
            nonStriker = live.nonStriker
        )
        BowlingCard(live.bowler)
        WinProbabilityCard(live.winProbability)
    }
}

/* -------------------- BATTING -------------------- */

@Composable
private fun BattingCard(
    striker: BatterUi,
    nonStriker: BatterUi
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1C1C1E)),
        shape = MaterialTheme.shapes.extraLarge,
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Batting",
                style = MaterialTheme.typography.labelLarge,
                color = Color.Gray
            )
            Spacer(Modifier.height(12.dp))
            BatterRow(striker, "STRIKER")
            Spacer(Modifier.height(8.dp))
            BatterRow(nonStriker, "NON-STRIKER")
        }
    }
}

@Composable
private fun BatterRow(
    batter: BatterUi,
    role: String
) {
    val highlightAlpha by animateFloatAsState(
        targetValue = if (batter.isOnStrike) 0.12f else 0f,
        label = "strikeHighlight"
    )
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Color.White.copy(alpha = highlightAlpha),
                shape = MaterialTheme.shapes.medium
            )
            .padding(horizontal = 10.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (batter.isOnStrike) {
            Box(
                modifier = Modifier
                    .size(6.dp)
                    .background(Color(0xFFFFC107), CircleShape)
            )
            Spacer(Modifier.width(6.dp))
        }
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = batter.name,
                color = Color.White,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = role,
                color = Color.Gray,
                style = MaterialTheme.typography.bodySmall
            )
        }
        Text(
            text = "${batter.runs} (${batter.balls})",
            color = Color.White,
            fontWeight = FontWeight.Medium
        )
    }
}

/* -------------------- BOWLING -------------------- */

@Composable
private fun BowlingCard(
    bowler: BowlerUi
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1C1C1E)),
        shape = MaterialTheme.shapes.extraLarge,
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Current Bowler",
                style = MaterialTheme.typography.labelLarge,
                color = Color.Gray
            )
            Spacer(Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = bowler.name,
                    color = Color.White,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = "${bowler.overs} • ${bowler.runs}/${bowler.wickets}",
                    color = Color.White
                )
            }
            Spacer(Modifier.height(6.dp))
            Text(
                text = "Economy ${bowler.economy}",
                color = Color.Gray,
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}


/* -------------------- WIN PROBABILITY -------------------- */

@Composable
private fun WinProbabilityCard(
    probability: WinProbabilityUi
) {
    val teamAAnim by animateFloatAsState(
        targetValue = probability.teamA / 100f,
        label = "teamAProb"
    )
    val drawAnim by animateFloatAsState(
        targetValue = probability.draw / 100f,
        label = "drawProb"
    )
    Card(
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1C1C1E)),
        shape = MaterialTheme.shapes.extraLarge
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Win Probability",
                color = Color.White,
                style = MaterialTheme.typography.labelLarge
            )
            Spacer(Modifier.height(10.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(14.dp)
                    .background(
                        brush = Brush.horizontalGradient(
                            0f to Color(0xFFFFC107),
                            teamAAnim to Color(0xFFFFC107),
                            teamAAnim to Color(0xFF9E9E9E),
                            (teamAAnim + drawAnim) to Color(0xFF9E9E9E),
                            (teamAAnim + drawAnim) to Color(0xFF2962FF),
                            1f to Color(0xFF2962FF)
                        ),
                        shape = MaterialTheme.shapes.small
                    )
            )
            Spacer(Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                ProbabilityLabel("Team A", probability.teamA, Color(0xFFFFC107))
                ProbabilityLabel("Draw", probability.draw, Color.Gray)
                ProbabilityLabel("Team B", probability.teamB, Color(0xFF2962FF))
            }
        }
    }
}


@Composable
fun ThisOverPill(over: ThisOverUi) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        over.balls.forEach {
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .background(
                        color = Color(0xFF2A2A2C),
                        shape = CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                if (it != null) {
                    Text(
                        text = it,
                        color = Color.White,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }
}

@Composable
fun LiveTabShimmer() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        repeat(3) {
            ShimmerCard(height = 90.dp)
        }
    }
}

@Composable
private fun ShimmerCard(height: Dp) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(height)
            .background(
                color = Color.DarkGray.copy(alpha = 0.3f),
                shape = MaterialTheme.shapes.large
            )
    )
}

@Composable
private fun ProbabilityLabel(
    label: String,
    value: Int,
    color: Color
) {
    Text(
        text = "$label $value%",
        color = color,
        style = MaterialTheme.typography.bodySmall
    )
}
