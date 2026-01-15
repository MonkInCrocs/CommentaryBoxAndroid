package com.example.commentarybox.domain.utils

import com.example.commentarybox.domain.models.Match
import java.util.concurrent.TimeUnit

fun Match.finishedWithinHours(hours: Int): Boolean {
    val now = System.currentTimeMillis()
    val matchEndTime = this.endTimeMillis ?: return false

    val diffMillis = now - matchEndTime
    val diffHours = TimeUnit.MILLISECONDS.toHours(diffMillis)

    return diffHours in 0..hours
}