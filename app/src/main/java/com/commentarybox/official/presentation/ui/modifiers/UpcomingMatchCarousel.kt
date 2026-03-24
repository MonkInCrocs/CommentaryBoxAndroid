package com.commentarybox.official.presentation.ui.modifiers

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.commentarybox.official.presentation.ui.components.cards.UpcomingMatchCard
import com.commentarybox.official.presentation.ui.screens.home.UpcomingMatchUi

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun UpcomingMatchCarousel(
    matches: List<UpcomingMatchUi>,
    onMatchClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val pagerState = rememberPagerState(
        pageCount = { matches.size }
    )
    HorizontalPager(
        state = pagerState,
        contentPadding = PaddingValues(horizontal = 24.dp),
        pageSpacing = 16.dp,
        modifier = modifier
    ) { page ->
        UpcomingMatchCard(
            match = matches[page],
            modifier = Modifier.fillMaxWidth(),
            onClick = { onMatchClick(matches[page].matchId) }
        )
    }
    Box(modifier = Modifier.fillMaxWidth().padding(top = 12.dp), contentAlignment = Alignment.Center)
    {
        PagerIndicators(
            pageCount = matches.size,
            currentPage = pagerState.currentPage
        )
    }
}
