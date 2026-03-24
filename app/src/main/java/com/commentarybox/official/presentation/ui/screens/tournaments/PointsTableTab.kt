package com.commentarybox.official.presentation.ui.screens.tournaments

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun PointsTableTab(
    table: PointsTableUiModel
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(12.dp)
    ) {
        PointsTableTabHeader()
        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn {
            items(table.standings) { team ->
                PointsRow(team)
            }
        }
    }
}

@Composable
private fun PointsTableTabHeader() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        HeaderText("POS")
        HeaderText("TEAM")
        HeaderText("M")
        HeaderText("W")
        HeaderText("L")
        HeaderText("NR")
        HeaderText("PTS")
        HeaderText("NRR")
    }
}

@Composable
private fun HeaderText(text: String) {
    Text(
        text = text,
        fontSize = 11.sp,
        color = Color.Gray,
        modifier = Modifier.width(32.dp),
        textAlign = TextAlign.Center
    )
}


@Composable
fun PointsRow(team: TeamStandingUiModel) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF1A1A1A)
        )
    ) {
        Row(
            modifier = Modifier
                .padding(vertical = 10.dp, horizontal = 6.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            RowText(team.position.toString())
            RowText(team.teamShortName)
            RowText(team.matches.toString())
            RowText(team.wins.toString())
            RowText(team.losses.toString())
            RowText(team.noResult.toString())
            RowText(team.points.toString())
            RowText(team.netRunRate)
        }
    }
}

@Composable
private fun RowText(text: String) {
    Text(
        text = text,
        fontSize = 12.sp,
        color = Color.White,
        modifier = Modifier.width(32.dp),
        textAlign = TextAlign.Center
    )
}

val previewPointsTable = PointsTableUiModel(
    standings = listOf(
        TeamStandingUiModel(1, "Royal Challengers Bengaluru", "RCB", 14, 9, 4, 1, 19, "+1.23"),
        TeamStandingUiModel(2, "Chennai Super Kings", "CSK", 14, 8, 5, 1, 17, "+0.89"),
        TeamStandingUiModel(3, "Mumbai Indians", "MI", 14, 8, 6, 0, 16, "+0.45"),
        TeamStandingUiModel(4, "Kolkata Knight Riders", "KKR", 14, 7, 6, 1, 15, "+0.32")
    )
)
