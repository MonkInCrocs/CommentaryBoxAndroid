package com.example.commentarybox.presentation.ui.screens.player.comparison

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.commentarybox.presentation.ui.theme.CommentaryBoxTheme
//import com.example.commentarybox.presentation.ui.theme.PlayerOneRed
//import com.example.commentarybox.presentation.ui.theme.PlayerTwoBlue

@Composable
fun PlayerComparisonScreen(
    viewModel: PlayerComparisonViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    PlayerComparisonScreenContent(
        uiState = uiState,
        onNavigateBack = onNavigateBack,
        onFormatSelected = { viewModel.selectFormat(it) }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlayerComparisonScreenContent(
    uiState: PlayerComparisonUiState,
    onNavigateBack: () -> Unit,
    onFormatSelected: (CricketFormat) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Player Comparison",
                        style = MaterialTheme.typography.titleLarge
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
                    containerColor = MaterialTheme.colorScheme.surface,
                    titleContentColor = MaterialTheme.colorScheme.onSurface
                )
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(paddingValues)
        ) {
            item {
                if (uiState.playerOne != null && uiState.playerTwo != null) {
                    PlayerComparisonHeader(
                        playerOne = uiState.playerOne,
                        playerTwo = uiState.playerTwo
                    )
                }
            }

            item {
                FormatTabRow(
                    selectedFormat = uiState.selectedFormat,
                    onFormatSelected = onFormatSelected
                )
            }

            items(uiState.comparisonStats) { stat ->
                ComparisonStatBar(
                    stat = stat,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                )
            }

            item {
                Spacer(modifier = Modifier.height(80.dp))
            }
        }
    }
}

@Composable
fun PlayerComparisonHeader(
    playerOne: PlayerComparisonDisplay,
    playerTwo: PlayerComparisonDisplay,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(
                color = MaterialTheme.colorScheme.surface,
                shape = RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp)
            )
            .padding(vertical = 24.dp, horizontal = 16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Player 1
            PlayerCard(
                player = playerOne,
                modifier = Modifier.weight(1f),
                alignment = Alignment.Start,
                isPlayerOne = true
            )

            // VS Indicator
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(
                        color = MaterialTheme.colorScheme.primary,
                        shape = CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "VS",
                    style = MaterialTheme.typography.labelLarge.copy(
                        fontWeight = FontWeight.Bold
                    ),
                    color = MaterialTheme.colorScheme.onPrimary
                )
            }

            // Player 2
            PlayerCard(
                player = playerTwo,
                modifier = Modifier.weight(1f),
                alignment = Alignment.End,
                isPlayerOne = false
            )
        }
    }
}

@Composable
fun PlayerCard(
    player: PlayerComparisonDisplay,
    modifier: Modifier = Modifier,
    alignment: Alignment.Horizontal,
    isPlayerOne: Boolean
) {
    Column(
        modifier = modifier,
        horizontalAlignment = alignment
    ) {
        // Player Image Placeholder
        Box(
            modifier = Modifier
                .size(80.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.surfaceVariant)
                .border(
                    width = 3.dp,
                    color = if (isPlayerOne)
                        MaterialTheme.colorScheme.error  // Red-ish for player 1
                    else
                        MaterialTheme.colorScheme.tertiary,  // Blue-ish for player 2
                    shape = CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = player.name.take(2).uppercase(),
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold
                ),
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = player.name,
            style = MaterialTheme.typography.titleMedium.copy(
                fontWeight = FontWeight.Bold
            ),
            color = MaterialTheme.colorScheme.onSurface,
            textAlign = if (alignment == Alignment.Start)
                TextAlign.Start else TextAlign.End
        )

        Text(
            text = player.country,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = if (alignment == Alignment.Start)
                TextAlign.Start else TextAlign.End
        )
    }
}

@Composable
fun FormatTabRow(
    selectedFormat: CricketFormat,
    onFormatSelected: (CricketFormat) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        CricketFormat.entries.forEach { format ->
            FormatTab(
                format = format,
                isSelected = format == selectedFormat,
                onClick = { onFormatSelected(format) },
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
fun FormatTab(
    format: CricketFormat,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .height(40.dp)
            .background(
                color = if (isSelected)
                    MaterialTheme.colorScheme.primary
                else
                    MaterialTheme.colorScheme.surfaceVariant,
                shape = RoundedCornerShape(8.dp)
            )
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = format.name,
            style = MaterialTheme.typography.labelLarge.copy(
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
            ),
            color = if (isSelected)
                MaterialTheme.colorScheme.onPrimary
            else
                MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
fun ComparisonStatBar(
    stat: ComparisonStatDisplay,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth()
    ) {
        // Stat Name
        Text(
            text = stat.statName,
            style = MaterialTheme.typography.bodyMedium.copy(
                fontWeight = FontWeight.Medium
            ),
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp),
            textAlign = TextAlign.Center
        )

        // Comparison Bars
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Player 1 Value (Right-aligned)
            Text(
                text = stat.playerOneValue,
                style = MaterialTheme.typography.labelMedium.copy(
                    fontWeight = FontWeight.Bold
                ),
                color = MaterialTheme.colorScheme.error,  // Theme color!
                modifier = Modifier.width(50.dp),
                textAlign = TextAlign.End
            )

            // Player 1 Bar (Growing from right to left)
            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(24.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxHeight()
                        .fillMaxWidth(stat.playerOneProgress)
                        .align(Alignment.CenterEnd)
                        .background(
                            color = MaterialTheme.colorScheme.error,  // Theme color!
                            shape = RoundedCornerShape(
                                topStart = 12.dp,
                                bottomStart = 12.dp
                            )
                        )
                )
            }

            // Player 2 Bar (Growing from left to right)
            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(24.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxHeight()
                        .fillMaxWidth(stat.playerTwoProgress)
                        .align(Alignment.CenterStart)
                        .background(
                            color = MaterialTheme.colorScheme.tertiary,  // Theme color!
                            shape = RoundedCornerShape(
                                topEnd = 12.dp,
                                bottomEnd = 12.dp
                            )
                        )
                )
            }

            // Player 2 Value (Left-aligned)
            Text(
                text = stat.playerTwoValue,
                style = MaterialTheme.typography.labelMedium.copy(
                    fontWeight = FontWeight.Bold
                ),
                color = MaterialTheme.colorScheme.tertiary,  // Theme color!
                modifier = Modifier.width(50.dp),
                textAlign = TextAlign.Start
            )
        }
    }
}

@Preview(
    name = "Player Comparison Screen – Dark",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun PlayerComparisonScreenPreview() {
    val previewState = PlayerComparisonUiState(
        playerOne = PlayerComparisonDummyData.kohli,
        playerTwo = PlayerComparisonDummyData.rohit,
        selectedFormat = CricketFormat.ODI,
        comparisonStats = PlayerComparisonDummyData.sampleStats
    )

    CommentaryBoxTheme {
        PlayerComparisonScreenContent(
            uiState = previewState,
            onNavigateBack = {},
            onFormatSelected = {}
        )
    }
}