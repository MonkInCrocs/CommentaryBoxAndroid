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
import androidx.glance.layout.height
import androidx.glance.layout.padding
import androidx.glance.layout.size
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import com.commentarybox.official.MainActivity
import androidx.glance.text.FontStyle

class UpcomingMatchSmallWidget : GlanceAppWidget() {
    override val sizeMode: SizeMode = SizeMode.Exact

    override suspend fun provideGlance(context: Context, id: GlanceId) {
        val matches = WidgetRepository.getUpcomingMatches(1)
        val match = matches.firstOrNull()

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
                        text = "No upcoming matches",
                        style = TextStyle(
                            color = ColorProvider(day = Color.White, night = Color.White),
                            fontSize = 14.sp
                        )
                    )
                } else {
                    Column(
                        modifier = GlanceModifier.fillMaxSize().padding(12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "UPCOMING\nMATCH",
                            style = TextStyle(
                                color = ColorProvider(day = Color.White, night = Color.White),
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold,
                                textAlign = androidx.glance.text.TextAlign.Center
                            )
                        )
                        Spacer(modifier = GlanceModifier.height(12.dp))

                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            TeamLogoItem(team1Bitmap)
                            Text(
                                text = "vs",
                                style = TextStyle(
                                    color = ColorProvider(day = Color.White, night = Color.White),
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold
                                ),
                                modifier = GlanceModifier.padding(horizontal = 12.dp)
                            )
                            TeamLogoItem(team2Bitmap)
                        }

                        Spacer(modifier = GlanceModifier.height(12.dp))
                        
                        val dateFormat = java.text.SimpleDateFormat("dd MMM yyyy", java.util.Locale.getDefault())
                        val dateStr = dateFormat.format(java.util.Date(match.startTimeMs)).uppercase()
                        
                        Text(
                            text = dateStr,
                            style = TextStyle(
                                color = ColorProvider(day = Color.White, night = Color.White),
                                fontSize = 28.sp,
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
    private fun TeamLogoItem(bitmap: Bitmap?) {
        Box(
            modifier = GlanceModifier.size(40.dp),
            contentAlignment = Alignment.Center
        ) {
            if (bitmap != null) {
                Image(
                    provider = ImageProvider(bitmap),
                    contentDescription = null,
                    modifier = GlanceModifier.size(36.dp)
                )
            }
        }
    }
}
