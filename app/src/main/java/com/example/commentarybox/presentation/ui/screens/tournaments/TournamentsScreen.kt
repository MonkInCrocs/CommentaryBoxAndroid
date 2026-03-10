package com.example.commentarybox.presentation.ui.screens.tournaments

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.SportsScore
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.commentarybox.presentation.ui.screens.rankings.SegmentedControl
import com.example.commentarybox.presentation.ui.theme.RacingSansOne
import com.example.commentarybox.presentation.ui.theme.Sansation

@Composable
fun TournamentsScreen(
    upcomingMatches: List<MatchUiModel>,
    previousMatches: List<MatchUiModel>,
    pointsTables: List<PointsTableSection> = emptyList(),
    isLoading: Boolean = false,
    error: String? = null,
    onMatchClick: (Int) -> Unit = {}
) {
    var selectedStatus by remember { mutableStateOf(TournamentStatus.PREVIOUS) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        // App Bar Space
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "TOURNAMENTS",
                fontFamily = Sansation,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                color = Color.White
            )
        }

        Spacer(Modifier.height(8.dp))

        // Status Toggle (Segmented Control)
        SegmentedControl(
            options = listOf("Previous", "Upcoming", "Points Table"),
            selectedIndex = when(selectedStatus) {
                TournamentStatus.PREVIOUS -> 0
                TournamentStatus.UPCOMING -> 1
                else -> 2
            },
            onSelect = { index ->
                selectedStatus = when(index) {
                    0 -> TournamentStatus.PREVIOUS
                    1 -> TournamentStatus.UPCOMING
                    else -> TournamentStatus.POINTS_TABLE
                }
            }
        )

        Spacer(Modifier.height(16.dp))

        // Surface any fetch error on-screen (helps debugging without Logcat)
        if (error != null) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                color = Color(0xFFB00020).copy(alpha = 0.15f),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    text = "Error: $error",
                    color = Color(0xFFCF6679),
                    fontFamily = Sansation,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(12.dp)
                )
            }
            Spacer(Modifier.height(8.dp))
        }

        if (isLoading) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = Color(0xFFF9EA32))
            }
        } else {
            when (selectedStatus) {
                TournamentStatus.PREVIOUS -> {
                    if (previousMatches.isEmpty()) {
                        EmptyMatchesState(message = "No previous matches available")
                    } else {
                        MatchesTab(matches = previousMatches, onMatchClick = onMatchClick)
                    }
                }
                TournamentStatus.UPCOMING -> {
                    if (upcomingMatches.isEmpty()) {
                        EmptyMatchesState(message = "No upcoming matches scheduled")
                    } else {
                        MatchesTab(matches = upcomingMatches, onMatchClick = onMatchClick)
                    }
                }
                TournamentStatus.POINTS_TABLE -> {
                    PointsTableView(pointsTables)
                }
                else -> {}
            }
        }
    }
}

@Composable
private fun EmptyMatchesState(message: String) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(
                imageVector = Icons.Outlined.SportsScore,
                contentDescription = null,
                tint = Color.White.copy(alpha = 0.3f),
                modifier = Modifier.size(64.dp)
            )
            Spacer(Modifier.height(16.dp))
            Text(
                text = message,
                fontFamily = Sansation,
                fontSize = 16.sp,
                color = Color.White.copy(alpha = 0.5f),
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun CategoryChips(
    selected: TournamentCategory,
    onSelected: (TournamentCategory) -> Unit
) {
    LazyRow(
        modifier = Modifier.padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        items(TournamentCategory.entries) { category ->
            FilterChip(
                selected = category == selected,
                onClick = { onSelected(category) },
                label = {
                    Text(
                        text = category.name.replace("_", " "),
                        fontFamily = Sansation,
                        fontWeight = FontWeight.Medium
                    )
                },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = Color(0xFFF9EA32),
                    selectedLabelColor = Color.Black,
                    containerColor = Color.White.copy(alpha = 0.05f),
                    labelColor = Color.White
                ),
                border = null,
                shape = RoundedCornerShape(12.dp)
            )
        }
    }
}

@Composable
private fun TournamentsList(
    tournaments: List<TournamentUi>,
    category: TournamentCategory,
    onTournamentClick: (String) -> Unit
) {
    val filtered = tournaments.filter {
        category == TournamentCategory.ALL || it.category == category
    }

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(bottom = 24.dp)
    ) {
        items(filtered) { tournament ->
            TournamentCard(tournament) {
                onTournamentClick(tournament.id)
            }
        }
    }
}

@Composable
private fun TournamentCard(
    tournament: TournamentUi,
    onClick: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.05f)),
        modifier = Modifier.fillMaxWidth().height(180.dp).clickable { onClick() }
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Box(
                modifier = Modifier
                    .size(50.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color.White.copy(alpha = 0.1f)),
                contentAlignment = Alignment.Center
            ) {
                // Asset placeholder or logic to load by logoKey
                Text(
                    text = tournament.name.take(1),
                    fontFamily = RacingSansOne,
                    color = Color.White,
                    fontSize = 20.sp
                )
            }
            
            Column {
                Text(
                    text = "${tournament.name} ${tournament.year}",
                    fontFamily = Sansation,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    color = Color.White,
                    maxLines = 2
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = "${tournament.matches} Matches",
                    fontFamily = Sansation,
                    fontSize = 12.sp,
                    color = Color(0xFFF9EA32)
                )
                Text(
                    text = "${tournament.startDate} - ${tournament.endDate}",
                    fontFamily = Sansation,
                    fontSize = 10.sp,
                    color = Color.Gray
                )
            }
        }
    }
}

@Composable
fun PointsTableView(sections: List<PointsTableSection>) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 24.dp)
    ) {
        sections.forEach { section ->
            item {
                Text(
                    text = section.groupName,
                    fontFamily = Sansation,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    color = Color.White,
                    modifier = Modifier.padding(16.dp)
                )
            }
            item {
                PointsTableHeader()
            }
            items(section.standings) { standing ->
                PointsTableRow(standing)
            }
        }
    }
}

@Composable
fun PointsTableHeader() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White.copy(alpha = 0.05f))
            .padding(vertical = 12.dp, horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("Pos", Modifier.weight(0.1f), fontSize = 12.sp, color = Color.Gray, fontFamily = Sansation)
        Text("Team", Modifier.weight(0.35f), fontSize = 12.sp, color = Color.Gray, fontFamily = Sansation)
        Text("Mat", Modifier.weight(0.12f), fontSize = 12.sp, textAlign = TextAlign.Center, color = Color.Gray, fontFamily = Sansation)
        Text("W", Modifier.weight(0.1f), fontSize = 12.sp, textAlign = TextAlign.Center, color = Color.Gray, fontFamily = Sansation)
        Text("L", Modifier.weight(0.1f), fontSize = 12.sp, textAlign = TextAlign.Center, color = Color.Gray, fontFamily = Sansation)
        Text("Pts", Modifier.weight(0.12f), fontSize = 12.sp, textAlign = TextAlign.Center, color = Color.Gray, fontFamily = Sansation)
        Text("NRR", Modifier.weight(0.15f), fontSize = 12.sp, textAlign = TextAlign.End, color = Color.Gray, fontFamily = Sansation)
    }
}

@Composable
fun PointsTableRow(standing: TeamStandingUiModel) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp, horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(standing.position.toString(), Modifier.weight(0.1f), color = Color.White, fontSize = 14.sp, fontFamily = RacingSansOne)
        Text(standing.teamShortName, Modifier.weight(0.35f), color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Bold, fontFamily = Sansation)
        Text(standing.matches.toString(), Modifier.weight(0.12f), textAlign = TextAlign.Center, color = Color.White, fontSize = 14.sp, fontFamily = Sansation)
        Text(standing.wins.toString(), Modifier.weight(0.1f), textAlign = TextAlign.Center, color = Color.White, fontSize = 14.sp, fontFamily = Sansation)
        Text(standing.losses.toString(), Modifier.weight(0.1f), textAlign = TextAlign.Center, color = Color.White, fontSize = 14.sp, fontFamily = Sansation)
        Text(standing.points.toString(), Modifier.weight(0.12f), textAlign = TextAlign.Center, color = Color(0xFFF9EA32), fontSize = 14.sp, fontWeight = FontWeight.Bold, fontFamily = RacingSansOne)
        Text(standing.netRunRate, Modifier.weight(0.15f), textAlign = TextAlign.End, color = Color.White, fontSize = 13.sp, fontFamily = Sansation)
    }
    HorizontalDivider(color = Color.White.copy(alpha = 0.05f), modifier = Modifier.padding(horizontal = 16.dp))
}
