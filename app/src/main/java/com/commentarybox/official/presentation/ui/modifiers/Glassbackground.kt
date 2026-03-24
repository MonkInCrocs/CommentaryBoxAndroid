package com.commentarybox.official.presentation.ui.modifiers

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import android.graphics.Shader
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp
import android.graphics.RenderEffect
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.ui.graphics.asComposeRenderEffect

@RequiresApi(Build.VERSION_CODES.S)
fun Modifier.glassBackground(): Modifier = this
    .background(Color.White.copy(alpha = 0.08f))
    .graphicsLayer {
        renderEffect = RenderEffect.createBlurEffect(24f, 24f, Shader.TileMode.DECAL)
            .asComposeRenderEffect()
    }
    .border(
        width = 1.dp,
        color = Color.White.copy(alpha = 0.15f),
        shape = RoundedCornerShape(36.dp)
    )
