package com.example.commentarybox.presentation.ui.screens.auth

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.commentarybox.presentation.ui.auth.NativeAuthManager
import com.example.commentarybox.presentation.ui.theme.RacingSansOne
import com.example.commentarybox.presentation.ui.theme.Sansation
import kotlinx.coroutines.launch

@Composable
fun LoginScreen(
    onSignInSuccess: () -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val authManager = remember { NativeAuthManager(context) }
    var isLoading by remember { mutableStateOf(false) }

    // The Web Client ID from Google Cloud Console (Registered on Supabase as well)
    val serverClientId = "806084943365-hpqhrq8o8q376s12afr1p4m7rpm67o7t.apps.googleusercontent.com" 

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // App Logo/Title
        Text(
            text = "COMMENTARY",
            fontFamily = RacingSansOne,
            fontSize = 48.sp,
            color = Color.White,
            textAlign = TextAlign.Center
        )
        Text(
            text = "BOX",
            fontFamily = RacingSansOne,
            fontSize = 48.sp,
            color = Color(0xFFF9EA32), // Gold/AppYellow
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Your ultimate cricket companion",
            fontFamily = Sansation,
            fontSize = 16.sp,
            color = Color.Gray,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(80.dp))

        if (isLoading) {
            CircularProgressIndicator(color = Color(0xFFF9EA32))
        } else {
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
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.White,
                    contentColor = Color.Black
                )
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    // We could add a Google Logo here if we had the asset, 
                    // for now just text to keep it simple and clean.
                    Text(
                        text = "Continue with Google",
                        fontFamily = Sansation,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "By continuing, you agree to our Terms of Service and Privacy Policy.",
            fontFamily = Sansation,
            fontSize = 12.sp,
            color = Color.Gray.copy(alpha = 0.7f),
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 32.dp)
        )
    }
}
