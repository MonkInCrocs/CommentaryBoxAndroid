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
import androidx.glance.appwidget.SizeMode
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
import com.commentarybox.official.MainActivity

class PreviousMatchSmallWidget : GlanceAppWidget() {
    override val sizeMode: SizeMode = SizeMode.Exact

    override suspend fun provideGlance(context: Context, id: GlanceId) {
        val matchesResult = runCatching { WidgetRepository.getPreviousMatches(1) }
        val match = matchesResult.getOrNull()?.firstOrNull()
        val errorMsg = matchesResult.exceptionOrNull()?.message

        val team1Bitmap = WidgetImageLoader.loadBitmap(match?.team1FlagUrl)
        val team2Bitmap = WidgetImageLoader.loadBitmap(match?.team2FlagUrl)

        provideContent {
            val darkBg = Color(0xFF161618)

            Box(
                modifier = GlanceModifier
                    .fillMaxSize()
                    .background(darkBg)
                    .cornerRadius(16.dp)
                    .clickable(actionStartActivity(Intent(context, MainActivity::class.java))),
                contentAlignment = Alignment.Center
            ) {
                if (match == null) {
                    Text(
                        text = if (errorMsg != null) "Error: $errorMsg" else "No previous matches",
                        style = TextStyle(color = ColorProvider(day = Color.White, night = Color.White), fontSize = 12.sp)
                    )
                } else {
                    Column(
                        modifier = GlanceModifier.fillMaxSize().padding(8.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Title: PREVIOUS MATCH (Splitted into two lines as per UI)
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = "PREVIOUS",
                                style = TextStyle(
                                    color = ColorProvider(day = Color.White, night = Color.White),
                                    fontSize = 22.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            )
                            Text(
                                text = "MATCH",
                                style = TextStyle(
                                    color = ColorProvider(day = Color.White, night = Color.White),
                                    fontSize = 22.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            )
                        }

                        Spacer(modifier = GlanceModifier.defaultWeight())

                        // Row: [FLAG] vs [FLAG]
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            TeamLogoItem(team1Bitmap, size = 48.dp)
                            Text(
                                text = "vs",
                                style = TextStyle(
                                    color = ColorProvider(day = Color.White, night = Color.White),
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold
                                ),
                                modifier = GlanceModifier.padding(horizontal = 8.dp)
                            )
                            TeamLogoItem(team2Bitmap, size = 48.dp)
                        }

                        Spacer(modifier = GlanceModifier.defaultWeight())

                        // Winner: WINNER: IND (Large, Bold, Italic)
                        Text(
                            text = if (match.winnerCode != null) "WINNER: ${match.winnerCode}" else "NO RESULT",
                            style = TextStyle(
                                color = ColorProvider(day = Color.White, night = Color.White),
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold,
                                fontStyle = androidx.glance.text.FontStyle.Italic
                            )
                        )
                    }
                }
            }
        }
    }

    @androidx.compose.runtime.Composable
    private fun TeamLogoItem(bitmap: Bitmap?, size: androidx.compose.ui.unit.Dp = 32.dp) {
        Box(
            modifier = GlanceModifier.size(size),
            contentAlignment = Alignment.Center
        ) {
            if (bitmap != null) {
                Image(
                    provider = ImageProvider(bitmap),
                    contentDescription = null,
                    modifier = GlanceModifier.size(size - 2.dp)
                )
            }
        }
    }
}
