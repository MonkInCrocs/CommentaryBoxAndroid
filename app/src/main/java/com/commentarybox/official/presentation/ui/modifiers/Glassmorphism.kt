package com.commentarybox.official.presentation.ui.modifiers

import android.os.Build
import androidx.compose.ui.graphics.asComposeRenderEffect
import android.graphics.Shader
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import android.graphics.RenderEffect
import androidx.annotation.RequiresApi
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp


@RequiresApi(Build.VERSION_CODES.S)
@Composable
fun Modifier.glassmorphism(
    blurRadius: Dp = 20.dp,
    cornerRadius: Dp = 28.dp,
    shape: RoundedCornerShape = RoundedCornerShape(28.dp),
    backgroundColor: Color = Color.White.copy(alpha = 0.12f),
    borderColor: Color = Color.White.copy(alpha = 0.25f)
): Modifier = this
    .clip(shape)
    .graphicsLayer {
    renderEffect = RenderEffect.createBlurEffect(
        blurRadius.toPx(),
        blurRadius.toPx(),
        Shader.TileMode.CLAMP
    )
        .asComposeRenderEffect()
}
    .background(backgroundColor)
    .border(
        width = 1.dp,
        color = borderColor,
        shape = RoundedCornerShape(cornerRadius)
    )
