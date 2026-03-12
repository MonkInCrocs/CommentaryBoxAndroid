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
import com.example.commentarybox.presentation.ui.components.cards.FactCard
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
        // Premium Top Bar
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            IconButton(
                onClick = onNavigateBack,
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .background(DarkSurface, CircleShape)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = OnDark
                )
            }
            
            Text(
                text = "Facts",
                style = MaterialTheme.typography.headlineSmall.copy(
                    fontWeight = FontWeight.Bold,
                    fontFamily = Sansation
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
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                FactCard(
                    fact = facts[page]
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Navigation Arrows
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 64.dp),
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
                    modifier = Modifier.size(48.dp)
                )
            }
            Spacer(modifier = Modifier.width(48.dp))
            IconButton(
                onClick = onNavigateNext,
                enabled = currentPage < facts.size - 1
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = "Next",
                    tint = if (currentPage < facts.size - 1) OnDark else OnDark.copy(alpha = 0.3f),
                    modifier = Modifier.size(48.dp)
                )
            }
        }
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