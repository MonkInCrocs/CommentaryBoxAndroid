package com.example.commentarybox.presentation.ui.components.navigation

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.commentarybox.presentation.ui.modifiers.glassBackground
import com.example.commentarybox.presentation.ui.modifiers.glassmorphism
import com.example.commentarybox.presentation.ui.navigation.BottomNavDestination

@Composable
fun CustomBottomNavBar(
    currentRoute: String?,
    onItemSelected: (String) -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        contentAlignment = Alignment.BottomCenter
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(72.dp)
                .background(
                    brush = Brush.verticalGradient(
                        listOf(Color(0xFF0C1424), Color(0xFF050A14))
                    ),
                    shape = RoundedCornerShape(28.dp)
                )
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            NavItem(
                destination = BottomNavDestination.HOME,
                currentRoute = currentRoute,
                onClick = onItemSelected
            )
            NavItem(
                destination = BottomNavDestination.TOURNAMENTS,
                currentRoute = currentRoute,
                onClick = onItemSelected
            )
            Spacer(modifier = Modifier.width(48.dp))
            NavItem(
                destination = BottomNavDestination.RANKINGS,
                currentRoute = currentRoute,
                onClick = onItemSelected
            )
            NavItem(
                destination = BottomNavDestination.PROFILE,
                currentRoute = currentRoute,
                onClick = onItemSelected
            )
        }
        CenterActionButton(
            isSelected = currentRoute == BottomNavDestination.FAVOURITE.route,
            onClick = { onItemSelected(BottomNavDestination.FAVOURITE.route) }
        )
    }
}

@Composable
private fun CenterActionButton(
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .size(72.dp)
            .offset(y = (-24).dp)
            .background(
                color = Color(0xFF2F80FF),
                shape = CircleShape
            )
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = Icons.Default.Favorite,
            contentDescription = "Favourite",
            tint = Color.White,
            modifier = Modifier.size(32.dp)
        )
    }
}

@Composable
private fun NavItem(
    destination: BottomNavDestination,
    currentRoute: String?,
    onClick: (String) -> Unit
) {
    val selected = currentRoute == destination.route
    val tint = if (selected) Color(0xFF2F80FF) else Color.White.copy(alpha = 0.85f)

    Column(
        modifier = Modifier
            .clickable { onClick(destination.route) }
            .padding(vertical = 6.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = destination.icon,
            contentDescription = destination.label,
            tint = tint,
            modifier = Modifier.size(22.dp)
        )
        Spacer(Modifier.height(4.dp))
        Text(
            text = destination.label,
            style = MaterialTheme.typography.labelSmall,
            color = tint
        )
    }
}
