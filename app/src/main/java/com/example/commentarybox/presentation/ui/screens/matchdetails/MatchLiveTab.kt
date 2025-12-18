package com.example.commentarybox.presentation.ui.screens.matchdetails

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
    live: LiveMatchUi?,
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
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        ThisOverPill(live.thisOver)
        BattingCard(
            striker = live.striker,
            nonStriker = live.nonStriker
        )
        BowlingCard(
            bowler = live.bowler
        )
        WinProbabilityCard(
            probability = live.winProbability
        )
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
        shape = MaterialTheme.shapes.large
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            Text(
                text = "Batsmen",
                style = MaterialTheme.typography.labelLarge,
                color = Color.Gray
            )
            Spacer(Modifier.height(12.dp))
            BatterRow(striker)
            Spacer(Modifier.height(8.dp))
            BatterRow(nonStriker)
        }
    }
}

@Composable
private fun BatterRow(batter: BatterUi) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                if (batter.isOnStrike)
                    Color.White.copy(alpha = 0.08f)
                else Color.Transparent,
                shape = MaterialTheme.shapes.small
            )
            .padding(horizontal = 8.dp, vertical = 6.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = batter.name,
            color = Color.White,
            fontWeight = if (batter.isOnStrike)
                FontWeight.SemiBold
            else FontWeight.Normal
        )

        Text(
            text = "${batter.runs} (${batter.balls})",
            color = Color.White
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
        shape = MaterialTheme.shapes.large
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            Text(
                text = "Bowler",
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
                    text = "${bowler.overs}  ${bowler.runs}/${bowler.wickets}",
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
        shape = MaterialTheme.shapes.large
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Live Win Probability",
                color = Color.White,
                style = MaterialTheme.typography.labelLarge
            )
            Spacer(Modifier.height(12.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(12.dp)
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
                Text(
                    text = it,
                    color = Color.White,
                    fontWeight = FontWeight.Medium
                )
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
