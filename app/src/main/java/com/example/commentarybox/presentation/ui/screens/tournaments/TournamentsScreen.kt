package com.example.commentarybox.presentation.ui.screens.tournaments

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.commentarybox.presentation.ui.screens.rankings.SegmentedControl

@Composable
fun TournamentsScreen(
    sections: List<TournamentSection>,
    selectedCategory: TournamentCategory,
    onCategorySelected: (TournamentCategory) -> Unit
) {
    var selectedStatus by remember { mutableStateOf(TournamentStatus.LIVE) }
    var selectedYear by remember { mutableStateOf<Int?>(null) }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        TournamentsTopBar()
        Spacer(Modifier.height(12.dp))
        TournamentStatusToggle(
            selected = selectedStatus,
            onSelect = {
                selectedStatus = it
                selectedYear = null
            }
        )
        Spacer(Modifier.height(8.dp))
        CategoryChips(selectedCategory, onCategorySelected)
        TournamentsList(
            sections = sections,
            selectedStatus = selectedStatus,
            selectedCategory = selectedCategory,
            selectedYear = selectedYear,
            onYearSelected = { selectedYear = it }
        )
    }
}

@Composable
private fun TournamentsTopBar() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "TOURNAMENTS",
            color = Color.White,
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp
        )
    }
}


@Composable
private fun TournamentStatusToggle(
    selected: TournamentStatus,
    onSelect: (TournamentStatus) -> Unit
) {
    SegmentedControl(
        options = TournamentStatus.entries.map { it.name },
        selectedIndex = selected.ordinal,
        onSelect = { index ->
            onSelect(TournamentStatus.entries[index])
        }
    )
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
                        fontWeight = FontWeight.Medium
                    )
                }
            )
        }
    }
}

@Composable
private fun TournamentsList(
    sections: List<TournamentSection>,
    selectedStatus: TournamentStatus,
    selectedCategory: TournamentCategory,
    selectedYear: Int?,
    onYearSelected: (Int?) -> Unit
) {
    val section = sections.firstOrNull { it.status == selectedStatus } ?: return
    val categoryFiltered = section.tournaments.filter {
        selectedCategory == TournamentCategory.ALL || it.category == selectedCategory
    }
    LazyColumn(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        if (selectedStatus != TournamentStatus.LIVE) {
            val years = categoryFiltered
                .map { it.year }
                .distinct()
                .sortedDescending()
            if (years.isNotEmpty()) {
                item {
                    YearFilterChip(
                        years = years,
                        selectedYear = selectedYear,
                        onYearSelected = onYearSelected
                    )
                }
            }
        }
        val finalList = categoryFiltered.filter {
            selectedYear == null || it.year == selectedYear
        }
        if (finalList.isNotEmpty()) {
            item { TournamentGrid(finalList) }
        }
    }
}

@Composable
fun YearFilterChip(
    years: List<Int>,
    selectedYear: Int?,
    onYearSelected: (Int?) -> Unit
) {
    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        items(years) { year ->
            FilterChip(
                selected = year == selectedYear,
                onClick = { onYearSelected(year) },
                label = { Text(year.toString()) }
            )
        }
    }
}


@Composable
private fun YearHeader(year: Int) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = year.toString(),
            color = Color.White,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.width(6.dp))
        Icon(
            imageVector = Icons.Default.ChevronRight,
            contentDescription = null,
            tint = Color.Gray
        )
    }
}

@Composable
private fun TournamentGrid(tournaments: List<TournamentUi>) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = Modifier.heightIn(max = 600.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(tournaments) { tournament ->
            TournamentCard(tournament)
        }
    }
}

@Composable
private fun TournamentCard(tournament: TournamentUi) {
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1A1A1A)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color.DarkGray),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = tournament.name,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }
            Text(
                text = "${tournament.name} ${tournament.year}",
                color = Color.White,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = "${tournament.matches} Matches",
                color = Color.White.copy(alpha = 0.7f),
                fontSize = 12.sp
            )
            Text(
                text = "${tournament.startDate} – ${tournament.endDate}",
                color = Color.White.copy(alpha = 0.5f),
                fontSize = 11.sp
            )
        }
    }
}
