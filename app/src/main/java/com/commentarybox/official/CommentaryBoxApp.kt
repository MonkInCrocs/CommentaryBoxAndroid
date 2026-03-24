package com.commentarybox.official

import android.app.Application
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.ExistingPeriodicWorkPolicy
import com.commentarybox.official.widget.WidgetUpdateWorker
import com.commentarybox.official.widget.TimeTickReceiver
import android.content.IntentFilter
import android.content.Intent
import dagger.hilt.android.HiltAndroidApp
import java.util.concurrent.TimeUnit

@HiltAndroidApp
class CommentaryBoxApp : Application() {
    override fun onCreate() {
        super.onCreate()
        
        val widgetWorkRequest = PeriodicWorkRequestBuilder<WidgetUpdateWorker>(15, TimeUnit.MINUTES).build()
        WorkManager.getInstance(this).enqueueUniquePeriodicWork(
            "widget_update_work",
            ExistingPeriodicWorkPolicy.KEEP,
            widgetWorkRequest
        )

        // Register TimeTickReceiver dynamically for ACTION_TIME_TICK (every minute update)
        registerReceiver(TimeTickReceiver(), IntentFilter(Intent.ACTION_TIME_TICK))
    }
}
