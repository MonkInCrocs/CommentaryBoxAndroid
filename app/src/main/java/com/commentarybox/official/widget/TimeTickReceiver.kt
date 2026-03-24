package com.commentarybox.official.widget

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import androidx.glance.appwidget.GlanceAppWidgetManager
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class TimeTickReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Intent.ACTION_TIME_TICK) {
            CoroutineScope(Dispatchers.IO).launch {
                val manager = GlanceAppWidgetManager(context)
                val countdownWidget = MatchCountdownWidget()
                manager.getGlanceIds(MatchCountdownWidget::class.java).forEach { id ->
                    countdownWidget.update(context, id)
                }

                val appWidget = UpcomingMatchSmallWidget()
                manager.getGlanceIds(UpcomingMatchSmallWidget::class.java).forEach { id ->
                    appWidget.update(context, id)
                }
            }
        }
    }
}
