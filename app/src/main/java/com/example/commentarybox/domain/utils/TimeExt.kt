package com.example.commentarybox.domain.utils

import java.time.OffsetDateTime

fun String.toMillis(): Long {
    return OffsetDateTime.parse(this)
        .toInstant()
        .toEpochMilli()
}