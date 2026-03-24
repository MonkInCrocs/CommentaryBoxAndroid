package com.commentarybox.official.presentation.ui.theme

import androidx.compose.ui.graphics.Color

object TeamColors {
    val map = mapOf(
        // International
        "IND" to Color(0xFF1A4ED8),   // India
        "AUS" to Color(0xFFFFC107),   // Australia
        "ENG" to Color(0xFF4DA6FF),   // England
        "PAK" to Color(0xFF2E7D32),   // Pakistan
        "NZ"  to Color(0xFF0A374F),   // New Zealand
        "SA"  to Color(0xFF2E7D32),   // South Africa

        "SL"  to Color(0xFF0D47A1),   // Sri Lanka
        "BAN" to Color(0xFF1B5E20),   // Bangladesh
        "AFG" to Color(0xFF0D47A1),   // Afghanistan
        "WI"  to Color(0xFF7B1C18),   // West Indies
        "IRE" to Color(0xFF2E7D32),   // Ireland
        "SCO" to Color(0xFF1565C0),   // Scotland
        "ZIM" to Color(0xFFFFC107),   // Zimbabwe
        "NED" to Color(0xFFFF6F00),   // Netherlands
        "NEP" to Color(0xFFB71C1C),   // Nepal
        "NAM" to Color(0xFF1565C0),   // Namibia
        "UAE" to Color(0xFF616161),   // UAE
        "USA" to Color(0xFFB71C1C),   // USA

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
        "SRH" to Color(0xFFFF6F00),

        // Big Bash League (BBL)
        "AS" to Color(0xFF1E88E5),   // Adelaide Strikers
        "ST" to Color(0xFF8DC64C),   // Sydney Thunder
        "SS" to Color(0xFFEC2A90),   // Sydney Sixers
        "MR" to Color(0xFFD32F2F),   // Melbourne Renegades
        "MS" to Color(0xFF388E3C),   // Melbourne Stars
        "BH" to Color(0xFF27A6B0),   // Brisbane Heat
        "HH" to Color(0xFF6A1B9A),   // Hobart Hurricanes
        "PS" to Color(0xFFFF9800),   // Perth Scorchers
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
            "SL"  -> Color(0xFF0D47A1)
            "BAN" -> Color(0xFF1B5E20)
            "AFG" -> Color(0xFF0D47A1)
            "WI"  -> Color(0xFF7B1C18)
            "IRE" -> Color(0xFF2E7D32)
            "SCO" -> Color(0xFF1565C0)
            "ZIM" -> Color(0xFFFFC107)
            "NED" -> Color(0xFFFF6F00)
            "NEP" -> Color(0xFFB71C1C)
            "NAM" -> Color(0xFF1565C0)
            "UAE" -> Color(0xFF616161)
            "USA" -> Color(0xFFB71C1C)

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

            // BBL
            "AS" -> Color(0xFF1E88E5)
            "SYT" -> Color(0xFF8DC64C)
            "SS" -> Color(0xFFEC2A90)
            "MR" -> Color(0xFFD32F2F)
            "MLS" -> Color(0xFF388E3C)
            "BH" -> Color(0xFF27A6B0)
            "HH" -> Color(0xFF6A1B9A)
            "PS" -> Color(0xFFFF9800)
            else -> Color(0xFF2A2A2A)
        }
    }
}
