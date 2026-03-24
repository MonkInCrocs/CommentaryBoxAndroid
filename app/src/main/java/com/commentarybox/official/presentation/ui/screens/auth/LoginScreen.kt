package com.commentarybox.official.presentation.ui.screens.auth

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.decode.SvgDecoder
import coil.request.ImageRequest
import com.commentarybox.official.R
import com.commentarybox.official.presentation.ui.auth.NativeAuthManager
import com.commentarybox.official.presentation.ui.theme.RacingSansOne
import com.commentarybox.official.presentation.ui.theme.Sansation
import com.commentarybox.official.presentation.ui.utils.svgGradient
import kotlinx.coroutines.launch

@Composable
fun LoginScreen(
    onSignInSuccess: () -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val authManager = remember { NativeAuthManager(context) }
    var isLoading by remember { mutableStateOf(false) }

    // The Web Client ID from Google Cloud Console
    val serverClientId = "806084943365-hpqhrq8o8q376s12afr1p4m7rpm67o7t.apps.googleusercontent.com"

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        // 1. Background Illustration (Stadium/Cricketers) - SVG version (Asset 22)
        AsyncImage(
            model = ImageRequest.Builder(LocalContext.current)
                .data(R.raw.asset_22)
                .decoderFactory(SvgDecoder.Factory())
                .build(),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.Center)
                .padding(bottom = 80.dp) // Positioned to frame the logo
                .svgGradient(R.raw.asset_22),
            contentScale = ContentScale.Fit
        )

        // 2. Central App Logo (CB Logo - Asset 20)
        AsyncImage(
            model = ImageRequest.Builder(LocalContext.current)
                .data(R.raw.asset_20)
                .decoderFactory(SvgDecoder.Factory())
                .build(),
            contentDescription = "App Logo",
            modifier = Modifier
                .size(320.dp)
                .align(Alignment.Center)
                .offset(y = (-40).dp)
                .svgGradient(R.raw.asset_20),
            contentScale = ContentScale.Fit
        )

        // 3. Content Column (Bottom Alt)
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
                .padding(horizontal = 24.dp, vertical = 48.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Sign in to continue",
                fontFamily = Sansation,
                fontSize = 18.sp,
                color = Color.White.copy(alpha = 0.6f),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(32.dp))

            if (isLoading) {
                CircularProgressIndicator(color = Color(0xFFF9EA32))
            } else {
                // Styled Google Sign-In Button (Matching Apple button aesthetic)
                Button(
                    onClick = {
                        isLoading = true
                        scope.launch {
                            val result = authManager.signInWithGoogle(serverClientId)
                            isLoading = false
                            result.onSuccess {
                                onSignInSuccess()
                            }.onFailure { e ->
                                Toast.makeText(context, "Sign-in failed: ${e.message}", Toast.LENGTH_LONG).show()
                            }
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                        .border(1.dp, Color(0xFFF9EA32), RoundedCornerShape(12.dp)),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Transparent, // Matches the thin border style in design
                        contentColor = Color.White
                    )
                ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = "Sign in with Google",
                                fontFamily = Sansation,
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp
                            )
                        }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Privacy Policy",
                fontFamily = Sansation,
                fontSize = 14.sp,
                color = Color(0xFF00BFFF),
                modifier = Modifier
                    .clickable { /* Navigate to Privacy Policy */ }
                    .padding(8.dp),
                textAlign = TextAlign.Center
            )
        }
    }
}
