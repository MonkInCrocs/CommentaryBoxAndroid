package com.commentarybox.official.presentation.ui.screens.challenges.history

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.commentarybox.official.presentation.ui.theme.CommentaryBoxTheme
import com.commentarybox.official.presentation.ui.theme.SelectionPurple

@Composable
fun ChallengeHistoryScreen(
    viewModel: ChallengeHistoryViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit,
    onChallengeClick: (String) -> Unit = {}
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    ChallengeHistoryScreenContent(
        uiState = uiState,
        onNavigateBack = onNavigateBack,
        onTabSelected = viewModel::selectTab,
        onChallengeClick = onChallengeClick
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChallengeHistoryScreenContent(
    uiState: ChallengeHistoryUiState,
    onNavigateBack: () -> Unit,
    onTabSelected: (HistoryTab) -> Unit,
    onChallengeClick: (String) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "📊",
                            style = MaterialTheme.typography.titleLarge
                        )
                        Text(
                            "CHALLENGE HISTORY",
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontWeight = FontWeight.Bold
                            )
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background,
                    titleContentColor = MaterialTheme.colorScheme.onBackground
                )
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(paddingValues)
                .padding(horizontal = 16.dp)
        ) {
            item { Spacer(modifier = Modifier.height(16.dp)) }

            // Stats Overview Card
            item {
                StatsOverviewCard(
                    totalChallenges = uiState.totalChallengesCompleted,
                    currentStreak = uiState.currentStreak,
                    averageScore = uiState.averageScore,
                    longestStreak = uiState.longestStreak
                )
            }

            item { Spacer(modifier = Modifier.height(24.dp)) }

            // Tab Row
            item {
                HistoryTabRow(
                    selectedTab = uiState.selectedTab,
                    onTabSelected = onTabSelected
                )
            }

            item { Spacer(modifier = Modifier.height(16.dp)) }

            // Challenges List
            if (uiState.challenges.isEmpty()) {
                item {
                    EmptyStateCard(selectedTab = uiState.selectedTab)
                }
            } else {
                items(uiState.challenges) { challenge ->
                    ChallengeHistoryCard(
                        challenge = challenge,
                        onClick = { onChallengeClick(challenge.id) },
                        modifier = Modifier.padding(vertical = 6.dp)
                    )
                }
            }

            item { Spacer(modifier = Modifier.height(80.dp)) }
        }
    }
}

@Composable
fun StatsOverviewCard(
    totalChallenges: Int,
    currentStreak: Int,
    averageScore: Int,
    longestStreak: Int,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            Text(
                text = "Your Stats",
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold
                ),
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                StatsItem(
                    icon = "✅",
                    value = totalChallenges.toString(),
                    label = "Completed"
                )
                VerticalDivider(
                    modifier = Modifier
                        .width(1.dp)
                        .height(60.dp),
                    color = MaterialTheme.colorScheme.outlineVariant
                )
                StatsItem(
                    icon = "🔥",
                    value = currentStreak.toString(),
                    label = "Current Streak"
                )
                VerticalDivider(
                    modifier = Modifier
                        .width(1.dp)
                        .height(60.dp),
                    color = MaterialTheme.colorScheme.outlineVariant
                )
                StatsItem(
                    icon = "⭐",
                    value = "$averageScore%",
                    label = "Avg Score"
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Longest Streak",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = "🏆",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        text = "$longestStreak days",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold
                        ),
                        color = SelectionPurple
                    )
                }
            }
        }
    }
}

@Composable
fun StatsItem(
    icon: String,
    value: String,
    label: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = icon,
            style = MaterialTheme.typography.titleLarge
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = value,
            style = MaterialTheme.typography.titleLarge.copy(
                fontWeight = FontWeight.Bold
            ),
            color = SelectionPurple
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
fun HistoryTabRow(
    selectedTab: HistoryTab,
    onTabSelected: (HistoryTab) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        HistoryTab.entries.forEach { tab ->
            HistoryTabItem(
                tab = tab,
                isSelected = tab == selectedTab,
                onClick = { onTabSelected(tab) },
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
fun HistoryTabItem(
    tab: HistoryTab,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .height(40.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(
                if (isSelected) SelectionPurple
                else MaterialTheme.colorScheme.surface
            )
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = tab.displayName,
            style = MaterialTheme.typography.bodyMedium.copy(
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
            ),
            color = if (isSelected) Color.White
            else MaterialTheme.colorScheme.onSurface
        )
    }
}

@Composable
fun ChallengeHistoryCard(
    challenge: ChallengeHistoryItem,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Type Icon
            Box(
                modifier = Modifier
                    .size(50.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(
                        if (challenge.type == ChallengeType.DAILY) {
                            SelectionPurple.copy(alpha = 0.15f)
                        } else {
                            MaterialTheme.colorScheme.surfaceVariant
                        }
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = if (challenge.type == ChallengeType.DAILY) "📅" else "🎯",
                    style = MaterialTheme.typography.titleLarge
                )
            }

            // Challenge Info
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = challenge.title,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold
                    ),
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = challenge.dateText,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                if (challenge.type == ChallengeType.MINI) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "${challenge.correctAnswers}/${challenge.totalQuestions} correct",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Score/Result Badge
            Surface(
                color = when {
                    challenge.scorePercentage >= 70 -> Color(0xFF4CAF50).copy(alpha = 0.15f)
                    challenge.scorePercentage >= 50 -> Color(0xFFFFA726).copy(alpha = 0.15f)
                    else -> Color(0xFFF44336).copy(alpha = 0.15f)
                },
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    text = if (challenge.type == ChallengeType.DAILY) {
                        if (challenge.scorePercentage == 100) "✓" else "✗"
                    } else {
                        "${challenge.scorePercentage}%"
                    },
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold
                    ),
                    color = when {
                        challenge.scorePercentage >= 70 -> Color(0xFF4CAF50)
                        challenge.scorePercentage >= 50 -> Color(0xFFFFA726)
                        else -> Color(0xFFF44336)
                    },
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                )
            }
        }
    }
}

@Composable
fun EmptyStateCard(
    selectedTab: HistoryTab,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "📭",
                style = MaterialTheme.typography.displayLarge
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "No challenges yet",
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold
                ),
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = when (selectedTab) {
                    HistoryTab.ALL -> "Start playing challenges to see your history here"
                    HistoryTab.MINI -> "Complete mini challenges to see them here"
                    HistoryTab.DAILY -> "Complete daily challenges to see them here"
                },
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )
        }
    }
}

enum class HistoryTab(val displayName: String) {
    ALL("All"),
    MINI("Mini"),
    DAILY("Daily")
}

enum class ChallengeType {
    MINI,
    DAILY
}

@Preview(
    name = "Challenge History Screen – Dark",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun ChallengeHistoryScreenPreview() {
    val previewState = ChallengeHistoryUiState(
        selectedTab = HistoryTab.ALL,
        challenges = ChallengeHistoryDummyData.challenges,
        totalChallengesCompleted = 45,
        currentStreak = 7,
        averageScore = 78,
        longestStreak = 15
    )

    CommentaryBoxTheme {
        ChallengeHistoryScreenContent(
            uiState = previewState,
            onNavigateBack = {},
            onTabSelected = {},
            onChallengeClick = {}
        )
    }
}