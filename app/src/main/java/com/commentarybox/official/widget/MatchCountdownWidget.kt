package com.commentarybox.official.widget

import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import androidx.compose.runtime.Composable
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
import androidx.glance.layout.height
import androidx.glance.layout.padding
import androidx.glance.layout.size
import androidx.glance.layout.width
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import com.commentarybox.official.MainActivity
import java.util.Locale

class MatchCountdownWidget : GlanceAppWidget() {
    override suspend fun provideGlance(context: Context, id: GlanceId) {
        val matches = WidgetRepository.getUpcomingMatches(1)
        val match = matches.firstOrNull()
        
        val bitmap1 = match?.team1FlagUrl?.let { WidgetImageLoader.loadBitmap(it) }
        val bitmap2 = match?.team2FlagUrl?.let { WidgetImageLoader.loadBitmap(it) }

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
                        text = "No upcoming matches",
                        style = TextStyle(
                            color = ColorProvider(day = Color.White, night = Color.White),
                            fontSize = 14.sp
                        )
                    )
                } else {
                    Column(
                        modifier = GlanceModifier.fillMaxSize().padding(8.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "NEXT MATCH",
                            style = TextStyle(
                                color = ColorProvider(day = Color.White, night = Color.White),
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold
                            )
                        )

                        Spacer(modifier = GlanceModifier.height(12.dp))

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            TeamLogoItem(bitmap1, match.team1Code)
                            Spacer(modifier = GlanceModifier.width(16.dp))
                            Text(
                                text = "vs",
                                style = TextStyle(
                                    color = ColorProvider(day = Color.White, night = Color.White),
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            )
                            Spacer(modifier = GlanceModifier.width(16.dp))
                            TeamLogoItem(bitmap2, match.team2Code)
                        }

                        Spacer(modifier = GlanceModifier.height(12.dp))

                        val diffMs = match.startTimeMs - System.currentTimeMillis()
                        val countdownText = if (diffMs > 0) {
                            val totalSeconds = diffMs / 1000
                            val hours = totalSeconds / 3600
                            val minutes = (totalSeconds % 3600) / 60
                            val seconds = totalSeconds % 60
                            String.format(Locale.getDefault(), "%d:%02d:%02d", hours, minutes, seconds)
                        } else {
                            "LIVE NOW"
                        }

                        Row(verticalAlignment = Alignment.Bottom, modifier = GlanceModifier.padding(horizontal = 4.dp)) {
                            Text(
                                text = "in ",
                                style = TextStyle(
                                    color = ColorProvider(day = Color.White, night = Color.White),
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold
                                ),
                                modifier = GlanceModifier.padding(bottom = 2.dp)
                            )
                            Text(
                                text = countdownText,
                                style = TextStyle(
                                    color = ColorProvider(day = Color.White, night = Color.White),
                                    fontSize = 24.sp,
                                    fontWeight = FontWeight.Bold,
                                    fontStyle = androidx.glance.text.FontStyle.Italic
                                ),
                                maxLines = 1
                            )
                        }
                    }
                }
            }
        }
    }

    @Composable
    private fun TeamLogoItem(bitmap: Bitmap?, code: String) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(
                modifier = GlanceModifier.size(40.dp),
                contentAlignment = Alignment.Center
            ) {
                if (bitmap != null) {
                    Image(
                        provider = ImageProvider(bitmap),
                        contentDescription = null,
                        modifier = GlanceModifier.size(38.dp)
                    )
                }
            }
            Text(
                text = code,
                style = TextStyle(
                    color = ColorProvider(day = Color.White, night = Color.White),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
            )
        }
    }
}
