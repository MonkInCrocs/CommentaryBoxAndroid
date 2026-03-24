package com.commentarybox.official.presentation.ui.components.cards

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.commentarybox.official.presentation.ui.screens.home.UpcomingMatchUi
import com.commentarybox.official.presentation.ui.theme.AppYellow
import com.commentarybox.official.presentation.ui.theme.Sansation

@Composable
fun UpcomingMatchCard(
    match: UpcomingMatchUi,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(Color(0xFF161616), RoundedCornerShape(24.dp))
            .border(1.dp, AppYellow, RoundedCornerShape(24.dp))
            .clip(RoundedCornerShape(24.dp))
            .clickable { onClick() }
            .padding(20.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            // Header: Format Badge and Date/Time
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Match Type Badge
                Box(
                    modifier = Modifier
                        .background(Color.White.copy(alpha = 0.08f), RoundedCornerShape(12.dp))
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    Text(
                        text = match.matchType,
                        color = Color.White.copy(alpha = 0.6f),
                        fontFamily = Sansation,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp
                    )
                }

                // Date Time
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Schedule,
                        contentDescription = null,
                        tint = Color.White.copy(alpha = 0.4f),
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text = "${match.matchDate} at ${match.matchTime}",
                        color = Color.White.copy(alpha = 0.7f),
                        fontFamily = Sansation,
                        fontSize = 12.sp
                    )
                }
            }

            // Teams Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Team A
                UpcomingTeamBlock(
                    shortName = match.teamAShortName,
                    logoKey = match.teamALogoKey,
                    alignment = Alignment.Start
                )

                // VS Badge
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .background(Color.White.copy(alpha = 0.06f), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "VS",
                        color = Color.White.copy(alpha = 0.4f),
                        fontFamily = Sansation,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    )
                }

                // Team B
                UpcomingTeamBlock(
                    shortName = match.teamBShortName,
                    logoKey = match.teamBLogoKey,
                    alignment = Alignment.End
                )
            }

            // Footer: Venue
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                contentAlignment = Alignment.Center
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Place,
                        contentDescription = null,
                        tint = Color.White.copy(alpha = 0.4f),
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = match.venueName ?: "",
                        color = Color.White.copy(alpha = 0.6f),
                        fontFamily = Sansation,
                        fontSize = 13.sp
                    )
                }
            }
        }
    }
}

@Composable
private fun UpcomingTeamBlock(
    shortName: String,
    logoKey: String?,
    alignment: Alignment.Horizontal
) {
    Column(
        horizontalAlignment = alignment,
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        AsyncImage(
            model = logoKey,
            contentDescription = "$shortName Flag",
            modifier = Modifier
                .width(72.dp)
                .height(48.dp)
                .clip(RoundedCornerShape(4.dp)),
            contentScale = ContentScale.Crop
        )
        Text(
            text = shortName.uppercase(),
            color = Color.White,
            fontFamily = Sansation,
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp,
            modifier = Modifier.padding(horizontal = 4.dp)
        )
    }
}

