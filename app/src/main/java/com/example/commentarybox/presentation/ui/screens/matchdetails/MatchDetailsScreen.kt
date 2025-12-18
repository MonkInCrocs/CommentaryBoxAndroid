package com.example.commentarybox.presentation.ui.screens.matchdetails

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun MatchDetailsScreen(
    ui: MatchDetailsUiState,
    onBack: () -> Unit,
    onTabSelected: (MatchTab) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        /* ---------- Top Bar ---------- */
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Back",
                tint = Color.White,
                modifier = Modifier.clickable { onBack() }
            )
            Spacer(Modifier.width(12.dp))
            Text(
                text = ui.header.title,
                style = MaterialTheme.typography.titleMedium,
                color = Color.White
            )
        }
        /* ---------- Hero Score Card ---------- */
        ScoreHeroCard(ui.hero)
        /* ---------- Tabs ---------- */
        MatchTabs(
            tabs = ui.tabs,
            selectedTab = ui.selectedTab,
            onTabSelected = onTabSelected
        )
        /* ---------- Content ---------- */
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .background(Color.Black)
        ) {
            when (ui.selectedTab) {
                MatchTab.INFO -> { MatchInfoTab(ui.info) }
                MatchTab.SCORECARD -> { ui.scorecard?.let { ScorecardTab(it) } }
                MatchTab.LIVE -> { ui.live?.let { MatchLiveTab(live = it, isLoading = ui.isLoading) } }
                MatchTab.COMMENTARY -> { CommentaryTab(commentary = ui.commentary) }
            }
        }
    }
}

/* ---------- Hero Card ---------- */

@Composable
private fun ScoreHeroCard(hero: ScoreHeroUi) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(hero.heroColor,
                        Color(0xFF12002B)
                    )
                ),
                shape = MaterialTheme.shapes.extraLarge
            )
            .padding(20.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(42.dp)
                        .background(Color.White.copy(alpha = 0.15f), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = hero.battingTeam.shortName.take(1),
                        color = Color.White,
                        style = MaterialTheme.typography.titleMedium
                    )
                }
                Spacer(Modifier.width(14.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = hero.battingTeam.shortName,
                        color = Color.White,
                        fontSize = 36.sp,
                        style = MaterialTheme.typography.titleLarge
                    )
                    Text(
                        text = hero.inningsText ?: "",
                        color = Color.White.copy(alpha = 0.6f),
                        style = MaterialTheme.typography.bodySmall
                    )
                }
                /* LIVE pill */
                if (hero.isLive) {
                    Box(
                        modifier = Modifier
                            .border(1.dp, Color.White, MaterialTheme.shapes.small)
                            .padding(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Text(
                            text = "LIVE",
                            color = Color.White,
                            style = MaterialTheme.typography.labelMedium
                        )
                    }
                }
            }
            /* ---------- Score ---------- */
            Row(verticalAlignment = Alignment.Bottom) {
                Text(
                    text = hero.score ?: "",
                    color = Color.White,
                    fontSize = 36.sp,
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.labelMedium
                )
                Spacer(Modifier.width(8.dp))
                hero.overs?.let {
                    Text(
                        text = "($it)",
                        color = Color.White.copy(alpha = 0.6f),
                        style = MaterialTheme.typography.titleMedium
                    )
                }
            }
            /* ---------- Status ---------- */
            hero.statusText.takeIf { it.isNotBlank() }?.let {
                Text(
                    text = it,
                    color = Color(0xFF7C7A7A),
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            /* ---------- Rates ---------- */
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text("CRR", color = Color.White.copy(0.6f))
                    Text(
                        hero.runRate ?: "-",
                        color = Color.White,
                        style = MaterialTheme.typography.titleMedium
                    )
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text("REQ", color = Color.White.copy(0.6f))
                    Text(
                        hero.requiredRate ?: "-",
                        color = Color.White,
                        style = MaterialTheme.typography.titleMedium
                    )
                }
            }
        }
    }
}

@Composable
private fun StatItem(label: String, value: String) {
    Column {
        Text(label, color = Color.Gray, style = MaterialTheme.typography.labelSmall)
        Text(value, color = Color.White)
    }
}

/* ---------- Tabs ---------- */

@Composable
fun MatchTabs(
    tabs: List<MatchTab>,
    selectedTab: MatchTab,
    onTabSelected: (MatchTab) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp)
            .background(
                color = Color(0xFF1A1A1A),
                shape = RoundedCornerShape(28.dp)
            )
            .padding(6.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        tabs.forEach { tab ->
            val isSelected = tab == selectedTab
            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(22.dp))
                    .background(
                        if (isSelected) Color(0xFFECECEC)
                        else Color.Transparent
                    )
                    .clickable { onTabSelected(tab) }
                    .padding(vertical = 10.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = tab.name,
                    maxLines = 1,
                    softWrap = false,
                    style = MaterialTheme.typography.labelLarge.copy(
                        fontSize = TextUnit.Unspecified
                    ),
                    color = if (isSelected) Color.Black else Color(0xFFB0B0B0)
                )
            }
        }
    }
}

