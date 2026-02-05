package com.example.commentarybox.domain.utils

import com.example.commentarybox.domain.models.Match
import java.util.concurrent.TimeUnit

fun Match.finishedWithinHours(hours: Int): Boolean {
    val start = startTime ?: return false
    val startMillis = start.toMillis()

    // assume 4 hours match duration
    val estimatedEndMillis = startMillis + TimeUnit.HOURS.toMillis(4)

    val now = System.currentTimeMillis()
    val diffHours = TimeUnit.MILLISECONDS.toHours(now - estimatedEndMillis)

    return diffHours in 0..hours
}