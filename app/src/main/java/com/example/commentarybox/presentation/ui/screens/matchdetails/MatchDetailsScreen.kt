package com.example.commentarybox.presentation.ui.screens.matchdetails

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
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
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 24.dp)
        ) {
            when (ui.selectedTab) {
                MatchTab.INFO -> {
                    item { MatchInfoTab(ui.info) }
                }
                MatchTab.SCORECARD -> {
                    ui.scorecard?.let {
                        item { ScorecardTab(it) }
                    }
                }
                MatchTab.LIVE -> {
                    item {
                        MatchLiveTab(
                            live = ui.live,
                            isLoading = ui.isLoading
                        )
                    }
                }
                MatchTab.COMMENTARY -> {
                    item {
                        CommentaryTab(balls = ui.commentary)
                    }
                }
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
                    color = Color(0xFF4CAF50),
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
private fun MatchTabs(
    tabs: List<MatchTab>,
    selectedTab: MatchTab,
    onTabSelected: (MatchTab) -> Unit
) {
    SecondaryTabRow(
        selectedTabIndex = tabs.indexOf(selectedTab),
        containerColor = Color.Black,
        contentColor = Color.White
    ) {
        tabs.forEach { tab ->
            Tab(
                selected = tab == selectedTab,
                onClick = { onTabSelected(tab) },
                text = {
                    Text(
                        text = tab.name,
                        color = if (tab == selectedTab) Color.White else Color.Gray
                    )
                }
            )
        }
    }
}
