package com.commentarybox.official.presentation.ui.screens.insight

import android.content.res.Configuration
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.*
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Stadium
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.ui.unit.sp
import com.commentarybox.official.presentation.ui.components.buttons.HomePageButtonComponent
import com.commentarybox.official.presentation.ui.theme.*
import com.commentarybox.official.presentation.ui.utils.svgGradient
import com.commentarybox.official.R
import coil.compose.AsyncImage
import coil.decode.SvgDecoder
import coil.request.ImageRequest
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.layout.ContentScale
import com.commentarybox.official.presentation.ui.theme.SelectionPurple
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
@Composable
fun InsightCentreScreen(
    onNavigateBack: () -> Unit = {},
    onRulesClick: () -> Unit = {},
    onFactsClick: () -> Unit = {},
    onVenueClick: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground)
            .statusBarsPadding()
            .padding(16.dp)
    ) {
        // Header with Back Button
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onNavigateBack) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = OnDark
                )
            }
            Text(
                text = "Insights",
                style = MaterialTheme.typography.displayLarge.copy(
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = Sansation
                ),
                color = OnDark
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // 2-Column Grid
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                CategoryCard(
                    title = "Rules",
                    iconRes = R.raw.asset_rules,
                    onClick = onRulesClick,
                    modifier = Modifier.weight(1f)
                )
                CategoryCard(
                    title = "Facts",
                    iconRes = R.raw.asset_fast_facts,
                    onClick = onFactsClick,
                    modifier = Modifier.weight(1f)
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                CategoryCard(
                    title = "Venues",
                    iconRes = R.raw.asset_stadium,
                    onClick = onVenueClick,
                    modifier = Modifier.weight(1f)
                )
                // Placeholder to maintain grid symmetry
                Spacer(modifier = Modifier.weight(1f))
            }
        }
    }
}

@Composable
private fun CategoryCard(
    title: String,
    iconRes: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        modifier = modifier.aspectRatio(1.0f),
        shape = RoundedCornerShape(20.dp),
        color = DarkSurface,
        border = BorderStroke(2.dp, AppYellow)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(iconRes)
                    .decoderFactory(SvgDecoder.Factory())
                    .build(),
                contentDescription = title,
                modifier = Modifier
                    .size(64.dp)
                    .svgGradient(iconRes),
                contentScale = ContentScale.Fit
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    fontFamily = Sansation
                ),
                color = OnDark
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InsightCentreScreenContent(
    uiState: InsightCentreUiState,
    onNavigateBack: () -> Unit,
    onTabSelected: (InsightTab) -> Unit,
    onVenueClick: (VenueDisplay) -> Unit,
    onRuleClick: (RuleDisplay) -> Unit,
    onBasicClick: (MatchBasicDisplay) -> Unit,
    onInterestingFactsClick: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        buildAnnotatedString {
                            append("Insight ")
                            withStyle(style = SpanStyle(color = SelectionPurple)) {
                                append("Centre")
                            }
                        },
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
            // Subtitle
            item {
                Text(
                    text = "Learn about Cricket",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                )
            }

            // Tab Row
            item {
                InsightTabRow(
                    selectedTab = uiState.selectedTab,
                    onTabSelected = onTabSelected,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                )
            }

            // Famous Venues Section
            if (uiState.selectedTab == InsightTab.ALL || uiState.selectedTab == InsightTab.VENUES) {
                item {
                    SectionHeader(
                        title = "Famous Venues",
                        onViewAllClick = { /* TODO */ }
                    )
                }

                item {
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(uiState.venues) { venue ->
                            VenueCard(
                                venue = venue,
                                onClick = { onVenueClick(venue) }
                            )
                        }
                    }
                }

                item { Spacer(modifier = Modifier.height(24.dp)) }
            }

            // Key Rules Section
            if (uiState.selectedTab == InsightTab.ALL || uiState.selectedTab == InsightTab.RULES) {
                item {
                    SectionHeader(
                        title = "Key Rules",
                        onViewAllClick = { /* TODO */ }
                    )
                }

                items(uiState.rules) { rule ->
                    RuleCard(
                        rule = rule,
                        onClick = { onRuleClick(rule) },
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
                    )
                }

                item { Spacer(modifier = Modifier.height(24.dp)) }
            }

            // Match Basics Section
            if (uiState.selectedTab == InsightTab.ALL || uiState.selectedTab == InsightTab.BASICS) {
                item {
                    SectionHeader(
                        title = "Match Basics",
                        onViewAllClick = { /* TODO */ }
                    )
                }

                items(uiState.matchBasics) { basic ->
                    MatchBasicCard(
                        matchBasic = basic,
                        onClick = { onBasicClick(basic) },
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
                    )
                }

                item { Spacer(modifier = Modifier.height(24.dp)) }
            }

            // Interesting Facts Button
            item {
                Button(
                    onClick = onInterestingFactsClick,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .height(52.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = SelectionPurple
                    ),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        "Interesting Facts",
                        style = MaterialTheme.typography.bodyLarge.copy(
                            fontWeight = FontWeight.Bold
                        )
                    )
                }
            }

            item { Spacer(modifier = Modifier.height(80.dp)) }
        }
    }
}

@Composable
fun InsightTabRow(
    selectedTab: InsightTab,
    onTabSelected: (InsightTab) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        InsightTab.entries.forEach { tab ->
            InsightTabItem(
                tab = tab,
                isSelected = tab == selectedTab,
                onClick = { onTabSelected(tab) },
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
fun InsightTabItem(
    tab: InsightTab,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .height(40.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(
                if (isSelected) SelectionPurple
                else MaterialTheme.colorScheme.surface
            )
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = tab.name.lowercase().replaceFirstChar { it.uppercase() },
            style = MaterialTheme.typography.bodyMedium.copy(
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
            ),
            color = if (isSelected) Color.White
            else MaterialTheme.colorScheme.onSurface
        )
    }
}

@Composable
fun SectionHeader(
    title: String,
    onViewAllClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.headlineMedium.copy(
                fontWeight = FontWeight.Bold
            ),
            color = MaterialTheme.colorScheme.onSurface
        )

        Text(
            text = "View All",
            style = MaterialTheme.typography.labelMedium,
            color = SelectionPurple,
            modifier = Modifier.clickable(onClick = onViewAllClick)
        )
    }
}

@Composable
fun VenueCard(
    venue: VenueDisplay,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .width(280.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(MaterialTheme.colorScheme.surface)
            .clickable(onClick = onClick)
            .padding(12.dp)
    ) {
        // Venue Image Placeholder
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(MaterialTheme.colorScheme.surfaceVariant),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "🏟️",
                style = MaterialTheme.typography.displayMedium
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = venue.name,
            style = MaterialTheme.typography.titleLarge.copy(
                fontWeight = FontWeight.Bold
            ),
            color = MaterialTheme.colorScheme.onSurface
        )

        Text(
            text = venue.location,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = venue.description,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 2
        )

        Spacer(modifier = Modifier.height(12.dp))

        Box(
            modifier = Modifier
                .background(
                    color = SelectionPurple.copy(alpha = 0.2f),
                    shape = RoundedCornerShape(4.dp)
                )
                .padding(horizontal = 8.dp, vertical = 4.dp)
        ) {
            Text(
                text = "Capacity: ${venue.capacity}",
                style = MaterialTheme.typography.labelSmall.copy(
                    fontWeight = FontWeight.Bold
                ),
                color = SelectionPurple
            )
        }
    }
}

@Composable
fun RuleCard(
    rule: RuleDisplay,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .background(MaterialTheme.colorScheme.surface)
            .clickable(onClick = onClick)
            .padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Icon placeholder
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(SelectionPurple.copy(alpha = 0.2f)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "📜",
                style = MaterialTheme.typography.titleMedium
            )
        }

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = rule.name,
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold
                ),
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = rule.description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun MatchBasicCard(
    matchBasic: MatchBasicDisplay,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .background(MaterialTheme.colorScheme.surface)
            .clickable(onClick = onClick)
            .padding(16.dp)
    ) {
        Text(
            text = matchBasic.formatName,
            style = MaterialTheme.typography.titleLarge.copy(
                fontWeight = FontWeight.Bold
            ),
            color = MaterialTheme.colorScheme.onSurface
        )

        Text(
            text = matchBasic.description,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(8.dp))

        matchBasic.points.forEach { point ->
            Row(
                modifier = Modifier.padding(vertical = 2.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "•",
                    style = MaterialTheme.typography.bodySmall,
                    color = SelectionPurple
                )
                Text(
                    text = point,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Preview(
    name = "Insight Centre Screen – Dark",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES

)
@Composable
fun InsightCentreScreenPreview() {
    var selectedTab by remember { mutableStateOf(InsightTab.ALL) }  // ✅ ADD THIS LINE

    val previewState = InsightCentreUiState(
        selectedTab = selectedTab,  // ✅ CHANGE: InsightTab.ALL → selectedTab
        venues = InsightDummyData.venues,
        rules = InsightDummyData.rules,
        matchBasics = InsightDummyData.matchBasics
    )

    CommentaryBoxTheme {
        InsightCentreScreenContent(
            uiState = previewState,
            onNavigateBack = {},
            onTabSelected = { selectedTab = it },  // ✅ CHANGE: {} → { selectedTab = it }
            onVenueClick = {},
            onRuleClick = {},
            onBasicClick = {},
            onInterestingFactsClick = {}
        )
    }
}
