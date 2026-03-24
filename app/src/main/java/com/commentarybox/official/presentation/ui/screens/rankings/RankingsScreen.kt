package com.commentarybox.official.presentation.ui.screens.rankings

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage

@Composable
fun RankingsScreen(
    teams: List<TeamRankingUi>,
    selectedFormat: RankingFormat,
    onFormatChange: (RankingFormat) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .statusBarsPadding()
            .padding(horizontal = 16.dp)
    ) {
        Spacer(Modifier.height(16.dp))
        
        Text(
            text = "Rankings",
            color = Color.White,
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = com.commentarybox.official.presentation.ui.theme.Sansation
        )
        Spacer(Modifier.height(24.dp))
        
        FormatSelector(selected = selectedFormat, onSelect = onFormatChange)
        Spacer(Modifier.height(24.dp))
        
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(bottom = 90.dp)
        ) {
            items(teams) { team ->
                TeamRankingRow(team)
            }
        }
    }
}

// Removed RankingsToggle as it is no longer in the design

@Composable
fun SegmentedControl(
    options: List<String>,
    selectedIndex: Int,
    onSelect: (Int) -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(44.dp)
            .background(
                color = Color(0xFF1C1C1C),
                shape = RoundedCornerShape(22.dp)
            )
            .padding(4.dp)
    ) {
        Row(modifier = Modifier.fillMaxSize()) {
            options.forEachIndexed { index, text ->
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .padding(horizontal = 4.dp)
                ) {
                    AnimatedSegment(
                        text = text,
                        selected = index == selectedIndex,
                        onClick = { onSelect(index) }
                    )
                }
            }
        }
    }
}

@Composable
private fun FormatSelector(
    selected: RankingFormat,
    onSelect: (RankingFormat) -> Unit
) {
    SegmentedControl(
        options = RankingFormat.entries.map { it.name },
        selectedIndex = selected.ordinal,
        onSelect = { onSelect(RankingFormat.entries[it]) }
    )
}

@Composable
private fun AnimatedSegment(
    text: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    val backgroundColor by animateColorAsState(
        targetValue = if (selected) Color.White else Color.Transparent,
        animationSpec = tween(300),
        label = "bg"
    )

    val textColor by animateColorAsState(
        targetValue = if (selected) Color.Black else Color.White,
        animationSpec = tween(300),
        label = "text"
    )

    val scale by animateFloatAsState(
        targetValue = if (selected) 1.05f else 1f,
        animationSpec = tween(300),
        label = "scale"
    )
    Box(
        modifier = Modifier
            .fillMaxSize()
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .clip(RoundedCornerShape(18.dp))
            .background(backgroundColor)
            .clickable { onClick() }
            .padding(horizontal = 12.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = textColor,
            fontWeight = FontWeight.SemiBold,
            maxLines = 1,
            softWrap = false
        )
    }
}

@Composable
private fun ToggleChip(text: String, selected: Boolean, modifier: Modifier = Modifier) {
    Box(
        modifier = Modifier
            .background(
                if (selected) Color.White else Color.Transparent,
                RoundedCornerShape(16.dp)
            )
            .padding(vertical = 8.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = if (selected) Color.Black else Color.White
        )
    }
}



@Composable
private fun TeamRankingRow(team: TeamRankingUi) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF1E1E1E), RoundedCornerShape(16.dp))
            .border(
                width = 1.dp,
                color = com.commentarybox.official.presentation.ui.theme.AppYellow,
                shape = RoundedCornerShape(16.dp)
            )
            .padding(horizontal = 24.dp, vertical = 20.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Rank
            Text(
                text = team.rank.toString(),
                color = Color.White.copy(alpha = 0.7f),
                fontWeight = FontWeight.Black,
                fontStyle = FontStyle.Italic,
                fontFamily = com.commentarybox.official.presentation.ui.theme.Sansation,
                fontSize = 20.sp,
                modifier = Modifier.width(40.dp) // Fixed width for alignment
            )

            // Flag
            AsyncImage(
                model = team.teamLogoKey,
                contentDescription = "${team.shortName} Flag",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .width(48.dp)
                    .height(32.dp)
            )
            Spacer(Modifier.width(16.dp))

            // Team Code
            Text(
                text = team.shortName.uppercase(),
                color = Color.White,
                fontWeight = FontWeight.SemiBold,
                fontFamily = com.commentarybox.official.presentation.ui.theme.Sansation,
                fontSize = 18.sp,
                modifier = Modifier.weight(1f)
            )

            // Rating
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = team.rating.toString(),
                    color = Color.White,
                    fontWeight = FontWeight.Black,
                    fontStyle = FontStyle.Italic,
                    fontFamily = com.commentarybox.official.presentation.ui.theme.Sansation,
                    fontSize = 22.sp
                )
                Text(
                    text = "rating",
                    color = Color.White.copy(alpha = 0.5f),
                    fontFamily = com.commentarybox.official.presentation.ui.theme.Sansation,
                    fontSize = 10.sp
                )
            }
        }
    }
}
