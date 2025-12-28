package com.example.commentarybox.presentation.ui.screens.tournaments

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.commentarybox.R

@Composable
fun MatchesTab(
    matches: List<MatchUiModel>,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 12.dp)
    ) {
        items(matches) { match ->
            MatchCard(match)
        }
    }
}


@Composable
private fun MatchCard(match: MatchUiModel) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1A1A1A))
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Match ${match.matchNumber}, ${match.venue}",
                fontSize = 12.sp,
                color = Color.Gray
            )
            Spacer(Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                TeamScoreBlock(match.team1)
                Text("VS", fontWeight = FontWeight.Bold, color = Color.White)
                TeamScoreBlock(match.team2, alignEnd = true)
            }
            Spacer(Modifier.height(10.dp))
            Text(
                text = match.resultText ?: "",
                fontSize = 12.sp,
                color = Color(0xFFB0B0B0)
            )
        }
    }
}


@Composable
private fun TeamScoreBlock(
    team: TeamScoreUiModel,
    alignEnd: Boolean = false
) {
    Column(
        horizontalAlignment = if (alignEnd) Alignment.End else Alignment.Start
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            AsyncImage(
                model = team.logoUrl,
                contentDescription = team.shortName,
                modifier = Modifier.size(32.dp),
                placeholder = painterResource(R.drawable.ic_team_placeholder),
                error = painterResource(R.drawable.ic_team_placeholder)
            )
            Spacer(Modifier.width(6.dp))
            Text(
                text = team.shortName,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }
        Spacer(Modifier.height(4.dp))
        Text(
            text = "${team.runs}/${team.wickets}",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )
        Text(
            text = "(${team.overs})",
            fontSize = 11.sp,
            color = Color.Gray
        )
    }
}
