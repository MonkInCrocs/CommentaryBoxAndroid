package com.commentarybox.official.domain.utils

import java.time.OffsetDateTime

fun String.toMillis(): Long {
    return OffsetDateTime.parse(this)
        .toInstant()
        .toEpochMilli()
}