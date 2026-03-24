package com.commentarybox.official.presentation.ui.screens.matchdetails.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.commentarybox.official.domain.models.BattingStat
import com.commentarybox.official.domain.models.BowlingStat
import com.commentarybox.official.presentation.ui.theme.Sansation
import com.commentarybox.official.presentation.ui.theme.AppYellow

@Composable
fun BatsmanTableView(batsmen: List<BattingStat>) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .background(Color(0xFF161616), RoundedCornerShape(24.dp))
            .border(1.dp, AppYellow, RoundedCornerShape(24.dp))
            .clip(RoundedCornerShape(24.dp))
            .padding(20.dp)
    ) {
        // Header
        Row(
            modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Batter",
                modifier = Modifier.weight(1f),
                style = MaterialTheme.typography.labelSmall.copy(
                    fontFamily = Sansation,
                    color = Color.White.copy(alpha = 0.4f)
                )
            )
            Row(horizontalArrangement = Arrangement.End) {
                StatHeaderText("R", 35.dp)
                StatHeaderText("B", 35.dp)
                StatHeaderText("4s", 30.dp)
                StatHeaderText("6s", 30.dp)
                StatHeaderText("SR", 55.dp)
            }
        }
        
        HorizontalDivider(color = Color.White.copy(alpha = 0.1f))

        for (batsman in batsmen) {
            Column(modifier = Modifier.padding(vertical = 12.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = batsman.player?.name ?: "Unknown",
                        modifier = Modifier.weight(1f),
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontWeight = FontWeight.Bold,
                            fontFamily = Sansation,
                            fontSize = 15.sp,
                            color = Color(0xFF2F80FF)
                        )
                    )
                    Row(horizontalArrangement = Arrangement.End) {
                        StatText("${batsman.runs ?: 0}", 35.dp, FontWeight.Bold)
                        StatText("${batsman.balls ?: 0}", 35.dp, FontWeight.Bold)
                        StatText("${batsman.fours ?: 0}", 30.dp, FontWeight.Bold)
                        StatText("${batsman.sixes ?: 0}", 30.dp, FontWeight.Bold)
                        StatText(String.format("%.2f", batsman.strikeRate ?: 0.0), 55.dp, FontWeight.Bold)
                    }
                }
                Text(
                    text = batsman.status ?: "not out",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontFamily = Sansation,
                        fontSize = 12.sp,
                        color = Color.White.copy(alpha = 0.5f)
                    )
                )
            }
            HorizontalDivider(color = Color.White.copy(alpha = 0.1f))
        }
    }
}

@Composable
fun BowlerTableView(bowlers: List<BowlingStat>) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .background(Color(0xFF161616), RoundedCornerShape(24.dp))
            .border(1.dp, AppYellow, RoundedCornerShape(24.dp))
            .clip(RoundedCornerShape(24.dp))
            .padding(20.dp)
    ) {
        // Header
        Row(
            modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Bowler",
                modifier = Modifier.weight(1f),
                style = MaterialTheme.typography.labelSmall.copy(
                    fontFamily = Sansation,
                    color = Color.White.copy(alpha = 0.4f)
                )
            )
            Row(horizontalArrangement = Arrangement.End) {
                StatHeaderText("O", 35.dp)
                StatHeaderText("M", 25.dp)
                StatHeaderText("R", 30.dp)
                StatHeaderText("W", 25.dp)
                StatHeaderText("NB", 25.dp)
                StatHeaderText("WD", 30.dp)
                StatHeaderText("ECO", 45.dp)
            }
        }
        
        HorizontalDivider(color = Color.White.copy(alpha = 0.1f))

        for (bowler in bowlers) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = bowler.player?.name ?: "Unknown",
                    modifier = Modifier.weight(1f),
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontWeight = FontWeight.Bold,
                        fontFamily = Sansation,
                        fontSize = 15.sp,
                        color = Color(0xFF2F80FF)
                    )
                )
                Row(horizontalArrangement = Arrangement.End) {
                    StatText(String.format("%.1f", bowler.overs ?: 0.0), 35.dp, FontWeight.Bold)
                    StatText("${bowler.maidens ?: 0}", 25.dp, FontWeight.Bold)
                    StatText("${bowler.runs ?: 0}", 30.dp, FontWeight.Bold)
                    StatText("${bowler.wickets ?: 0}", 25.dp, FontWeight.Bold)
                    StatText("${bowler.nb ?: 0}", 25.dp, FontWeight.Bold)
                    StatText("${bowler.wd ?: 0}", 30.dp, FontWeight.Bold)
                    StatText(String.format("%.2f", bowler.eco ?: 0.0), 45.dp, FontWeight.Bold)
                }
            }
            HorizontalDivider(color = Color.White.copy(alpha = 0.1f))
        }
    }
}

@Composable
private fun StatHeaderText(text: String, width: androidx.compose.ui.unit.Dp) {
    Text(
        text = text,
        modifier = Modifier.width(width),
        textAlign = TextAlign.End,
        style = MaterialTheme.typography.labelSmall.copy(
            fontFamily = Sansation,
            color = Color.White.copy(alpha = 0.4f)
        )
    )
}

@Composable
private fun StatText(text: String, width: androidx.compose.ui.unit.Dp, fontWeight: FontWeight = FontWeight.Normal) {
    Text(
        text = text,
        modifier = Modifier.width(width),
        textAlign = TextAlign.End,
        style = MaterialTheme.typography.bodyMedium.copy(
            fontWeight = fontWeight,
            fontSize = 13.sp,
            fontFamily = Sansation
        ),
        color = Color.White
    )
}
