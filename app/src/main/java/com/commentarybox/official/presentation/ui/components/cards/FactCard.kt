package com.commentarybox.official.presentation.ui.components.cards

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.decode.SvgDecoder
import coil.request.ImageRequest
import com.commentarybox.official.R
import com.commentarybox.official.presentation.ui.screens.insight.facts.FactCategory
import com.commentarybox.official.presentation.ui.screens.insight.facts.InterestingFactDisplay
import com.commentarybox.official.presentation.ui.theme.AppYellow
import com.commentarybox.official.presentation.ui.theme.DarkSurface
import com.commentarybox.official.presentation.ui.theme.OnDark
import com.commentarybox.official.presentation.ui.theme.Sansation
import com.commentarybox.official.presentation.ui.utils.svgGradient

@Composable
fun FactCard(
    fact: InterestingFactDisplay,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .aspectRatio(0.85f),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF1A1A1A) // Slightly lighter than pure black for depth
        ),
        border = BorderStroke(1.dp, AppYellow)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Large Gradient Icon at the top
            Box(
                modifier = Modifier
                    .weight(1.4f)
                    .fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                SvgIcon(
                    rawResourceId = getCategoryRawIcon(fact.category),
                    modifier = Modifier.size(150.dp)
                )
            }

            // Fact text in the middle
            Text(
                text = fact.factText,
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold,
                    lineHeight = 28.sp,
                    fontFamily = Sansation
                ),
                color = OnDark,
                textAlign = TextAlign.Center,
                modifier = Modifier.weight(1.1f)
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Category tag at the bottom
            Surface(
                color = Color(0xFF153344), // Dark bluish tag background
                shape = CircleShape
            ) {
                Text(
                    text = fact.category.displayName,
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp),
                    style = MaterialTheme.typography.labelLarge.copy(
                        fontWeight = FontWeight.Bold,
                        fontFamily = Sansation
                    ),
                    color = Color(0xFF00BFFF) // Light blue text
                )
            }
        }
    }
}

@Composable
private fun SvgIcon(
    rawResourceId: Int,
    modifier: Modifier = Modifier
) {
    AsyncImage(
        model = ImageRequest.Builder(LocalContext.current)
            .data(rawResourceId)
            .decoderFactory(SvgDecoder.Factory())
            .build(),
        contentDescription = null,
        modifier = modifier.svgGradient(rawResourceId)
    )
}

private fun getCategoryRawIcon(category: FactCategory): Int {
    return when (category) {
        FactCategory.FAMOUS_RECORD -> R.raw.asset_famous_records
        FactCategory.PLAYER_NICKNAME -> R.raw.asset_legends
        FactCategory.WORLD_CUP -> R.raw.asset_world_cup
        FactCategory.IPL -> R.raw.asset_ipl
        FactCategory.MINI_CHALLENGES -> R.raw.asset_mini_challenges
        FactCategory.RULES -> R.raw.asset_rules
        FactCategory.STADIUM -> R.raw.asset_stadium
        FactCategory.TEAM -> R.raw.asset_team
        FactCategory.EQUIPMENT_TERMINOLOGY -> R.raw.asset_equipment
        FactCategory.UNIQUE_RECORD -> R.raw.asset_unique
        FactCategory.FACTS -> R.raw.asset_fast_facts
        FactCategory.BOWLING -> R.raw.asset_bowling
        FactCategory.BATTING -> R.raw.asset_batting
        FactCategory.PLAYER_STATS -> R.raw.asset_player
        FactCategory.COMPARISON -> R.raw.asset_compare
        FactCategory.HISTORICAL_RULES -> R.raw.asset_historic
        FactCategory.INTERNATIONAL -> R.raw.asset_national_teams
        FactCategory.GENERAL -> R.raw.asset_fast_facts
    }
}
