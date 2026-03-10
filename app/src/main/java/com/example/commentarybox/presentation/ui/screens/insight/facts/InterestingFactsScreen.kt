package com.example.commentarybox.presentation.ui.screens.insight.facts

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import coil.decode.SvgDecoder
import coil.request.ImageRequest
import com.example.commentarybox.R
import com.example.commentarybox.presentation.ui.theme.*

@Composable
fun InterestingFactsScreen(
    viewModel: InterestingFactsViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()

    InterestingFactsScreenContent(
        uiState = uiState,
        onNavigateBack = onNavigateBack,
        onPageChanged = { viewModel.updateCurrentPage(it) },
        onRetry = { viewModel.retry() },
        onNavigateNext = { viewModel.navigateToNext() },
        onNavigatePrevious = { viewModel.navigateToPrevious() }
    )
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun InterestingFactsScreenContent(
    uiState: InterestingFactsUiState,
    onNavigateBack: () -> Unit,
    onPageChanged: (Int) -> Unit,
    onRetry: () -> Unit,
    onNavigateNext: () -> Unit,
    onNavigatePrevious: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground)
    ) {
        // Custom Top Bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onNavigateBack) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = OnDark
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "INTERESTING FACTS",
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold
                ),
                color = OnDark
            )
        }

        // Content
        when (uiState) {
            is InterestingFactsUiState.Loading -> {
                LoadingState()
            }

            is InterestingFactsUiState.Success -> {
                FactsPager(
                    facts = uiState.facts,
                    currentPage = uiState.currentPage,
                    onPageChanged = onPageChanged,
                    onNavigateNext = onNavigateNext,
                    onNavigatePrevious = onNavigatePrevious
                )
            }

            is InterestingFactsUiState.Error -> {
                ErrorState(
                    message = uiState.message,
                    onRetry = onRetry
                )
            }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun FactsPager(
    facts: List<InterestingFactDisplay>,
    currentPage: Int,
    onPageChanged: (Int) -> Unit,
    onNavigateNext: () -> Unit,
    onNavigatePrevious: () -> Unit
) {
    val pagerState = rememberPagerState(
        initialPage = currentPage,
        pageCount = { facts.size }
    )

    LaunchedEffect(pagerState.currentPage) {
        onPageChanged(pagerState.currentPage)
    }

    // Handle ViewModel driven page changes
    LaunchedEffect(currentPage) {
        if (currentPage != pagerState.currentPage) {
            pagerState.animateScrollToPage(currentPage)
        }
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) { page ->
            FactCard(
                fact = facts[page]
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Navigation Arrows
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 48.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = onNavigatePrevious,
                enabled = currentPage > 0
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Previous",
                    tint = if (currentPage > 0) OnDark else OnDark.copy(alpha = 0.3f),
                    modifier = Modifier.size(40.dp)
                )
            }
            Spacer(modifier = Modifier.width(64.dp))
            IconButton(
                onClick = onNavigateNext,
                enabled = currentPage < facts.size - 1
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = "Next",
                    tint = if (currentPage < facts.size - 1) OnDark else OnDark.copy(alpha = 0.3f),
                    modifier = Modifier.size(40.dp)
                )
            }
        }
    }
}

@Composable
private fun FactCard(
    fact: InterestingFactDisplay
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(0.85f),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = DarkSurface
            ),
            border = BorderStroke(1.dp, AppYellow)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 24.dp, vertical = 32.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                // Large Gradient Icon at the top
                Box(
                    modifier = Modifier
                        .weight(1.5f)
                        .fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    GradientSvgIcon(
                        rawResourceId = getCategoryRawIcon(fact.category),
                        modifier = Modifier.size(140.dp)
                    )
                }

                // Fact text in the middle
                Text(
                    text = fact.factText,
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.Bold,
                        lineHeight = 28.sp,
                        fontFamily = Sansation
                    ),
                    color = OnDark,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.weight(1f)
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Category tag at the bottom
                Surface(
                    color = Color(0xFF153344), // Dark bluish tag background
                    shape = CircleShape
                ) {
                    Text(
                        text = fact.category.displayName,
                        modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp),
                        style = MaterialTheme.typography.labelLarge.copy(
                            fontWeight = FontWeight.Bold,
                            fontFamily = Sansation
                        ),
                        color = Color(0xFF00BFFF) // Light blue text
                    )
                }
            }
        }
    }
}

@Composable
private fun GradientSvgIcon(
    rawResourceId: Int,
    modifier: Modifier = Modifier
) {
    val gradient = Brush.verticalGradient(
        colors = listOf(
            Color(0xFF80E1C5), // Teal/Cyan
            Color(0xFFC7E28E)  // Light Green
        )
    )

    AsyncImage(
        model = ImageRequest.Builder(LocalContext.current)
            .data(rawResourceId)
            .decoderFactory(SvgDecoder.Factory())
            .build(),
        contentDescription = null,
        modifier = modifier
            .drawWithContent {
                drawContent()
                drawRect(
                    brush = gradient,
                    blendMode = BlendMode.SrcIn
                )
            }
    )
}

private fun getCategoryRawIcon(category: FactCategory): Int {
    return when (category) {
        FactCategory.FAMOUS_RECORD -> R.raw.asset_famous_records
        FactCategory.PLAYER_NICKNAME -> R.raw.asset_legends
        FactCategory.WORLD_CUP -> R.raw.asset_world_cup
        FactCategory.IPL -> R.raw.asset_ipl
        FactCategory.MINI_CHALLENGES -> R.raw.asset_mini_challenges
        FactCategory.RULES -> R.raw.asset_rules
        FactCategory.STADIUM -> R.raw.asset_stadium
        FactCategory.TEAM -> R.raw.asset_team
        FactCategory.EQUIPMENT_TERMINOLOGY -> R.raw.asset_equipment
        FactCategory.UNIQUE_RECORD -> R.raw.asset_unique
        FactCategory.FACTS -> R.raw.asset_fast_facts
        FactCategory.BOWLING -> R.raw.asset_bowling
        FactCategory.BATTING -> R.raw.asset_batting
        FactCategory.PLAYER_STATS -> R.raw.asset_player
        FactCategory.COMPARISON -> R.raw.asset_compare
        FactCategory.HISTORICAL_RULES -> R.raw.asset_historic
        FactCategory.INTERNATIONAL -> R.raw.asset_national_teams
        else -> R.raw.asset_fast_facts
    }
}

@Composable
private fun LoadingState() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            CircularProgressIndicator(
                color = SelectionPurple,
                modifier = Modifier.size(48.dp)
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Loading interesting facts...",
                style = MaterialTheme.typography.bodyMedium,
                color = OnDark.copy(alpha = 0.7f)
            )
        }
    }
}

@Composable
private fun ErrorState(
    message: String,
    onRetry: () -> Unit
) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.padding(24.dp)
        ) {
            Text(
                text = "😔",
                style = MaterialTheme.typography.displayLarge
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = message,
                style = MaterialTheme.typography.bodyLarge,
                color = OnDark,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(24.dp))
            Button(
                onClick = onRetry,
                colors = ButtonDefaults.buttonColors(
                    containerColor = SelectionPurple
                )
            ) {
                Text(
                    text = "Retry",
                    style = MaterialTheme.typography.bodyLarge.copy(
                        fontWeight = FontWeight.Bold
                    )
                )
            }
        }
    }
}

// Helper function removed as it used outdated enum categories and was unused

// Preview - Only Success State
@Preview(showBackground = true)
@Composable
private fun InterestingFactsScreenPreview() {
    CommentaryBoxTheme {
        InterestingFactsScreenContent(
            uiState = InterestingFactsUiState.Success(
                facts = SampleFacts.facts,
                currentPage = 0
            ),
            onNavigateBack = {},
            onPageChanged = {},
            onRetry = {},
            onNavigateNext = {},
            onNavigatePrevious = {}
        )
    }
}