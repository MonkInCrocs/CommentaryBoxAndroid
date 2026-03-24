package com.commentarybox.official.presentation.ui.components.cards

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.commentarybox.official.domain.models.PreviousMatch

@Composable
fun PreviousMatchCard(
    match: PreviousMatch,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF1E3A5F)
        ),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        // Main horizontal row containing both teams and VS
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,  // Equal spacing
            verticalAlignment = Alignment.CenterVertically
        ) {
 
            // ============== TEAM 1 ==============
            TeamScoreColumn(
                logo = match.team1?.imagePath ?: "",
                shortName = match.team1?.teamCode ?: "TBD",
                score = match.team1Runs?.toString(),
                overs = match.team1Overs?.toString(),
                modifier = Modifier.weight(1f)
            )
 
            // ============== VS TEXT ==============
            Text(
                text = "VS",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF90A4AE),  // Gray color
                fontSize = 16.sp,
                modifier = Modifier.padding(horizontal = 12.dp)
            )
 
            // ============== TEAM 2 ==============
            TeamScoreColumn(
                logo = match.team2?.imagePath ?: "",
                shortName = match.team2?.teamCode ?: "TBD",
                score = match.team2Runs?.toString(),
                overs = match.team2Overs?.toString(),
                modifier = Modifier.weight(1f)
            )
        }
    }
}

/**
 * Team Column Component
 *
 * Vertical layout showing:
 * - Team logo (circular)
 * - Team short name
 * - Score with overs
 */
@Composable
private fun TeamScoreColumn(
    logo: String,
    shortName: String,
    score: String?,
    overs: String?,
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,  // Center everything
        modifier = modifier
    ) {
        // Team Logo
        AsyncImage(
            model = logo,
            contentDescription = shortName,
            modifier = Modifier
                .size(50.dp)  // Logo size
                .clip(CircleShape)
                .background(Color(0xFF2C5F8D)),
            contentScale = ContentScale.Fit
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Team Short Name
        Text(
            text = shortName,
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            fontSize = 14.sp,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(4.dp))

        // Score
        Text(
            text = score ?: "-",
            style = MaterialTheme.typography.bodyMedium,
            color = Color(0xFFB0BEC5),  // Light gray
            fontSize = 13.sp,
            textAlign = TextAlign.Center
        )

        // Overs (if available)
        if (overs != null) {
            Text(
                text = "($overs)",
                style = MaterialTheme.typography.bodySmall,
                color = Color(0xFF90A4AE),  // Darker gray
                fontSize = 11.sp,
                textAlign = TextAlign.Center
            )
        }
    }
}