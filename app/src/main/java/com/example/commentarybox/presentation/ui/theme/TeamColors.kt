package com.example.commentarybox.presentation.ui.theme

import androidx.compose.ui.graphics.Color

object TeamColors {
    val map = mapOf(
        // International
        "IND" to Color(0xFF1A4ED8),
        "AUS" to Color(0xFFFFC107),
        "ENG" to Color(0xFF4DA6FF),
        "PAK" to Color(0xFF2E7D32),
        "NZ"  to Color(0xFF212121),
        "SA"  to Color(0xFF2E7D32),

        // IPL
        "CSK" to Color(0xFFFFC107),
        "MI"  to Color(0xFF005DAA),
        "RCB" to Color(0xFFD32F2F),
        "KKR" to Color(0xFF6A1B9A),
        "DC"  to Color(0xFF1976D2),
        "GT"  to Color(0xFF0D1B2A),
        "LSG" to Color(0xFF1E88E5),
        "PBKS" to Color(0xFFD32F2F),
        "RR"  to Color(0xFFE91E63),
        "SRH" to Color(0xFFFF6F00)
    )

    fun get(teamShort: String?): Color {
        return map[teamShort] ?: Color.DarkGray
    }
}

object TeamThemeProvider {
    fun teamColor(teamName: String?): Color {
        return when (teamName) {
            //International
            "IND" -> Color(0xFF1A4ED8)
            "AUS" -> Color(0xFFFFC107)
            "ENG" -> Color(0xFF4DA6FF)
            "PAK" -> Color(0xFF2E7D32)
            "NZ"  -> Color(0xFF212121)
            "SA"  -> Color(0xFF2E7D32)

            // IPL
            "CSK" -> Color(0xFFFFC107)
            "MI"  -> Color(0xFF005DAA)
            "RCB" -> Color(0xFFD32F2F)
            "KKR" -> Color(0xFF6A1B9A)
            "DC"  -> Color(0xFF1976D2)
            "GT"  -> Color(0xFF0D1B2A)
            "LSG" -> Color(0xFF1E88E5)
            "PBKS" -> Color(0xFFD32F2F)
            "RR"  -> Color(0xFFE91E63)
            "SRH" -> Color(0xFFFF6F00)
            else -> Color(0xFF2A2A2A)
        }
    }
}
