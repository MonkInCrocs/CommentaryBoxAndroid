package com.example.commentarybox.presentation.ui.screens.matchdetails

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage

@Composable
fun MatchDetailsScreen(
    viewModel: MatchDetailsViewModel,
    onBack: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    when {
        uiState == null || uiState!!.isLoading -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(color = Color.White)
            }
        }

        else -> {
            MatchDetailsContent(
                ui = uiState!!,
                onBack = onBack,
                onTabSelected = viewModel::onTabSelected
            )
        }
    }
}

@Composable
fun MatchDetailsContent(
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

        /* ---------- Hero ---------- */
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
        ) {
            when (ui.selectedTab) {
                MatchTab.INFO -> MatchInfoTab(ui.info)
                MatchTab.SCORECARD -> {
                    if (ui.scorecard == null) {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "Scorecard not available",
                                color = Color.Gray
                            )
                        }
                    } else {
                        ScorecardTab(ui.scorecard)
                    }
                }
                MatchTab.LIVE -> ui.live?.let {
                    MatchLiveTab(live = it, isLoading = ui.isLoading)
                }
                MatchTab.COMMENTARY -> CommentaryTab(ui.commentary)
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
                        .size(48.dp)
                        .background(Color.White.copy(alpha = 0.15f), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    AsyncImage(
                        model = hero.battingTeam.logoKey,
                        contentDescription = "Team Logo",
                        modifier = Modifier.size(24.dp)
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
private fun MatchTabs(
    tabs: List<MatchTab>,
    selectedTab: MatchTab,
    onTabSelected: (MatchTab) -> Unit
) {
    val selectedIndex = tabs.indexOf(selectedTab)
    Box(
        modifier = Modifier
            .padding(12.dp)
            .clip(RoundedCornerShape(28.dp))
            .background(Color(0xFF1C1C1E))
    ) {
        Row(modifier = Modifier.fillMaxWidth()) {

            tabs.forEachIndexed { index, tab ->
                val isSelected = index == selectedIndex

                Box(
                    modifier = Modifier
                        .weight(1f) // 🔑 equal width tabs
                        .height(44.dp)
                        .clip(RoundedCornerShape(24.dp))
                        .background(
                            if (isSelected) Color.White else Color.Transparent
                        )
                        .clickable { onTabSelected(tab) },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = tab.displayName, // see step 2
                        maxLines = 1,
                        softWrap = false,
                        overflow = TextOverflow.Clip,
                        fontSize = if (tab.displayName.length > 9) 12.sp else 14.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = if (isSelected) Color.Black else Color.Gray
                    )
                }
            }
        }
    }
}
