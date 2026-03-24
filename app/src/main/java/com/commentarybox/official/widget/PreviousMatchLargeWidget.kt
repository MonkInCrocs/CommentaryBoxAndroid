package com.commentarybox.official.widget

import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.Image
import androidx.glance.ImageProvider
import androidx.glance.action.clickable
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.action.actionStartActivity
import androidx.glance.appwidget.cornerRadius
import androidx.glance.appwidget.provideContent
import androidx.glance.background
import androidx.glance.color.ColorProvider
import androidx.glance.layout.Alignment
import androidx.glance.layout.Box
import androidx.glance.layout.Column
import androidx.glance.layout.Row
import androidx.glance.layout.Spacer
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.fillMaxWidth
import androidx.glance.layout.height
import androidx.glance.layout.padding
import androidx.glance.layout.size
import androidx.glance.layout.width
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.LocalSize
import androidx.glance.appwidget.SizeMode
import com.commentarybox.official.MainActivity

class PreviousMatchLargeWidget : GlanceAppWidget() {
    override val sizeMode: SizeMode = SizeMode.Exact

    override suspend fun provideGlance(context: Context, id: GlanceId) {
        val matchesResult = runCatching { WidgetRepository.getPreviousMatches(3) }
        val matches = matchesResult.getOrDefault(emptyList())
        val errorMsg = matchesResult.exceptionOrNull()?.message

        val bitmaps = matches.flatMap { listOf(it.team1FlagUrl, it.team2FlagUrl) }
            .distinct()
            .associateWith { WidgetImageLoader.loadBitmap(it) }

        provideContent {
            val darkBg = Color(0xFF161618)
            val appYellow = Color(0xFFF9EA32)

            Box(
                modifier = GlanceModifier
                    .fillMaxSize()
                    .background(darkBg)
                    .cornerRadius(16.dp)
                    .clickable(actionStartActivity(Intent(context, MainActivity::class.java))),
                contentAlignment = Alignment.Center
            ) {
                val size = LocalSize.current
                val availableHeight = size.height
                val availableWidth = size.width

                // Estimate capacity: Header ~ 30dp, Match Row ~ 90dp
                val maxItems = ((availableHeight.value - 30) / 90).toInt().coerceAtMost(3).coerceAtLeast(1)
                val visibleMatches = matches.take(maxItems)

                Column(
                    modifier = GlanceModifier.fillMaxSize().padding(horizontal = 12.dp, vertical = 8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    if (availableHeight.value > 100) {
                        Text(
                            text = if (availableWidth.value < 150) "RESULTS" else "PREVIOUS MATCHES",
                            style = TextStyle(
                                color = ColorProvider(day = Color.White, night = Color.White),
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold
                            ),
                            modifier = GlanceModifier.padding(bottom = 8.dp)
                        )
                    }

                    if (visibleMatches.isEmpty()) {
                        Box(modifier = GlanceModifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            Text(
                                text = if (errorMsg != null) "Error" else "No data",
                                style = TextStyle(color = ColorProvider(day = Color.Gray, night = Color.Gray), fontSize = 10.sp)
                            )
                        }
                    } else {
                        visibleMatches.forEachIndexed { index, match ->
                            PreviousMatchRow(match, bitmaps[match.team1FlagUrl], bitmaps[match.team2FlagUrl], appYellow, isCompact = availableWidth.value < 200)
                            if (index < visibleMatches.size - 1) {
                                Box(
                                    modifier = GlanceModifier
                                        .fillMaxWidth()
                                        .height(1.dp)
                                        .background(Color.Gray.copy(alpha = 0.2f))
                                ) {}
                                Spacer(modifier = GlanceModifier.height(4.dp))
                            }
                        }
                    }
                }
            }
        }
    }

    @androidx.compose.runtime.Composable
    private fun PreviousMatchRow(match: WidgetPreviousMatch, t1Bitmap: Bitmap?, t2Bitmap: Bitmap?, appYellow: Color, isCompact: Boolean = false) {
        Column(
            modifier = GlanceModifier.fillMaxWidth().padding(vertical = if (isCompact) 4.dp else 6.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Row 1: Flags
            Row(modifier = GlanceModifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                MiniLogo(t1Bitmap)
                Spacer(modifier = GlanceModifier.defaultWeight())
                MiniLogo(t2Bitmap)
            }

            // Row 2: Team Codes
            Row(modifier = GlanceModifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = match.team1Code,
                    style = TextStyle(
                        color = ColorProvider(day = Color.White, night = Color.White),
                        fontSize = if (isCompact) 14.sp else 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                )
                Spacer(modifier = GlanceModifier.defaultWeight())
                Text(
                    text = match.team2Code,
                    style = TextStyle(
                        color = ColorProvider(day = Color.White, night = Color.White),
                        fontSize = if (isCompact) 14.sp else 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                )
            }

            // Row 3: Scores
            Row(modifier = GlanceModifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = match.team1Score,
                    maxLines = 1,
                    style = TextStyle(
                        color = ColorProvider(day = Color.LightGray, night = Color.LightGray),
                        fontSize = if (isCompact) 9.sp else 10.sp,
                        fontStyle = androidx.glance.text.FontStyle.Italic
                    )
                )
                Spacer(modifier = GlanceModifier.defaultWeight())
                Text(
                    text = match.team2Score,
                    maxLines = 1,
                    style = TextStyle(
                        color = ColorProvider(day = Color.LightGray, night = Color.LightGray),
                        fontSize = if (isCompact) 9.sp else 10.sp,
                        fontStyle = androidx.glance.text.FontStyle.Italic
                    )
                )
            }

            // Row 4: Winner
            Text(
                text = if (match.winnerCode != null) "Winner: ${match.winnerCode}" else "No Result",
                style = TextStyle(
                    color = ColorProvider(day = Color.White, night = Color.White),
                    fontSize = if (isCompact) 10.sp else 12.sp,
                    fontWeight = FontWeight.Bold
                )
            )
        }
    }

    @androidx.compose.runtime.Composable
    private fun MiniLogo(bitmap: Bitmap?) {
        Box(
            modifier = GlanceModifier.size(24.dp),
            contentAlignment = Alignment.Center
        ) {
            if (bitmap != null) {
                Image(
                    provider = ImageProvider(bitmap),
                    contentDescription = null,
                    modifier = GlanceModifier.size(22.dp)
                )
            }
        }
    }
}
