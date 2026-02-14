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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.commentarybox.presentation.ui.theme.CommentaryBoxTheme
import com.example.commentarybox.presentation.ui.theme.PlayerOneRed
import com.example.commentarybox.presentation.ui.theme.PlayerOneRedDark
import com.example.commentarybox.presentation.ui.theme.PlayerTwoBlue
import com.example.commentarybox.presentation.ui.theme.PlayerTwoBlueDark
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.layout.ContentScale
import com.example.commentarybox.R
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.ui.unit.sp
import com.example.commentarybox.presentation.ui.theme.SelectedTabColor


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

            uiState.sections.forEach { section ->

                // 🔹 SECTION TITLE (e.g. Batting, Bowling)
                item {
                    Text(
                        text = section.title,
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold
                        ),
                        modifier = Modifier.padding(
                            start = 16.dp,
                            top = 24.dp,
                            bottom = 8.dp
                        )
                    )
                }

                // 🔹 SECTION KE ANDAR KE STATS
                items(section.stats) { stat ->
                    ComparisonStatBar(
                        stat = stat,
                        modifier = Modifier.padding(
                            horizontal = 16.dp,
                            vertical = 8.dp
                        )
                    )
                }
            }

            /* ---------- BOTTOM SPACING ---------- */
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
            .height(240.dp)
    ) {
        // Background Image
        Image(
            painter = painterResource(id = R.drawable.vs_background),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        // Dark overlay for text readability
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.verticalGradient(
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
                .padding(vertical = 24.dp, horizontal = 48.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Player 1 - Red Side
                PlayerCard(
                    player = playerOne,
                    modifier = Modifier.weight(1f),
                    alignment = Alignment.Start,
                    primaryColor = PlayerOneRed,
                    gradientColors = listOf(PlayerOneRedDark, PlayerOneRed)
                )



                // Player 2 - Blue Side
                PlayerCard(
                    player = playerTwo,
                    modifier = Modifier.weight(1f),
                    alignment = Alignment.End,
                    primaryColor = PlayerTwoBlue,
                    gradientColors = listOf(PlayerTwoBlueDark, PlayerTwoBlue)
                )
            }
        }
    }
}
@Composable
fun PlayerCard(
    player: PlayerComparisonDisplay,
    modifier: Modifier = Modifier,
    alignment: Alignment.Horizontal,
    primaryColor: Color,
    gradientColors: List<Color>
) {
    Column(
        modifier = modifier,
        horizontalAlignment = alignment
    ) {
        // Player Image with Gradient Background
        Box(
            modifier = Modifier
                .size(100.dp)
                .clip(CircleShape)
                .background(
                    brush = Brush.verticalGradient(gradientColors)
                )
                .border(
                    width = 3.dp,
                    color = primaryColor,
                    shape = CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {
            // Placeholder for player initials (replace with AsyncImage when API ready)
            Text(
                text = player.name.split(" ").mapNotNull { it.firstOrNull() }.take(2).joinToString(""),
                style = MaterialTheme.typography.displayLarge,
                color = Color.White
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = player.name,
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onBackground,
            textAlign = if (alignment == Alignment.Start)
                TextAlign.Start else TextAlign.End
        )

        Text(
            text = player.country,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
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
            .height(44.dp)
            .background(
                color = if (isSelected)
                    SelectedTabColor // Figma color E3D8D8
                else
                    MaterialTheme.colorScheme.surface,
                shape = RoundedCornerShape(8.dp)
            )
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = format.name,
            style = MaterialTheme.typography.titleLarge.copy(
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
            ),
            color = if (isSelected)
                Color.Black
            else
                MaterialTheme.colorScheme.onSurface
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
            text = stat.label,
            style = MaterialTheme.typography.bodyMedium.copy(
                fontWeight = FontWeight.Medium
            ),
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp),
            textAlign = TextAlign.Center
        )

        // Comparison Bars - Red vs Blue
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Player 1 Value (Right-aligned)
            Text(
                text = stat.playerOneValue,
                style = MaterialTheme.typography.labelMedium.copy(
                    fontWeight = FontWeight.Bold,
                    fontFamily = com.example.commentarybox.presentation.ui.theme.Chillax,
                    fontSize = 18.sp
                ),
                color = PlayerOneRed,
                modifier = Modifier.width(60.dp),
                textAlign = TextAlign.End
            )

            // Player 1 Bar (Red - Growing from right to left)
            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(16.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxHeight()
                        .fillMaxWidth(stat.playerOneProgress)
                        .align(Alignment.CenterEnd)
                        .background(
                            brush = Brush.horizontalGradient(
                                colors = listOf(
                                    PlayerOneRedDark,
                                    PlayerOneRed
                                )
                            ),
                            shape = RoundedCornerShape(
                                topStart = 14.dp,
                                bottomStart = 14.dp
                            )
                        )
                )
            }

            // Player 2 Bar (Blue - Growing from left to right)
            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(16.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxHeight()
                        .fillMaxWidth(stat.playerTwoProgress)
                        .align(Alignment.CenterStart)
                        .background(
                            brush = Brush.horizontalGradient(
                                colors = listOf(
                                    PlayerTwoBlue,
                                    PlayerTwoBlueDark
                                )
                            ),
                            shape = RoundedCornerShape(
                                topEnd = 14.dp,
                                bottomEnd = 14.dp
                            )
                        )
                )
            }

            // Player 2 Value (Left-aligned)
            Text(
                text = stat.playerTwoValue,
                style = MaterialTheme.typography.labelMedium.copy(
                    fontWeight = FontWeight.Bold,
                    fontFamily = com.example.commentarybox.presentation.ui.theme.Chillax,
                    fontSize = 18.sp

                ),
                color = PlayerTwoBlue,
                modifier = Modifier.width(60.dp),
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
        sections = PlayerComparisonDummyData.sections
    )

    CommentaryBoxTheme {
        PlayerComparisonScreenContent(
            uiState = previewState,
            onNavigateBack = {},
            onFormatSelected = {}
        )
    }
}
