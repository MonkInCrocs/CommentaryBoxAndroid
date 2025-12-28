package com.example.commentarybox.presentation.ui.screens.insight.rules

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
import com.example.commentarybox.presentation.ui.screens.insight.RuleDisplay
import com.example.commentarybox.presentation.ui.screens.insight.InsightDummyData
import com.example.commentarybox.presentation.ui.theme.CommentaryBoxTheme
import com.example.commentarybox.presentation.ui.theme.SelectionPurple

@Composable
fun RuleDetailScreen(
    rule: RuleDisplay,
    onNavigateBack: () -> Unit
) {
    RuleDetailScreenContent(
        rule = rule,
        onNavigateBack = onNavigateBack
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RuleDetailScreenContent(
    rule: RuleDisplay,
    onNavigateBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        rule.name,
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

            // Rule Icon & Name Card
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = SelectionPurple.copy(alpha = 0.15f)
                    ),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Icon
                        Box(
                            modifier = Modifier
                                .size(64.dp)
                                .background(
                                    color = SelectionPurple.copy(alpha = 0.3f),
                                    shape = RoundedCornerShape(12.dp)
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "📜",
                                style = MaterialTheme.typography.headlineLarge
                            )
                        }

                        Spacer(modifier = Modifier.width(16.dp))

                        Column {
                            Text(
                                text = "Cricket Rule",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )

                            Text(
                                text = rule.name,
                                style = MaterialTheme.typography.headlineMedium.copy(
                                    fontWeight = FontWeight.Bold
                                ),
                                color = SelectionPurple
                            )
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(24.dp)) }

            // Description Section
            item {
                SectionHeader("What is it?")
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }

            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        text = rule.description,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }

            item { Spacer(modifier = Modifier.height(24.dp)) }

            // Detailed Explanation
            item {
                SectionHeader("How it Works")
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }

            item {
                DetailedExplanationCard(ruleName = rule.name)
            }

            item { Spacer(modifier = Modifier.height(24.dp)) }

            // Examples Section
            item {
                SectionHeader("Examples")
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }

            items(getExamplesForRule(rule.name)) { example ->
                ExampleCard(example = example)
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
fun DetailedExplanationCard(
    ruleName: String,
    modifier: Modifier = Modifier
) {
    val explanation = when {
        ruleName.contains("LBW", ignoreCase = true) -> """
            The batsman can be given out LBW if the ball hits their body (usually the leg) instead of the bat, and the umpire believes the ball would have gone on to hit the stumps.
            
            Key Conditions:
            • Ball must pitch in line or outside off stump
            • Ball must hit the batsman in line with the stumps
            • Ball trajectory must be going to hit the stumps
            • Batsman must not be offering a genuine shot in some cases
        """.trimIndent()

        ruleName.contains("No Ball", ignoreCase = true) -> """
            A No Ball is called when the bowler breaks specific bowling rules. The batting team gets an extra run and the ball must be re-bowled.
            
            Common No Ball Scenarios:
            • Bowler oversteps the front crease (foot fault)
            • Ball bounces more than twice before reaching the batsman
            • Ball goes above waist height (full toss)
            • Fielding restrictions are violated
        """.trimIndent()

        ruleName.contains("Wide", ignoreCase = true) -> """
            A Wide is called when the ball is too far from the batsman to play a normal cricket shot. The batting team gets one extra run.
            
            When Wide is Called:
            • Ball passes outside the batsman's reach
            • Ball goes down the leg side
            • Ball is too high above the batsman
            • Batsman doesn't move significantly from original position
        """.trimIndent()

        else -> """
            This is an important cricket rule that affects gameplay and scoring. Understanding this rule helps players make better decisions during matches.
            
            The rule applies in specific match situations and can significantly impact the game's outcome.
        """.trimIndent()
    }

    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Text(
            text = explanation,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Composable
fun ExampleCard(
    example: String,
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
                .padding(16.dp)
        ) {
            Text(
                text = "✓",
                style = MaterialTheme.typography.titleMedium,
                color = SelectionPurple,
                modifier = Modifier.padding(end = 12.dp)
            )

            Text(
                text = example,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

fun getExamplesForRule(ruleName: String): List<String> {
    return when {
        ruleName.contains("LBW", ignoreCase = true) -> listOf(
            "Ball pitches outside off, hits pad in line, going to hit stumps - OUT",
            "Ball pitches outside leg stump - NOT OUT (even if hitting stumps)",
            "Impact outside off stump while playing shot - NOT OUT",
            "Ball hits gloves first then pad - NOT OUT (glove is part of bat)"
        )

        ruleName.contains("No Ball", ignoreCase = true) -> listOf(
            "Bowler's front foot crosses the crease line",
            "Full toss above waist height",
            "Ball bounces twice before reaching batsman",
            "More than 2 fielders behind square on leg side (in ODI/T20)"
        )

        ruleName.contains("Wide", ignoreCase = true) -> listOf(
            "Ball passes well outside off stump, batsman can't reach",
            "Ball going down leg side, batsman misses",
            "Ball bouncing very high, above batsman's head",
            "Ball is within reach but batsman moves significantly - NOT wide"
        )

        else -> listOf(
            "Situation 1: Standard application of the rule",
            "Situation 2: Common scenario in matches",
            "Situation 3: Edge case that requires umpire decision"
        )
    }
}

@Preview(
    name = "Rule Detail – Dark",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun RuleDetailScreenPreview() {
    val previewRule = RuleDisplay(
        id = "1",
        name = "LBW (Leg Before Wicket)",
        description = "Batsman is out if the ball hits their leg and would have hit the stumps",
        iconName = "lbw"
    )

    CommentaryBoxTheme {
        RuleDetailScreenContent(
            rule = previewRule,
            onNavigateBack = {}
        )
    }
}
