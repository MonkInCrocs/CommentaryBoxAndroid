package com.example.commentarybox.domain.models

import java.util.UUID

data class Team(
    val id: UUID,
    val name: String,
    val teamType: String,   // "NATIONAL" or "IPL"
    val logoUrl: String?,
    val country: String?,
    val homeCity: String?
)