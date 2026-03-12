package com.example.commentarybox.presentation.ui.components.buttons

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.decode.SvgDecoder
import coil.request.ImageRequest
import com.example.commentarybox.presentation.ui.theme.Sansation

/**
 * Mirrors iOS HomePageButtonComponent:
 *   - Frosted-glass card (ultraThinMaterial → dark semi-transparent)
 *   - 44×44 SVG icon tinted with the app's random gradient (yellow ↔ light-blue)
 *   - Title text below in Sansation Bold
 */
@Composable
fun HomePageButtonComponent(
    title: String,
    assetResId: Int?,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(110.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(Color(0xFF1C1C1E).copy(alpha = 0.85f))
            .border(1.dp, com.example.commentarybox.presentation.ui.theme.AppYellow, RoundedCornerShape(16.dp))
            .clickable { onClick() }
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            if (assetResId != null) {
                // Gradient box behind the SVG — creates the iOS gradient-mask effect
                Box(modifier = Modifier.size(44.dp)) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.linearGradient(
                                    colors = listOf(Color(0xFFFFD54F), Color(0xFF4FC3F7))
                                )
                            )
                    )
                    AsyncImage(
                        model = ImageRequest.Builder(LocalContext.current)
                            .data(assetResId)
                            .decoderFactory(SvgDecoder.Factory())
                            .build(),
                        contentDescription = title,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Fit
                    )
                }
                Spacer(modifier = Modifier.height(12.dp))
            }

            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontFamily = Sansation,
                    fontSize = 18.sp
                ),
                color = Color.White
            )
        }
    }
}


