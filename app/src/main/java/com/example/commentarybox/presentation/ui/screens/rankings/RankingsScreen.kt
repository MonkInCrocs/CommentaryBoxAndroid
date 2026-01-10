package com.example.commentarybox.presentation.ui.screens.rankings

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage

@Composable
fun RankingsScreen(
    teams: List<TeamRankingUi>,
    players: List<PlayerRankingUi>,
    selectedFormat: RankingFormat,
    onFormatChange: (RankingFormat) -> Unit
) {
    var selectedType by remember { mutableStateOf(RankingsType.Teams) }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(horizontal = 16.dp)
    ) {
        Spacer(Modifier.height(16.dp))
        Text(
            text = "ICC RANKINGS",
            color = Color.White,
            fontSize = 20.sp,
            modifier = Modifier.align(Alignment.CenterHorizontally),
            fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.height(12.dp))
        RankingsToggle(selected = selectedType, onSelect = { selectedType = it })
        Spacer(Modifier.height(10.dp))
        FormatSelector(selected = selectedFormat, onSelect = onFormatChange)
        Spacer(Modifier.height(16.dp))
        if (selectedType == RankingsType.Teams) {
            // ===== TEAM RANKINGS =====
            HeroTeamCard(teams.firstOrNull())
            Spacer(Modifier.height(16.dp))
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                contentPadding = PaddingValues(bottom = 90.dp)
            ) {
                items(teams.drop(1)) { team ->
                    TeamRankingRow(team)
                }
            }
        } else {
            // ===== PLAYER RANKINGS =====
            var selectedRole by remember { mutableStateOf(PlayerRole.BATSMAN) }
            PlayerRoleSelector(
                selected = selectedRole,
                onSelect = { selectedRole = it }
            )
            Spacer(Modifier.height(16.dp))
            val filteredPlayers = players.filter {
                it.format == selectedFormat && it.role == selectedRole
            }
            if (filteredPlayers.isNotEmpty()) {
                PlayerHeroCard(filteredPlayers.firstOrNull())
                Spacer(Modifier.height(16.dp))
                PlayerRankingList(filteredPlayers)
            }
        }

    }
}

@Composable
private fun RankingsToggle(
    selected: RankingsType,
    onSelect: (RankingsType) -> Unit
) {
    SegmentedControl(
        options = RankingsType.entries.map { it.name },
        selectedIndex = selected.ordinal,
        onSelect = { onSelect(RankingsType.entries[it]) }
    )
}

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
private fun PlayerRoleSelector(
    selected: PlayerRole,
    onSelect: (PlayerRole) -> Unit
) {
    SegmentedControl(
        options = PlayerRole.entries.map {
            when (it) {
                PlayerRole.BATSMAN -> "Batsman"
                PlayerRole.BOWLER -> "Bowler"
                PlayerRole.ALL_ROUNDER -> "All-Rounder"
            }
        },
        selectedIndex = selected.ordinal,
        onSelect = { onSelect(PlayerRole.entries[it]) }
    )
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
private fun PlayerHeroCard(player: PlayerRankingUi?) {
    val nameParts = player?.name?.trim()?.split(" ")
    val firstName = nameParts?.firstOrNull()
    val lastName = nameParts?.drop(1)?.joinToString(" ")
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(190.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(
                Brush.linearGradient(
                    listOf(player?.teamColor ?: Color.White, Color.Black)
                )
            )
            .padding(20.dp)
    ) {
        Column(
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "#${player?.rank}",
                color = Color.White.copy(alpha = 0.8f),
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = firstName?.uppercase() ?: "",
                color = Color.White,
                fontSize = 26.sp,
                fontWeight = FontWeight.ExtraBold,
                lineHeight = 28.sp
            )
            if (lastName!!.isNotEmpty()) {
                Text(
                    text = lastName?.uppercase() ?: "",
                    color = Color.White,
                    fontSize = 26.sp,
                    fontWeight = FontWeight.ExtraBold,
                    lineHeight = 28.sp
                )
            }
            Spacer(Modifier.height(6.dp))
            Text(
                text = player.team,
                color = Color.White.copy(alpha = 0.85f)
            )
            Spacer(Modifier.height(6.dp))
            Text(
                text = "Rating: ${player.points}",
                color = Color.White,
                fontWeight = FontWeight.Medium
            )
        }
        Box(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .size(96.dp)
                .clip(CircleShape)
                .background(Color.White.copy(alpha = 0.15f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.Person,
                contentDescription = "Player Photo",
                tint = Color.White.copy(alpha = 0.9f),
                modifier = Modifier.size(48.dp)
            )
        }
    }
}


@Composable
private fun HeroTeamCard(team: TeamRankingUi?) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(190.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(
                Brush.horizontalGradient(
                    listOf(team?.teamColor ?: Color.White, Color.Black)
                )
            )
            .padding(20.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "#1",
                    color = Color.White,
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Black
                )
                Text(
                    text = team?.teamName?.uppercase() ?: "",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 30.sp,
                    style = MaterialTheme.typography.headlineMedium
                )
                Spacer(Modifier.height(6.dp))
                Text(
                    text = "Rating: ${team?.rating}",
                    color = Color.White.copy(alpha = 0.9f),
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            // Placeholder for image
            Box(
                modifier = Modifier
                    .size(120.dp)
                    .background(Color.Black.copy(alpha = 0.2f), RoundedCornerShape(16.dp)),
                contentAlignment = Alignment.Center
            ) {
                AsyncImage(
                    model = team?.teamLogoKey,
                    contentDescription = null,
                    modifier = Modifier.size(100.dp)
                )
            }
        }
    }
}

@Composable
private fun PlayerRankRow(player: PlayerRankingUi) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF161616))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "#${player.rank}",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.width(36.dp)
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = player.name,
                    color = Color.White,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = player.team,
                    color = player.teamColor,
                    fontSize = 12.sp
                )
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = "${player.points}",
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "PTS",
                    color = Color.White.copy(alpha = 0.6f),
                    fontSize = 11.sp
                )
            }
        }
    }
}

@Composable
private fun PlayerRankingList(players: List<PlayerRankingUi>) {
    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(10.dp),
        contentPadding = PaddingValues(bottom = 90.dp)
    ) {
        items(players.drop(1)) { player ->
            PlayerRankRow(player)
        }
    }
}


@Composable
private fun TeamRankingRow(team: TeamRankingUi) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF121212), RoundedCornerShape(18.dp))
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "#${team.rank}",
            color = Color.White,
            fontWeight = FontWeight.Bold,
            fontSize = 24.sp,
            modifier = Modifier.width(48.dp)
        )
        Column(modifier = Modifier.weight(1f))
        {
            Text(
                text = team.teamName.uppercase(),
                color = team.teamColor,
                fontWeight = FontWeight.SemiBold,
                fontSize = 20.sp
            )
            Text(
                text = "Matches:${team.matches} • Points:${team.points}",
                color = Color.White.copy(alpha = 0.8f),
                fontSize = 12.sp
            )
        }
        Column(horizontalAlignment = Alignment.End) {
            Text(
                text = team.rating.toString(),
                color = Color.White,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
            Text(
                text = "RATING",
                color = Color.White.copy(alpha = 0.6f),
                fontSize = MaterialTheme.typography.labelSmall.fontSize
            )
        }
    }
}
