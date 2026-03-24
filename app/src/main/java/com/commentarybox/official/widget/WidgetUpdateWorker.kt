package com.commentarybox.official.widget

import android.content.Context
import androidx.glance.appwidget.GlanceAppWidgetManager
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters

class WidgetUpdateWorker(
    appContext: Context,
    workerParams: WorkerParameters
) : CoroutineWorker(appContext, workerParams) {

    override suspend fun doWork(): Result {
        return try {
            val manager = GlanceAppWidgetManager(applicationContext)

            val upcomingSmallIds = manager.getGlanceIds(UpcomingMatchSmallWidget::class.java)
            if (upcomingSmallIds.isNotEmpty()) {
                val widget = UpcomingMatchSmallWidget()
                upcomingSmallIds.forEach { widget.update(applicationContext, it) }
            }

            val upcomingLargeIds = manager.getGlanceIds(UpcomingMatchLargeWidget::class.java)
            if (upcomingLargeIds.isNotEmpty()) {
                val widget = UpcomingMatchLargeWidget()
                upcomingLargeIds.forEach { widget.update(applicationContext, it) }
            }

            val previousSmallIds = manager.getGlanceIds(PreviousMatchSmallWidget::class.java)
            if (previousSmallIds.isNotEmpty()) {
                val widget = PreviousMatchSmallWidget()
                previousSmallIds.forEach { widget.update(applicationContext, it) }
            }

            val previousLargeIds = manager.getGlanceIds(PreviousMatchLargeWidget::class.java)
            if (previousLargeIds.isNotEmpty()) {
                val widget = PreviousMatchLargeWidget()
                previousLargeIds.forEach { widget.update(applicationContext, it) }
            }


            val countdownIds = manager.getGlanceIds(MatchCountdownWidget::class.java)
            if (countdownIds.isNotEmpty()) {
                val widget = MatchCountdownWidget()
                countdownIds.forEach { widget.update(applicationContext, it) }
            }

            Result.success()
        } catch (e: Exception) {
            e.printStackTrace()
            Result.retry()
        }
    }
}
