package com.commentarybox.official.presentation.ui.screens.challenges.home

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.LazyGridScope
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import coil.decode.SvgDecoder
import coil.request.ImageRequest
import com.commentarybox.official.presentation.ui.theme.CommentaryBoxTheme
import com.commentarybox.official.presentation.ui.theme.Sansation
import com.commentarybox.official.presentation.ui.utils.svgGradient
import com.commentarybox.official.domain.models.UserProfile

import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LifecycleEventEffect

@Composable
fun MiniChallengesScreen(
    viewModel: MiniChallengesViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit,
    onChallengeClick: (ChallengeTypeDisplay) -> Unit,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    // Refresh data whenever the user returns to this screen
    LifecycleEventEffect(Lifecycle.Event.ON_RESUME) {
        viewModel.loadData()
    }

    MiniChallengesScreenContent(
        uiState = uiState,
        onNavigateBack = onNavigateBack,
        onChallengeClick = onChallengeClick
    )
}

@Composable
fun MiniChallengesScreenContent(
    uiState: MiniChallengesUiState,
    onNavigateBack: () -> Unit,
    onChallengeClick: (ChallengeTypeDisplay) -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .statusBarsPadding()
    ) {
        // Custom Header with User Profile
        MiniChallengeHeader(
            userName = uiState.userProfile?.fullName ?: "User",
            totalScore = uiState.userProfile?.miniChallengeScore ?: 0,
            onBackClick = onNavigateBack
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Categories",
            style = MaterialTheme.typography.headlineMedium.copy(
                fontWeight = FontWeight.Bold,
                color = Color.White
            ),
            modifier = Modifier.padding(horizontal = 20.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // 2-Column Grid of Categories
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            contentPadding = PaddingValues(bottom = 24.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(uiState.challengeTypes) { challenge ->
                CategoryCard(
                    challenge = challenge,
                    onClick = { onChallengeClick(challenge) }
                )
            }
        }
    }
}

@Composable
fun MiniChallengeHeader(
    userName: String,
    totalScore: Int,
    onBackClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = onBackClick) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Back",
                tint = Color.White
            )
        }
        
        Text(
            text = "Mini Challenges",
            style = MaterialTheme.typography.displayLarge.copy(
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = Sansation
            ),
            color = Color.White
        )
    }
}

@Composable
fun CategoryCard(
    challenge: ChallengeTypeDisplay,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .aspectRatio(0.85f)
            .border(1.dp, Color(0xFFFFD700), RoundedCornerShape(20.dp))
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF121212)
        ),
        shape = RoundedCornerShape(20.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // SVG Icon
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(challenge.iconRes)
                    .decoderFactory(SvgDecoder.Factory())
                    .build(),
                contentDescription = null,
                modifier = Modifier
                    .size(80.dp)
                    .svgGradient(challenge.iconRes),
                contentScale = ContentScale.Fit
            )

            // Name
            Text(
                text = challenge.name,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                ),
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 4.dp)
            )

            // Progress
            Text(
                text = "${challenge.completedCount}/${challenge.totalCount}",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = Color.Gray,
                    fontStyle = androidx.compose.ui.text.font.FontStyle.Italic
                )
            )
        }
    }
}

@Preview(uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
fun MiniChallengesScreenPreview() {
    val previewState = MiniChallengesUiState(
        userProfile = UserProfile("1", "Atharv", 9),
        challengeTypes = ChallengesDummyData.challengeTypes
    )

    CommentaryBoxTheme {
        MiniChallengesScreenContent(
            uiState = previewState,
            onNavigateBack = {},
            onChallengeClick = {}
        )
    }
}