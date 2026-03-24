package com.commentarybox.official.presentation.ui.screens.insight.matchbasic

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.commentarybox.official.presentation.ui.screens.insight.MatchBasicDisplay
import com.commentarybox.official.presentation.ui.screens.insight.InsightDummyData
import com.commentarybox.official.presentation.ui.theme.CommentaryBoxTheme
import com.commentarybox.official.presentation.ui.theme.SelectionPurple

@Composable
fun MatchBasicDetailScreen(
    matchBasic: MatchBasicDisplay,
    onNavigateBack: () -> Unit
) {
    MatchBasicDetailScreenContent(
        matchBasic = matchBasic,
        onNavigateBack = onNavigateBack
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MatchBasicDetailScreenContent(
    matchBasic: MatchBasicDisplay,
    onNavigateBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        matchBasic.formatName,
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.Bold
                        )
                    )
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

            // Description Card
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = matchBasic.description,
                            style = MaterialTheme.typography.headlineMedium.copy(
                                fontWeight = FontWeight.Bold
                            ),
                            color = SelectionPurple
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "A comprehensive overview of ${matchBasic.formatName} cricket format",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(24.dp)) }

            // Quick Facts Section
            item {
                SectionHeader("Quick Facts")
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }

            items(matchBasic.points) { point ->
                QuickFactItem(fact = point)
            }

            item { Spacer(modifier = Modifier.height(24.dp)) }

            // Key Rules Section
            item {
                SectionHeader("Key Rules")
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }

            item {
                RulesCard(formatName = matchBasic.formatName)
            }

            item { Spacer(modifier = Modifier.height(80.dp)) }
        }
    }
}

@Composable
fun SectionHeader(
    title: String,
    modifier: Modifier = Modifier
) {
    Text(
        text = title,
        style = MaterialTheme.typography.headlineMedium.copy(
            fontWeight = FontWeight.Bold
        ),
        color = MaterialTheme.colorScheme.onBackground,
        modifier = modifier
    )
}

@Composable
fun QuickFactItem(
    fact: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        ),
        shape = RoundedCornerShape(8.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "✓",
                style = MaterialTheme.typography.titleLarge,
                color = SelectionPurple,
                modifier = Modifier.padding(end = 12.dp)
            )

            Text(
                text = fact,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
fun RulesCard(
    formatName: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            val rules = when {
                formatName.contains("T20", ignoreCase = true) -> listOf(
                    "Each team plays a single innings",
                    "Maximum 20 overs per innings",
                    "Power play: First 6 overs with fielding restrictions",
                    "Strategic timeout allowed",
                    "Super over in case of tie"
                )
                formatName.contains("ODI", ignoreCase = true) -> listOf(
                    "Each team plays a single innings",
                    "Maximum 50 overs per innings",
                    "Two power plays: First 10 overs mandatory",
                    "Death overs: Last 10 overs crucial",
                    "Duckworth-Lewis for rain interruptions"
                )
                else -> listOf(
                    "Each team plays two innings",
                    "No over limit",
                    "Match duration: Up to 5 days",
                    "Minimum 90 overs per day",
                    "Follow-on possible if 200 runs behind"
                )
            }

            rules.forEach { rule ->
                Row(
                    modifier = Modifier.padding(vertical = 6.dp)
                ) {
                    Text(
                        text = "•",
                        style = MaterialTheme.typography.bodyMedium,
                        color = SelectionPurple,
                        modifier = Modifier.padding(end = 8.dp)
                    )
                    Text(
                        text = rule,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
    }
}

@Preview(
    name = "Match Basic Detail – Dark",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun MatchBasicDetailScreenPreview() {
    val previewBasic = MatchBasicDisplay(
        id = "1",
        formatName = "T20 Format",
        description = "Quick and Exciting",
        points = listOf(
            "20 overs per side",
            "Each over has 6 balls",
            "Fast-paced, high-scoring"
        )
    )

    CommentaryBoxTheme {
        MatchBasicDetailScreenContent(
            matchBasic = previewBasic,
            onNavigateBack = {}
        )
    }
}
