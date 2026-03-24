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
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp
import androidx.compose.ui.util.lerp
import com.commentarybox.official.presentation.ui.components.cards.LiveMatchCard
import com.commentarybox.official.presentation.ui.screens.home.LiveMatchUi
import kotlin.math.absoluteValue

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun LiveMatchCarousel(
    matches: List<LiveMatchUi>,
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
        val match = matches[page]
        LiveMatchCard(
            match = match,
            modifier = Modifier
                .fillMaxWidth()
                .graphicsLayer {
                    val pageOffset = ((pagerState.currentPage - page) +
                            pagerState.currentPageOffsetFraction).absoluteValue
                    scaleX = lerp(0.92f, 1f, 1f - pageOffset.coerceIn(0f, 1f))
                    scaleY = lerp(0.92f, 1f, 1f - pageOffset.coerceIn(0f, 1f))
                },
            onClick = { onMatchClick(match.matchId) }
        )
    }
    Box(modifier = Modifier.fillMaxWidth().padding(top = 12.dp), contentAlignment = Alignment.Center)
    { PagerIndicators(pageCount = matches.size, currentPage = pagerState.currentPage) }
}