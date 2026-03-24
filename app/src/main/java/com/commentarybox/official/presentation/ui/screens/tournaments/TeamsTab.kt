package com.commentarybox.official.presentation.ui.screens.tournaments

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.commentarybox.official.R

@Composable
fun TeamsTab(
    teams: List<TeamUiModel>,
    onTeamClick: (TeamUiModel) -> Unit
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = Modifier
            .fillMaxSize()
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(teams) { team ->
            TeamLogoCard(
                team = team,
                onClick = { onTeamClick(team) }
            )
        }
    }
}

@Composable
fun TeamLogoCard(
    team: TeamUiModel,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF1A1A1A)
        )
    ) {
        Box(
            modifier = Modifier
                .aspectRatio(1f)
                .padding(20.dp),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(team.logo),
                contentDescription = team.name,
                modifier = Modifier.size(100.dp),
                contentScale = ContentScale.Fit
            )
        }
    }
}

val previewTeams = listOf(
    TeamUiModel(1, "Chennai Super Kings", "CSK", R.drawable.csk),
    TeamUiModel(2, "Mumbai Indians", "MI", R.drawable.mi),
    TeamUiModel(3, "Royal Challengers Bengaluru", "RCB", R.drawable.rcb),
    TeamUiModel(4, "Kolkata Knight Riders", "KKR", R.drawable.kkr)
)
