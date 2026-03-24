package com.commentarybox.official.presentation.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.commentarybox.official.R

// iOS Font Families
val RacingSansOne = FontFamily(
    Font(R.font.racingsansone_regular, FontWeight.Normal)
)

val Sansation = FontFamily(
    Font(R.font.sansation_regular, FontWeight.Normal),
    Font(R.font.sansation_light, FontWeight.Light),
    Font(R.font.sansation_bold, FontWeight.Bold)
)

val Chillax = FontFamily(
    Font(R.font.sansation_regular, FontWeight.Normal) // Fallback if chillax not in R.font
)

val AppTypography = Typography(
    // Racing Sans One - Typically for numbers and display
    displayLarge = TextStyle(
        fontFamily = RacingSansOne,
        fontSize = 32.sp,
        lineHeight = 40.sp
    ),
    displayMedium = TextStyle(
        fontFamily = RacingSansOne,
        fontSize = 28.sp
    ),
    displaySmall = TextStyle(
        fontFamily = RacingSansOne,
        fontSize = 24.sp
    ),

    // Sansation - Main Body and Headlines
    headlineLarge = TextStyle(
        fontFamily = Sansation,
        fontWeight = FontWeight.Bold,
        fontSize = 22.sp
    ),
    headlineMedium = TextStyle(
        fontFamily = Sansation,
        fontWeight = FontWeight.Bold,
        fontSize = 20.sp
    ),
    headlineSmall = TextStyle(
        fontFamily = Sansation,
        fontWeight = FontWeight.Bold,
        fontSize = 18.sp
    ),

    titleLarge = TextStyle(
        fontFamily = Sansation,
        fontWeight = FontWeight.Bold,
        fontSize = 28.sp
    ),
    titleMedium = TextStyle(
        fontFamily = Sansation,
        fontWeight = FontWeight.Bold,
        fontSize = 17.sp
    ),
    titleSmall = TextStyle(
        fontFamily = Sansation,
        fontWeight = FontWeight.Bold,
        fontSize = 14.sp
    ),

    bodyLarge = TextStyle(
        fontFamily = Sansation,
        fontWeight = FontWeight.Normal,
        fontSize = 17.sp
    ),
    bodyMedium = TextStyle(
        fontFamily = Sansation,
        fontWeight = FontWeight.Normal,
        fontSize = 15.sp
    ),
    bodySmall = TextStyle(
        fontFamily = Sansation,
        fontWeight = FontWeight.Light,
        fontSize = 13.sp
    ),

    labelLarge = TextStyle(
        fontFamily = Sansation,
        fontWeight = FontWeight.Bold,
        fontSize = 14.sp
    ),
    labelMedium = TextStyle(
        fontFamily = Sansation,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp
    ),
    labelSmall = TextStyle(
        fontFamily = Sansation,
        fontWeight = FontWeight.Normal,
        fontSize = 10.sp
    )
)
