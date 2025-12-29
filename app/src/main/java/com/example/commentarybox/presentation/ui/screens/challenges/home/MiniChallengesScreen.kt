package com.example.commentarybox.presentation.ui.screens.challenges.home

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.commentarybox.presentation.ui.theme.CommentaryBoxTheme
import com.example.commentarybox.presentation.ui.theme.SelectionPurple

@Composable
fun MiniChallengesScreen(
    viewModel: MiniChallengesViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit,
    onChallengeClick: (ChallengeTypeDisplay) -> Unit,
    onTodaysChallengeClick: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    MiniChallengesScreenContent(
        uiState = uiState,
        onNavigateBack = onNavigateBack,
        onChallengeClick = onChallengeClick,
        onTodaysChallengeClick = onTodaysChallengeClick
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MiniChallengesScreenContent(
    uiState: MiniChallengesUiState,
    onNavigateBack: () -> Unit,
    onChallengeClick: (ChallengeTypeDisplay) -> Unit,
    onTodaysChallengeClick: () -> Unit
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
                            text = "🎯",
                            style = MaterialTheme.typography.titleLarge
                        )
                        Text(
                            "Mini Challenges",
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
            item { Spacer(modifier = Modifier.height(8.dp)) }

            // Subtitle
            item {
                Text(
                    text = "Test your cricket knowledge!",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            item { Spacer(modifier = Modifier.height(20.dp)) }

            // Featured Challenges Card
            item {
                FeaturedChallengesCard(
                    challenges = uiState.challengeTypes.take(2),
                    onChallengeClick = onChallengeClick
                )
            }

            item { Spacer(modifier = Modifier.height(24.dp)) }

            // Today's Challenge Section
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "TODAY'S CHALLENGE",
                        style = MaterialTheme.typography.labelLarge.copy(
                            fontWeight = FontWeight.Bold
                        ),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = "New",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.Bold
                        ),
                        color = SelectionPurple
                    )
                }
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }

            // Today's Challenge Card
            uiState.todaysChallenge?.let { challenge ->
                item {
                    TodaysChallengeCard(
                        challenge = challenge,
                        onClick = onTodaysChallengeClick
                    )
                }
            }

            item { Spacer(modifier = Modifier.height(24.dp)) }

            // Previous Challenges Section
            item {
                Text(
                    text = "PREVIOUS CHALLENGES",
                    style = MaterialTheme.typography.labelLarge.copy(
                        fontWeight = FontWeight.Bold
                    ),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }

            // Previous Challenges Row
            item {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(4) { index ->
                        PreviousChallengeBox(
                            isCompleted = index == 3
                        )
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(80.dp)) }
        }
    }
}

@Composable
fun FeaturedChallengesCard(
    challenges: List<ChallengeTypeDisplay>,
    onChallengeClick: (ChallengeTypeDisplay) -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        ),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            // Two Challenge Items Side by Side
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                challenges.forEach { challenge ->
                    MiniChallengeItem(
                        challenge = challenge,
                        onClick = { onChallengeClick(challenge) },
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Description Text
            Text(
                text = "Are you ready to prove your cricket IQ?",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Play Button
            Button(
                onClick = { challenges.firstOrNull()?.let(onChallengeClick) },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = SelectionPurple
                ),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    "PLAY",
                    style = MaterialTheme.typography.bodyLarge.copy(
                        fontWeight = FontWeight.Bold
                    ),
                    modifier = Modifier.padding(vertical = 4.dp)
                )
            }
        }
    }
}

@Composable
fun MiniChallengeItem(
    challenge: ChallengeTypeDisplay,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(MaterialTheme.colorScheme.background)
            .clickable(onClick = onClick)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Icon/Emoji
        Text(
            text = challenge.icon,
            style = MaterialTheme.typography.displayLarge
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Challenge Name
        Text(
            text = challenge.name,
            style = MaterialTheme.typography.labelMedium.copy(
                fontWeight = FontWeight.SemiBold
            ),
            color = MaterialTheme.colorScheme.onBackground,
            maxLines = 2
        )
    }
}

@Composable
fun TodaysChallengeCard(
    challenge: TodaysChallengeDisplay,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        ),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Stadium Icon/Image Placeholder
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(MaterialTheme.colorScheme.background),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "🏟️",
                    style = MaterialTheme.typography.displayLarge
                )
            }

            // Challenge Details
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
                    text = challenge.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Play Now Button
                Button(
                    onClick = onClick,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = SelectionPurple
                    ),
                    shape = RoundedCornerShape(8.dp),
                    contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp)
                ) {
                    Text(
                        "PLAY NOW",
                        style = MaterialTheme.typography.labelLarge.copy(
                            fontWeight = FontWeight.Bold
                        )
                    )
                }
            }
        }
    }
}

@Composable
fun PreviousChallengeBox(
    isCompleted: Boolean = false,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .size(60.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(
                if (isCompleted) MaterialTheme.colorScheme.surface
                else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
            )
            .clickable { }
    )
}

@Preview(
    name = "Mini Challenges Screen – Dark",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun MiniChallengesScreenPreview() {
    val previewState = MiniChallengesUiState(
        challengeTypes = ChallengesDummyData.challengeTypes,
        todaysChallenge = ChallengesDummyData.todaysChallenge
    )

    CommentaryBoxTheme {
        MiniChallengesScreenContent(
            uiState = previewState,
            onNavigateBack = {},
            onChallengeClick = {},
            onTodaysChallengeClick = {}
        )
    }
}