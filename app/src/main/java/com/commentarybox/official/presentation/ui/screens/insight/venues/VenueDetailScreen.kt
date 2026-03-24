package com.commentarybox.official.presentation.ui.screens.insight.venues

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.commentarybox.official.domain.models.Venue
import com.commentarybox.official.presentation.ui.theme.CommentaryBoxTheme
import com.commentarybox.official.presentation.ui.theme.SelectionPurple

@Composable
fun VenueDetailScreen(
    venue: Venue,
    onNavigateBack: () -> Unit
) {
    VenueDetailScreenContent(
        venue = venue,
        onNavigateBack = onNavigateBack
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VenueDetailScreenContent(
    venue: Venue,
    onNavigateBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                modifier = Modifier.statusBarsPadding(),
                title = {
                    Text(
                        venue.name,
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
            // Hero Image
            item {
                VenueHeroImage(venue = venue)
            }

            // Location & Capacity Info
            item {
                VenueInfoCard(venue = venue)
            }

            item { Spacer(modifier = Modifier.height(24.dp)) }

            // About Section
            item {
                SectionHeader(
                    title = "About",
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }

            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        text = venue.description ?: "No description available.",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }

            item { Spacer(modifier = Modifier.height(24.dp)) }

            // Stats Section
            item {
                SectionHeader(
                    title = "Venue Statistics",
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }

            item {
                VenueStatsGrid(venueName = venue.name)
            }

            item { Spacer(modifier = Modifier.height(24.dp)) }

            // Famous Matches Section
            item {
                SectionHeader(
                    title = "Famous Matches",
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }

            items(getFamousMatches(venue.name)) { match ->
                FamousMatchCard(
                    match = match,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
                )
            }

            item { Spacer(modifier = Modifier.height(80.dp)) }
        }
    }
}

@Composable
fun VenueHeroImage(
    venue: Venue,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(200.dp)
            .background(MaterialTheme.colorScheme.surfaceVariant),
        contentAlignment = Alignment.Center
    ) {
        // Background gradient
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    androidx.compose.ui.graphics.Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFF1A1A1A),
                            Color(0xFF2C2C2C)
                        )
                    )
                )
        )

        // Stadium emoji placeholder
        Text(
            text = "🏟️",
            style = MaterialTheme.typography.displayLarge,
            fontSize = MaterialTheme.typography.displayLarge.fontSize * 2
        )
    }
}

@Composable
fun VenueInfoCard(
    venue: Venue,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = SelectionPurple.copy(alpha = 0.15f)
        ),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Location
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "📍 Location",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "${venue.city ?: "Unknown City"}, ${venue.country ?: "Unknown Country"}",
                    style = MaterialTheme.typography.bodyLarge.copy(
                        fontWeight = FontWeight.Bold
                    ),
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            // Capacity Badge
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = SelectionPurple
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Capacity",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White
                    )

                    Text(
                        text = venue.capacity?.toString() ?: "N/A",
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.Bold
                        ),
                        color = Color.White
                    )
                }
            }
        }
    }
}

@Composable
fun SectionHeader(
    title: String,
    modifier: Modifier = Modifier
) {
    Text(
        text = title,
        style = MaterialTheme.typography.headlineMedium.copy(
            fontWeight = FontWeight.Bold
        ),
        color = MaterialTheme.colorScheme.onBackground,
        modifier = modifier
    )
}

@Composable
fun VenueStatsGrid(
    venueName: String,
    modifier: Modifier = Modifier
) {
    val stats = getVenueStats(venueName)

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        stats.chunked(2).forEach { rowStats ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                rowStats.forEach { stat ->
                    StatCard(
                        stat = stat,
                        modifier = Modifier.weight(1f)
                    )
                }
                // Fill empty space if odd number
                if (rowStats.size == 1) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
fun StatCard(
    stat: VenueStat,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = stat.value,
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontWeight = FontWeight.Bold
                ),
                color = SelectionPurple
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = stat.label,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun FamousMatchCard(
    match: FamousMatch,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            // Match title
            Text(
                text = match.title,
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold
                ),
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(4.dp))

            // Date
            Text(
                text = match.date,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Highlight
            Surface(
                color = SelectionPurple.copy(alpha = 0.15f),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    text = match.highlight,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(12.dp)
                )
            }
        }
    }
}

// Data classes
data class VenueStat(
    val label: String,
    val value: String
)

data class FamousMatch(
    val title: String,
    val date: String,
    val highlight: String
)

// Helper functions
fun getVenueStats(venueName: String): List<VenueStat> {
    return when {
        venueName.contains("Wankhede", ignoreCase = true) -> listOf(
            VenueStat("Matches Played", "234"),
            VenueStat("First Match", "1975"),
            VenueStat("Highest Score", "397/5"),
            VenueStat("Avg 1st Innings", "276")
        )
        venueName.contains("Eden", ignoreCase = true) -> listOf(
            VenueStat("Matches Played", "342"),
            VenueStat("First Match", "1934"),
            VenueStat("Highest Score", "413/5"),
            VenueStat("Avg 1st Innings", "267")
        )
        venueName.contains("Lord's", ignoreCase = true) -> listOf(
            VenueStat("Matches Played", "456"),
            VenueStat("First Match", "1884"),
            VenueStat("Highest Score", "729/6"),
            VenueStat("Avg 1st Innings", "312")
        )
        else -> listOf(
            VenueStat("Matches Played", "150"),
            VenueStat("First Match", "1990"),
            VenueStat("Highest Score", "350/4"),
            VenueStat("Avg 1st Innings", "265")
        )
    }
}

fun getFamousMatches(venueName: String): List<FamousMatch> {
    return when {
        venueName.contains("Wankhede", ignoreCase = true) -> listOf(
            FamousMatch(
                title = "2011 World Cup Final",
                date = "April 2, 2011",
                highlight = "India defeated Sri Lanka to win the World Cup after 28 years"
            ),
            FamousMatch(
                title = "Sachin's Last Test",
                date = "November 16, 2013",
                highlight = "Sachin Tendulkar's emotional farewell to international cricket"
            ),
            FamousMatch(
                title = "India vs England ODI",
                date = "January 19, 2013",
                highlight = "Rohit Sharma's maiden ODI double century (209)"
            )
        )
        venueName.contains("Eden", ignoreCase = true) -> listOf(
            FamousMatch(
                title = "India vs Australia Test",
                date = "March 16, 2001",
                highlight = "VVS Laxman's 281 and Rahul Dravid's 180 in epic comeback"
            ),
            FamousMatch(
                title = "1987 World Cup Final",
                date = "November 8, 1987",
                highlight = "Australia won their first World Cup title"
            ),
            FamousMatch(
                title = "Day-Night Test",
                date = "November 22, 2019",
                highlight = "India's first-ever pink ball Test match"
            )
        )
        venueName.contains("Lord's", ignoreCase = true) -> listOf(
            FamousMatch(
                title = "2019 World Cup Final",
                date = "July 14, 2019",
                highlight = "England won their first World Cup in dramatic super over"
            ),
            FamousMatch(
                title = "Ashes 2005",
                date = "September 12, 2005",
                highlight = "England regained the Ashes after 18 years"
            ),
            FamousMatch(
                title = "Botham's Ashes",
                date = "August 30, 1981",
                highlight = "Ian Botham's match-winning century in Ashes series"
            )
        )
        else -> listOf(
            FamousMatch(
                title = "Historic Match",
                date = "2015",
                highlight = "Memorable cricket moment at this venue"
            )
        )
    }
}

@Preview(
    name = "Venue Detail – Dark",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun VenueDetailScreenPreview() {
    val previewVenue = Venue(
        id = 1,
        name = "Wankhede Stadium",
        city = "Mumbai",
        country = "India",
        description = "Historic venue known for hosting the 2011 Cricket World Cup Final where India defeated Sri Lanka. Also the venue for Sachin Tendulkar's emotional farewell match.",
        capacity = 33108
    )

    CommentaryBoxTheme {
        VenueDetailScreenContent(
            venue = previewVenue,
            onNavigateBack = {}
        )
    }
}
