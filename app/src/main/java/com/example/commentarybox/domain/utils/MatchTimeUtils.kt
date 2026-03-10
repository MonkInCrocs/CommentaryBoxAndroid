package com.example.commentarybox.domain.utils

import com.example.commentarybox.domain.models.DBLiveMatch
import com.example.commentarybox.domain.models.PreviousMatch
import java.util.concurrent.TimeUnit
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.*

fun String?.formatMatchDate(): String {
    if (this == null || this.isEmpty()) return ""
    return try {
        val isoString = this.trim().replace(" ", "T")
        // If it doesn't have an offset, assume UTC for parsing
        val normalized = if (!isoString.contains("+") && !isoString.endsWith("Z") && isoString.chars().filter { it == ':'.toInt() }.count() >= 1) {
            if (isoString.contains("T")) isoString + "Z" else isoString
        } else isoString

        val instant = java.time.OffsetDateTime.parse(normalized).toInstant()
        val zonedDateTime = instant.atZone(java.time.ZoneId.systemDefault())
        val formatter = DateTimeFormatter.ofPattern("d MMM yyyy", Locale.getDefault())
        zonedDateTime.format(formatter)
    } catch (e: Exception) {
        this.substringBefore("T").substringBefore(" ")
    }
}

fun String?.formatMatchTime(): String {
    if (this == null || this.isEmpty()) return ""
    return try {
        val isoString = this.trim().replace(" ", "T")
        // If it doesn't have an offset, assume UTC for parsing
        val normalized = if (!isoString.contains("+") && !isoString.endsWith("Z") && isoString.chars().filter { it == ':'.toInt() }.count() >= 1) {
             if (isoString.contains("T")) isoString + "Z" else isoString
        } else isoString

        val instant = java.time.OffsetDateTime.parse(normalized).toInstant()
        val zonedDateTime = instant.atZone(java.time.ZoneId.systemDefault())
        val formatter = DateTimeFormatter.ofPattern("h:mm a", Locale.getDefault())
        zonedDateTime.format(formatter)
    } catch (e: Exception) {
        val timePart = if (this.contains("T")) {
            this.substringAfter("T")
        } else if (this.contains(" ")) {
            this.substringAfter(" ")
        } else {
            this
        }
        timePart.substringBeforeLast(":").ifEmpty { timePart }
    }
}

fun PreviousMatch.finishedWithinHours(hours: Int): Boolean {
    val startString = startTimeString ?: return false
    val startMillis: Long = try {
        Instant.parse(startString).toEpochMilli()
    } catch (e: Exception) {
        return false
    }

    // assume 4 hours match duration
    val durationMillis: Long = TimeUnit.HOURS.toMillis(4)
    val estimatedEndMillis: Long = startMillis + durationMillis

    val now = System.currentTimeMillis()
    val diffHours = TimeUnit.MILLISECONDS.toHours(now - estimatedEndMillis)

    return diffHours in 0..hours.toLong()
}

fun DBLiveMatch.startedWithinHours(hours: Int): Boolean {
    val startString = startTimeString ?: return false
    val startMillis: Long = try {
        Instant.parse(startString).toEpochMilli()
    } catch (e: Exception) {
        return false
    }

    val now = System.currentTimeMillis()
    val diffHours = TimeUnit.MILLISECONDS.toHours(now - startMillis)

    return diffHours in 0..hours.toLong()
}