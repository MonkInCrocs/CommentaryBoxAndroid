package com.commentarybox.official.presentation.ui.screens.profile

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.commentarybox.official.presentation.ui.screens.home.LiveActivityToggleCard
import com.commentarybox.official.presentation.ui.theme.RacingSansOne
import com.commentarybox.official.presentation.ui.theme.Sansation

@Composable
fun ProfileDashboard(
    viewModel: ProfileViewModel = viewModel(),
    onBack: () -> Unit = {}
) {
    val state by viewModel.uiState.collectAsState()

    if (state.isSignedOut) {
        LaunchedEffect(Unit) {
            // This is handled by NavGraph observing the session state, 
            // but we could also trigger mandatory navigation here.
        }
    }

    Scaffold(
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.Black)
                    .statusBarsPadding()
                    .padding(horizontal = 16.dp, vertical = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Profile",
                    style = MaterialTheme.typography.displayLarge.copy(
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = Sansation
                    ),
                    color = Color.White
                )
            }
        },
        containerColor = Color.Black
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // User Avatar Section
            UserAvatar(name = state.fullName, email = state.email)

            Spacer(modifier = Modifier.height(24.dp))

            // Score Card
            QuizScoreCard(score = state.score)

            Spacer(modifier = Modifier.height(24.dp))

            // Live Activity Toggle
            LiveActivityToggleCard()

            Spacer(modifier = Modifier.height(32.dp))

            // Menu Items
            val uriHandler = androidx.compose.ui.platform.LocalUriHandler.current
            ProfileMenuItem(title = "Privacy Policy") { 
                uriHandler.openUri("https://commentarybox.in/privacy.html")
            }
            ProfileMenuItem(title = "Logout") { viewModel.signOut() }
            ProfileMenuItem(title = "Delete Account", color = Color.Red.copy(alpha = 0.8f)) { 
                viewModel.deleteAccount() 
            }
            
            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}

@Composable
fun UserAvatar(name: String, email: String) {
    val initial = name.firstOrNull()?.uppercase() ?: "?"

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(100.dp)
                .clip(CircleShape)
                .background(Color.White.copy(alpha = 0.1f))
                .border(2.dp, Color(0xFFF9EA32), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = initial,
                fontFamily = RacingSansOne,
                fontSize = 44.sp,
                color = Color.White
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = name,
            fontFamily = Sansation,
            fontWeight = FontWeight.Bold,
            fontSize = 22.sp,
            color = Color.White
        )
        Text(
            text = email,
            fontFamily = Sansation,
            fontSize = 14.sp,
            color = Color.Gray
        )
    }
}

@Composable
fun QuizScoreCard(score: Int) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(Color.White.copy(alpha = 0.05f))
            .border(0.5.dp, Color.White.copy(alpha = 0.1f), RoundedCornerShape(20.dp))
            .padding(20.dp)
    ) {
        Column {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Quiz Master",
                    fontFamily = Sansation,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp,
                    color = Color.White
                )
                Text(
                    text = "$score",
                    fontFamily = RacingSansOne,
                    fontSize = 26.sp,
                    color = Color(0xFFF9EA32)
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            LinearProgressIndicator(
                progress = { score.toFloat() / 100f },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(CircleShape),
                color = Color(0xFFF9EA32),
                trackColor = Color.White.copy(alpha = 0.1f)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Keep playing mini challenges to increase your score!",
                fontFamily = Sansation,
                fontSize = 12.sp,
                color = Color.Gray,
                textAlign = TextAlign.Start
            )
        }
    }
}

@Composable
fun ProfileMenuItem(title: String, color: Color = Color.White, onClick: () -> Unit) {
    Column(modifier = Modifier.clickable { onClick() }) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 16.dp, horizontal = 4.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = title,
                fontFamily = Sansation,
                fontSize = 18.sp,
                color = color
            )
            // Optional arrow icon matching iOS style
            Text(
                text = "›",
                fontSize = 24.sp,
                color = Color.Gray.copy(alpha = 0.5f)
            )
        }
        HorizontalDivider(color = Color.White.copy(alpha = 0.1f), thickness = 0.5.dp)
    }
}