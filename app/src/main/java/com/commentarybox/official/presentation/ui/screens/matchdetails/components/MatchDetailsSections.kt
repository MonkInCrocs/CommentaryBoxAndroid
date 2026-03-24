package com.commentarybox.official.presentation.ui.screens.matchdetails.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.commentarybox.official.domain.models.DetailedMatchData
import com.commentarybox.official.presentation.ui.theme.Sansation
import com.commentarybox.official.presentation.ui.theme.AppYellow
import com.commentarybox.official.domain.utils.formatMatchDate
import com.commentarybox.official.domain.utils.formatMatchTime

@Composable
fun MatchScoreHeader(data: DetailedMatchData) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.Black),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Status Row
        Text(
            text = (data.status ?: "Live").uppercase(),
            style = MaterialTheme.typography.bodyLarge.copy(
                fontWeight = FontWeight.Bold,
                fontSize = 13.sp,
                fontFamily = Sansation
            ),
            color = Color(0xFF29B6F6), // Light Blue tint from screenshots
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF29B6F6).copy(alpha = 0.15f))
                .padding(vertical = 8.dp),
            textAlign = androidx.compose.ui.text.style.TextAlign.Center
        )

        // Team 1 Row
        MatchScoreRow(
            teamName = data.team1Code ?: data.team1Name ?: "Team 1",
            runs = data.team1Runs ?: 0,
            wickets = data.team1Wickets ?: 0,
            overs = data.team1Overs
        )

        HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp), color = Color.White.copy(alpha = 0.1f))

        // Team 2 Row
        MatchScoreRow(
            teamName = data.team2Code ?: data.team2Name ?: "Team 2",
            runs = data.team2Runs ?: 0,
            wickets = data.team2Wickets ?: 0,
            overs = data.team2Overs,
            isHighlighted = true
        )
    }
}

@Composable
private fun MatchScoreRow(
    teamName: String,
    runs: Int,
    wickets: Int,
    overs: Double?,
    isHighlighted: Boolean = false
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .then(
                if (isHighlighted) Modifier.background(Color.White.copy(alpha = 0.05f))
                else Modifier
            )
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = teamName,
            style = MaterialTheme.typography.headlineSmall.copy(
                fontSize = 20.sp,
                fontFamily = Sansation,
                fontWeight = FontWeight.Bold
            ),
            color = Color.White
        )
        Column(horizontalAlignment = Alignment.End) {
            Text(
                text = "$runs/$wickets",
                style = MaterialTheme.typography.bodyLarge.copy(
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = Sansation
                ),
                color = Color.White
            )
            overs?.let {
                Text(
                    text = String.format("%.1f ov", it),
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontSize = 12.sp,
                        fontFamily = Sansation
                    ),
                    color = Color.White.copy(alpha = 0.6f)
                )
            }
        }
    }
}

@Composable
fun TeamStatsSection(
    teamName: String,
    teamId: Int,
    data: DetailedMatchData
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        Text(
            text = teamName,
            style = MaterialTheme.typography.headlineMedium.copy(
                fontSize = 28.sp,
                fontFamily = Sansation,
                fontWeight = FontWeight.Bold
            ),
            color = Color.White,
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        val teamBatting = data.batting.filter { it.teamId == teamId }
        val teamBowling = data.bowling.filter { it.teamId == teamId }

        if (teamBatting.isNotEmpty()) {
            BatsmanTableView(batsmen = teamBatting)
        }

        if (teamBowling.isNotEmpty()) {
            BowlerTableView(bowlers = teamBowling)
        }
    }
}

@Composable
fun MatchInfoSection(data: DetailedMatchData) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "INFO",
            style = MaterialTheme.typography.headlineSmall.copy(
                fontSize = 22.sp,
                fontFamily = Sansation,
                fontWeight = FontWeight.Bold
            ),
            color = Color.White,
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        Column(
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .background(Color(0xFF161616), RoundedCornerShape(24.dp))
                .border(1.dp, AppYellow, RoundedCornerShape(24.dp))
                .clip(RoundedCornerShape(24.dp))
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            InfoRow(label = "Match Type", value = data.matchType ?: "N/A")
            InfoRow(label = "Date", value = data.startTime.formatMatchDate())
            InfoRow(label = "Time", value = "${data.startTime.formatMatchTime()} LOCAL")
            InfoRow(label = "Venue", value = data.venue ?: "N/A")
            InfoRow(label = "Status", value = data.status ?: "N/A", isLast = true)
        }
    }
}

@Composable
private fun InfoRow(label: String, value: String, isLast: Boolean = false) {
    Column {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = label,
                modifier = Modifier.width(110.dp),
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontFamily = Sansation
                ),
                color = Color.White.copy(alpha = 0.5f)
            )
            Text(
                text = value,
                modifier = Modifier.weight(1f),
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontWeight = FontWeight.Bold,
                    fontFamily = Sansation,
                    fontSize = 15.sp
                ),
                color = Color.White
            )
        }
        if (!isLast) {
            HorizontalDivider(color = Color.White.copy(alpha = 0.1f))
        }
    }
}
