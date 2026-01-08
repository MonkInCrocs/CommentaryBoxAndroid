package com.example.commentarybox.presentation.screens.insight.facts

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.VerticalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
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
        onRetry = { viewModel.retry() }
    )
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun InterestingFactsScreenContent(
    uiState: InterestingFactsUiState,
    onNavigateBack: () -> Unit,
    onPageChanged: (Int) -> Unit,
    onRetry: () -> Unit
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
                    onPageChanged = onPageChanged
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
    onPageChanged: (Int) -> Unit
) {
    val pagerState = rememberPagerState(
        initialPage = currentPage,
        pageCount = { facts.size }
    )

    LaunchedEffect(pagerState.currentPage) {
        onPageChanged(pagerState.currentPage)
    }

    Box(modifier = Modifier.fillMaxSize()) {
        VerticalPager(
            state = pagerState,
            modifier = Modifier.fillMaxSize()
        ) { page ->
            FactCard(
                fact = facts[page],
                currentIndex = page + 1,
                totalFacts = facts.size
            )
        }

        // Vertical page indicators at bottom right
        Column(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(end = 24.dp, bottom = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            repeat(minOf(facts.size, 5)) { index ->
                val isActive = when {
                    facts.size <= 5 -> index == pagerState.currentPage
                    pagerState.currentPage < 2 -> index == pagerState.currentPage
                    pagerState.currentPage >= facts.size - 2 -> {
                        index == (pagerState.currentPage - (facts.size - 5))
                    }
                    else -> index == 2
                }

                Box(
                    modifier = Modifier
                        .size(if (isActive) 10.dp else 6.dp)
                        .clip(CircleShape)
                        .background(
                            if (isActive) SelectionPurple
                            else OnDark.copy(alpha = 0.3f)
                        )
                )
            }
        }
    }
}

@Composable
private fun FactCard(
    fact: InterestingFactDisplay,
    currentIndex: Int,
    totalFacts: Int
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = DarkSurface
            ),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 4.dp
            )
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    // Category emoji
                    Text(
                        text = getCategoryEmoji(fact.category),
                        style = MaterialTheme.typography.displayLarge,
                        modifier = Modifier.padding(bottom = 24.dp)
                    )

                    // Category name
                    Text(
                        text = fact.category.displayName,
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.SemiBold
                        ),
                        color = SelectionPurple,
                        modifier = Modifier.padding(bottom = 16.dp)
                    )

                    // Fact text
                    Text(
                        text = fact.factText,
                        style = MaterialTheme.typography.bodyLarge.copy(
                            lineHeight = 28.sp
                        ),
                        color = OnDark,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Counter
        Text(
            text = "$currentIndex / $totalFacts",
            style = MaterialTheme.typography.labelLarge.copy(
                fontWeight = FontWeight.Medium
            ),
            color = OnDark.copy(alpha = 0.6f)
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Swipe hint
        Text(
            text = "Swipe up for next",
            style = MaterialTheme.typography.bodyMedium.copy(
                fontWeight = FontWeight.Medium
            ),
            color = SelectionPurple
        )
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

// Helper function
private fun getCategoryEmoji(category: FactCategory): String {
    return when (category) {
        FactCategory.RECORDS -> "📊"
        FactCategory.PLAYERS -> "⭐"
        FactCategory.HISTORY -> "📜"
        FactCategory.RULES -> "📖"
        FactCategory.GENERAL -> "🏏"
    }
}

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
            onRetry = {}
        )
    }
}