package com.example.commentarybox.presentation.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.commentarybox.R

// Numbers / Scores
val Chillax = FontFamily(
    Font(R.font.chillax_regular, FontWeight.Normal),
    Font(R.font.chillax_medium, FontWeight.Medium),
    Font(R.font.chillax_bold, FontWeight.Bold)
)

// Headings
val Tanker = FontFamily(
    Font(R.font.tanker_regular, FontWeight.Normal)
)

// Body text
val Ranade = FontFamily(
    Font(R.font.ranade_regular, FontWeight.Normal),
    Font(R.font.ranade_medium, FontWeight.Medium),
    Font(R.font.ranade_bold, FontWeight.Bold)
)

val AppTypography = Typography(

    // 🔥 Big screen titles
    displayLarge = TextStyle(
        fontFamily = Tanker,
        fontSize = 32.sp,
        lineHeight = 36.sp
    ),

    // Section headings
    headlineLarge = TextStyle(
        fontFamily = Tanker,
        fontSize = 24.sp
    ),
    headlineMedium = TextStyle(
        fontFamily = Tanker,
        fontSize = 20.sp
    ),

    // Card titles, match titles
    titleLarge = TextStyle(
        fontFamily = Tanker,
        fontSize = 30.sp
    ),

    // Normal body text
    bodySmall = TextStyle(
        fontFamily = Ranade,
        fontSize = 12.sp
    ),
    bodyLarge = TextStyle(
        fontFamily = Ranade,
        fontSize = 16.sp
    ),
    bodyMedium = TextStyle(
        fontFamily = Ranade,
        fontSize = 14.sp
    ),

    // Small labels, captions
    labelLarge = TextStyle(
        fontFamily = Ranade,
        fontWeight = FontWeight.Medium,
        fontSize = 13.sp
    ),

    // 🔢 Numbers, scores, overs
    labelSmall = TextStyle(
        fontFamily = Chillax,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp
    ),
    labelMedium = TextStyle(
        fontFamily = Chillax,
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp
    )
)
