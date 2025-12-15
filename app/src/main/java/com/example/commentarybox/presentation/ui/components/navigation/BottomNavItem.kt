package com.example.commentarybox.presentation.ui.components.navigation

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.Modifier

@Composable
fun BottomNavItem(
    route: String,
    icon: ImageVector,
    currentRoute: String?,
    onItemSelected: (String) -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clickable { onItemSelected(route) }
    ) {
        Icon(icon, contentDescription = route)
        Text(route)
    }
}
