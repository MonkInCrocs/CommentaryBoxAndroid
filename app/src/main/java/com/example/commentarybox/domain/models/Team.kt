package com.example.commentarybox.domain.models

data class Team(
    val id: Int,
    val name: String,
    val shortCode: String,
    val logoUrl: String,
    val isNational: Boolean,
    val countryCode: Int,
    val format: String
)