package com.example.commentarybox.presentation.ui.screens.player.attributes

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.commentarybox.presentation.ui.theme.CommentaryBoxTheme
import com.example.commentarybox.presentation.ui.theme.SelectionPurple
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.layout.ContentScale
import com.example.commentarybox.R

@Composable
fun PlayerAttributesScreen(
    viewModel: PlayerAttributesViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit,
    onCompareStats: () -> Unit,
    onComparePlayers: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    PlayerAttributesScreenContent(
        uiState = uiState,
        onNavigateBack = onNavigateBack,
        onCompareStats = onCompareStats,
        onComparePlayers = onComparePlayers
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlayerAttributesScreenContent(
    uiState: PlayerAttributesUiState,
    onNavigateBack: () -> Unit,
    onCompareStats: () -> Unit,
    onComparePlayers: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "PLAYER COMPARISON",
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
        ) {
            item {
                if (uiState.playerOne != null && uiState.playerTwo != null) {
                    PlayerAttributesHeader(
                        playerOne = uiState.playerOne,
                        playerTwo = uiState.playerTwo
                    )
                }
            }

            item {
                AttributeRow(
                    label = "COUNTRY",
                    playerOneValue = uiState.playerOne?.country ?: "",
                    playerTwoValue = uiState.playerTwo?.country ?: ""
                )
            }

            item {
                AttributeRow(
                    label = "ROLE",
                    playerOneValue = uiState.playerOne?.role ?: "",
                    playerTwoValue = uiState.playerTwo?.role ?: ""
                )
            }

            item {
                AttributeRow(
                    label = "BATTING",
                    playerOneValue = uiState.playerOne?.battingStyle ?: "",
                    playerTwoValue = uiState.playerTwo?.battingStyle ?: ""
                )
            }

            item {
                AttributeRow(
                    label = "BOWLING",
                    playerOneValue = uiState.playerOne?.bowlingStyle ?: "-",
                    playerTwoValue = uiState.playerTwo?.bowlingStyle ?: "-"
                )
            }

            item {
                Spacer(modifier = Modifier.height(24.dp))

                // Compare Stats Button
                Button(
                    onClick = onCompareStats,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .height(48.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = SelectionPurple
                    ),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        "COMPARE STATS",
                        style = MaterialTheme.typography.labelLarge.copy(
                            fontWeight = FontWeight.Bold
                        )
                    )
                }
            }

            item {
                Spacer(modifier = Modifier.height(16.dp))

                // Compare More Players Button
                OutlinedButton(
                    onClick = onComparePlayers,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .height(48.dp),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = SelectionPurple
                    ),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        "COMPARE MORE PLAYERS",
                        style = MaterialTheme.typography.labelLarge.copy(
                            fontWeight = FontWeight.Bold
                        )
                    )
                }
            }

            item {
                Spacer(modifier = Modifier.height(80.dp))
            }
        }
    }
}

@Composable
fun AttributeRow(
    label: String,
    playerOneValue: String,
    playerTwoValue: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    shape = RoundedCornerShape(8.dp)
                )
                .padding(vertical = 16.dp, horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Player 1 Value
            Text(
                text = playerOneValue,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.weight(1f),
                textAlign = TextAlign.Start
            )

            // Label (Center)
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge.copy(
                    fontWeight = FontWeight.Bold
                ),
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.weight(1f),
                textAlign = TextAlign.Center
            )

            // Player 2 Value
            Text(
                text = playerTwoValue,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.weight(1f),
                textAlign = TextAlign.End
            )
        }
    }
}

@Composable
fun PlayerAttributesHeader(
    playerOne: PlayerAttributeDisplay,
    playerTwo: PlayerAttributeDisplay,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(240.dp)
    ) {
        // Background Image - SAME AS COMPARISON SCREEN!
        androidx.compose.foundation.Image(
            painter = androidx.compose.ui.res.painterResource(id = com.example.commentarybox.R.drawable.vs_background),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = androidx.compose.ui.layout.ContentScale.Crop
        )

        // Dark overlay for text readability
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = androidx.compose.ui.graphics.Brush.verticalGradient(
                        colors = listOf(
                            Color.Black.copy(alpha = 0.3f),
                            Color.Black.copy(alpha = 0.5f)
                        )
                    )
                )
        )

        // Player Content
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(vertical = 24.dp, horizontal = 64.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Player 1
                PlayerHeaderCard(
                    player = playerOne,
                    modifier = Modifier.weight(1f),
                    alignment = Alignment.Start
                )

                // Player 2
                PlayerHeaderCard(
                    player = playerTwo,
                    modifier = Modifier.weight(1f),
                    alignment = Alignment.End
                )
            }
        }
    }
}
@Composable
fun PlayerHeaderCard(
    player: PlayerAttributeDisplay,
    modifier: Modifier = Modifier,
    alignment: Alignment.Horizontal
) {
    Column(
        modifier = modifier,
        horizontalAlignment = alignment
    ) {
        // Player circle with initials
        Box(
            modifier = Modifier
                .size(80.dp)
                .background(
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    shape = androidx.compose.foundation.shape.CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = player.name.split(" ").mapNotNull { it.firstOrNull() }.take(2).joinToString(""),
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold
                ),
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = player.name,
            style = MaterialTheme.typography.titleMedium.copy(
                fontWeight = FontWeight.Bold
            ),
            color = MaterialTheme.colorScheme.onSurface,
            textAlign = if (alignment == Alignment.Start) TextAlign.Start else TextAlign.End
        )

        Text(
            text = player.country,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = if (alignment == Alignment.Start) TextAlign.Start else TextAlign.End
        )
    }
}

@Preview(
    name = "Player Attributes Screen – Dark",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun PlayerAttributesScreenPreview() {
    val previewState = PlayerAttributesUiState(
        playerOne = PlayerAttributeDummyData.kohli,
        playerTwo = PlayerAttributeDummyData.rohit
    )

    CommentaryBoxTheme {
        PlayerAttributesScreenContent(
            uiState = previewState,
            onNavigateBack = {},
            onCompareStats = {},
            onComparePlayers = {}
        )
    }
}
