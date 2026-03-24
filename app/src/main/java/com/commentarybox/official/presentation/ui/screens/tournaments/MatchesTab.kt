package com.commentarybox.official.presentation.ui.screens.tournaments

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Place
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.commentarybox.official.R
import com.commentarybox.official.presentation.ui.theme.AppYellow
import com.commentarybox.official.presentation.ui.theme.Sansation
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale

// ─────────────────────────────────────────────
// List wrapper
// ─────────────────────────────────────────────

@Composable
fun MatchesTab(
    matches: List<MatchUiModel>,
    modifier: Modifier = Modifier,
    onMatchClick: (Int) -> Unit = {}
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(top = 16.dp, bottom = 32.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(matches) { match ->
            if (match.status == MatchStatus.UPCOMING) {
                UpcomingMatchCard(match, onClick = { onMatchClick(match.matchId) })
            } else {
                PreviousMatchCard(match, onClick = { onMatchClick(match.matchId) })
            }
        }
    }
}

// ─────────────────────────────────────────────
// Upcoming Match Card
// ─────────────────────────────────────────────

@Composable
fun UpcomingMatchCard(match: MatchUiModel, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, AppYellow, RoundedCornerShape(20.dp))
            .clickable { onClick() },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1C1C1C))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            // ── Row 1: match type + date ──
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                MatchTypeBadge(match.matchType)
                Text(
                    text = formatUpcomingDate(match.dateTime),
                    fontSize = 12.sp,
                    color = Color.White.copy(alpha = 0.6f),
                    fontFamily = Sansation
                )
            }

            Spacer(Modifier.height(20.dp))

            // ── Row 2: team flags + VS ──
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                TeamFlagColumn(team = match.team1, showScore = false)

                VsBadge()

                TeamFlagColumn(team = match.team2, showScore = false)
            }

            Spacer(Modifier.height(20.dp))

            // ── Row 3: Venue ──
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Outlined.Place,
                    contentDescription = null,
                    tint = Color.White.copy(alpha = 0.5f),
                    modifier = Modifier.size(14.dp)
                )
                Spacer(Modifier.width(4.dp))
                Text(
                    text = match.venue,
                    fontSize = 13.sp,
                    color = Color.White.copy(alpha = 0.6f),
                    fontFamily = Sansation
                )
            }
        }
    }
}

// ─────────────────────────────────────────────
// Previous Match Card
// ─────────────────────────────────────────────

@Composable
fun PreviousMatchCard(match: MatchUiModel, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, AppYellow, RoundedCornerShape(20.dp))
            .clickable { onClick() },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1C1C1C))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            // ── Row 1: match type + date ──
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                MatchTypeBadge(match.matchType)
                Text(
                    text = formatPreviousDate(match.dateTime),
                    fontSize = 12.sp,
                    color = Color.White.copy(alpha = 0.6f),
                    fontFamily = Sansation
                )
            }

            Spacer(Modifier.height(16.dp))

            // ── Row 2: team flags + VS + scores ──
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                TeamFlagColumn(team = match.team1, showScore = true)

                VsBadge()

                TeamFlagColumn(team = match.team2, showScore = true)
            }

            Spacer(Modifier.height(16.dp))

            // ── Row 3: result + venue ──
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    if (!match.resultText.isNullOrBlank()) {
                        Text(
                            text = match.resultText,
                            color = Color(0xFF4CAF50), // green
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            fontFamily = Sansation
                        )
                    }
                    Text(
                        text = match.venue,
                        fontSize = 12.sp,
                        color = Color.White.copy(alpha = 0.5f),
                        fontFamily = Sansation
                    )
                }
            }
        }
    }
}

// ─────────────────────────────────────────────
// Shared sub-composables
// ─────────────────────────────────────────────

/** Dark pill badge for the match type label */
@Composable
private fun MatchTypeBadge(type: String) {
    Box(
        modifier = Modifier
            .background(Color.White.copy(alpha = 0.12f), RoundedCornerShape(8.dp))
            .padding(horizontal = 10.dp, vertical = 4.dp)
    ) {
        Text(
            text = type,
            color = Color.White,
            fontSize = 12.sp,
            fontFamily = Sansation,
            fontWeight = FontWeight.SemiBold
        )
    }
}

/** Grey circle VS badge */
@Composable
private fun VsBadge() {
    Box(
        modifier = Modifier
            .size(52.dp)
            .clip(CircleShape)
            .background(Color.White.copy(alpha = 0.07f)),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "VS",
            color = Color.Gray,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = Sansation
        )
    }
}

/**
 * A team column showing flag image, team code, and optional score below.
 */
@Composable
private fun TeamFlagColumn(team: TeamScoreUiModel, showScore: Boolean) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.width(110.dp)
    ) {
        // Flag image — rectangular (4:3 aspect) to match the design
        AsyncImage(
            model = team.logoUrl,
            contentDescription = team.name,
            modifier = Modifier
                .width(110.dp)
                .height(75.dp)
                .clip(RoundedCornerShape(8.dp)),
            contentScale = ContentScale.Crop,
            placeholder = painterResource(id = R.drawable.ic_team_placeholder),
            error = painterResource(id = R.drawable.ic_team_placeholder)
        )

        Spacer(Modifier.height(8.dp))

        // Team code
        Text(
            text = team.teamCode.ifBlank { team.name },
            color = Color.White,
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = Sansation,
            maxLines = 1,
            textAlign = TextAlign.Center
        )

        if (showScore && team.runs != null) {
            Spacer(Modifier.height(4.dp))
            // Score in large italic bold font
            Text(
                text = "${team.runs}/${team.wickets ?: 0}",
                color = Color.White,
                fontSize = 22.sp,
                fontWeight = FontWeight.Black,
                fontStyle = FontStyle.Italic,
                fontFamily = Sansation,
                textAlign = TextAlign.Center
            )
            Text(
                text = "Ov ${team.overs ?: 0.0}",
                color = Color.Gray,
                fontSize = 11.sp,
                fontFamily = Sansation,
                textAlign = TextAlign.Center
            )
        }
    }
}

// ─────────────────────────────────────────────
// Date formatting helpers
// ─────────────────────────────────────────────

/** Formats "2026-03-04T13:30:00+00:00" → "4 Mar 2026 at 7:00 PM" */
private fun formatUpcomingDate(raw: String): String {
    if (raw.isBlank()) return ""
    return try {
        val zdt = ZonedDateTime.parse(raw)
        val date = zdt.format(DateTimeFormatter.ofPattern("d MMM yyyy", Locale.ENGLISH))
        val time = zdt.format(DateTimeFormatter.ofPattern("h:mm a", Locale.ENGLISH))
        "$date at $time"
    } catch (e: Exception) {
        raw.substringBefore("T")
    }
}

/** Formats "2026-03-01T13:30:00+00:00" → "1 Mar 2026" */
private fun formatPreviousDate(raw: String): String {
    if (raw.isBlank()) return ""
    return try {
        val zdt = ZonedDateTime.parse(raw)
        zdt.format(DateTimeFormatter.ofPattern("d MMM yyyy", Locale.ENGLISH))
    } catch (e: Exception) {
        raw.substringBefore("T")
    }
}
