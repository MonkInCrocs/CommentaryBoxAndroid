package com.commentarybox.official.presentation.ui.components.cards

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.commentarybox.official.presentation.ui.screens.home.LiveMatchUi
import com.commentarybox.official.presentation.ui.screens.home.LiveSectionItemType
import com.commentarybox.official.presentation.ui.theme.AppYellow
import com.commentarybox.official.presentation.ui.theme.Sansation

@Composable
fun LiveMatchCard(match: LiveMatchUi, modifier: Modifier = Modifier, onClick: (Int) -> Unit) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(Color(0xFF161616), RoundedCornerShape(24.dp))
            .border(1.dp, AppYellow, RoundedCornerShape(24.dp))
            .clickable { onClick(match.matchId) }
            .padding(vertical = 20.dp, horizontal = 24.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            // Header Row: Red Live Pill and Match Type
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                LiveBadge(
                    text = if (match.sectionType == LiveSectionItemType.LIVE) "1st Innings" else match.statusText
                )
                Text(
                    text = match.matchType,
                    color = Color.White.copy(alpha = 0.6f),
                    fontFamily = Sansation,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 12.sp
                )
            }

            // Body Row: Team A, VS, Team B
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Team A Start
                TeamBlock(
                    teamShort = match.teamAShort,
                    logoKey = match.teamALogoKey,
                    score = match.scoreA,
                    overs = match.oversA,
                    horizontalAlignment = Alignment.Start
                )

                // VS Badge
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .background(Color.White.copy(alpha = 0.1f), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "VS",
                        color = Color.White.copy(alpha = 0.5f),
                        fontFamily = Sansation,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                }

                // Team B End
                TeamBlock(
                    teamShort = match.teamBShort,
                    logoKey = match.teamBLogoKey,
                    score = match.scoreB,
                    overs = match.oversB,
                    horizontalAlignment = Alignment.End
                )
            }

            // Completed Match Footer: Result and Venue
            if (!match.isLive && match.sectionType == LiveSectionItemType.RECENTLY_FINISHED) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Divider
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(1.dp)
                            .background(Color.White.copy(alpha = 0.1f))
                    )

                    // Result Text
                    if (!match.requiredRuns.isNullOrEmpty()) {
                        Text(
                            text = match.requiredRuns,
                            color = Color(0xFF4CAF50), // Green for result
                            fontFamily = Sansation,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp
                        )
                    }

                    // Venue Name
                    if (!match.venueName.isNullOrEmpty()) {
                        Text(
                            text = match.venueName,
                            color = Color.White.copy(alpha = 0.5f),
                            fontFamily = Sansation,
                            fontWeight = FontWeight.Normal,
                            fontSize = 14.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun TeamBlock(
    teamShort: String,
    logoKey: String,
    score: String?,
    overs: String?,
    horizontalAlignment: Alignment.Horizontal
) {
    Column(
        horizontalAlignment = horizontalAlignment,
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // Flag Image
        AsyncImage(
            model = logoKey,
            contentDescription = "$teamShort Flag",
            modifier = Modifier
                .width(64.dp)
                .height(44.dp)
                .clip(RoundedCornerShape(4.dp)),
            contentScale = ContentScale.Crop
        )

        // Team Short Name
        Text(
            text = teamShort.uppercase(),
            color = Color.White,
            fontFamily = Sansation,
            fontWeight = FontWeight.SemiBold,
            fontSize = 16.sp
        )

        // Score
        Text(
            text = score ?: "-/-",
            color = Color.White,
            fontFamily = Sansation,
            fontWeight = FontWeight.Black,
            fontStyle = FontStyle.Italic,
            fontSize = 24.sp
        )

        // Overs
        Text(
            text = "Ov ${overs ?: "0.0"}",
            color = Color.White.copy(alpha = 0.7f),
            fontFamily = Sansation,
            fontStyle = FontStyle.Italic,
            fontSize = 12.sp
        )
    }
}

@Composable
fun LiveBadge(text: String, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .background(
                color = Color(0xFFE53935), // UI Red Color
                shape = RoundedCornerShape(16.dp)
            )
            .padding(horizontal = 12.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(6.dp)
                .background(Color.White, CircleShape)
        )
        Spacer(Modifier.width(6.dp))
        Text(
            text = text,
            color = Color.White,
            fontFamily = Sansation,
            fontWeight = FontWeight.SemiBold,
            fontSize = 12.sp
        )
    }
}
