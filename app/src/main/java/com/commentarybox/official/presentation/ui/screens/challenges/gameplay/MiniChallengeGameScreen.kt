package com.commentarybox.official.presentation.ui.screens.challenges.gameplay

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.commentarybox.official.domain.models.MiniChallenge
import com.commentarybox.official.presentation.ui.theme.CommentaryBoxTheme
import com.commentarybox.official.presentation.ui.theme.Sansation

@Composable
fun MiniChallengeGameScreen(
    viewModel: MiniChallengeGameViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .statusBarsPadding()
    ) {
        when {
            uiState.isLoading -> {
                CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.Center),
                    color = Color(0xFFFFD700)
                )
            }
            uiState.isGameFinished -> {
                GameFinishedScreen(
                    score = uiState.score,
                    totalQuestions = uiState.questions.size,
                    onRetake = viewModel::retakeQuiz,
                    onDone = onNavigateBack
                )
            }
            uiState.questions.isNotEmpty() -> {
                val currentQuestion = uiState.questions[uiState.currentQuestionIndex]
                QuestionContent(
                    category = uiState.category,
                    question = currentQuestion,
                    currentQuestionIndex = uiState.currentQuestionIndex,
                    totalQuestions = uiState.questions.size,
                    currentScore = uiState.score,
                    selectedAnswerIndex = uiState.selectedAnswerIndex,
                    isAnswerConfirmed = uiState.isAnswerConfirmed,
                    isCorrect = uiState.isCorrect,
                    onSelectAnswer = viewModel::selectAnswer,
                    onConfirm = { text -> viewModel.confirmAnswerWithText(text) },
                    onSkip = viewModel::skipQuestion,
                    onBack = onNavigateBack
                )
            }
            uiState.error != null -> {
                Text(
                    text = uiState.error!!,
                    color = Color.Red,
                    modifier = Modifier.align(Alignment.Center),
                    textAlign = TextAlign.Center
                )
            }
        }

        // Feedback Overlay
        if (uiState.showFeedbackOverlay) {
            FeedbackOverlay(
                isCorrect = uiState.isCorrect ?: false,
                onContinue = viewModel::dismissFeedback
            )
        }
    }
}

@Composable
fun QuestionContent(
    category: String,
    question: MiniChallenge,
    currentQuestionIndex: Int,
    totalQuestions: Int,
    currentScore: Int,
    selectedAnswerIndex: Int?,
    isAnswerConfirmed: Boolean,
    isCorrect: Boolean?,
    onSelectAnswer: (Int) -> Unit,
    onConfirm: (String) -> Unit,
    onSkip: () -> Unit,
    onBack: () -> Unit
) {
    val options = remember(question) {
        listOf(question.correctAnswer, question.optionB, question.optionC, question.optionD).shuffled()
    }

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        // --- Header (Matched to UI) ---
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF1A1A1A))
                    .clickable(onClick = onBack),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.ArrowBackIosNew,
                    contentDescription = "Back",
                    tint = Color.White,
                    modifier = Modifier.size(18.dp)
                )
            }

            Text(
                text = category,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                modifier = Modifier.weight(1f),
                textAlign = TextAlign.Center,
                fontFamily = Sansation
            )

            // Empty box for alignment or can show user profile icon later
            Box(modifier = Modifier.size(44.dp))
        }

        // --- Progress Section ---
        Column(modifier = Modifier.padding(horizontal = 20.dp)) {
            // Bar
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(RoundedCornerShape(3.dp))
                    .background(Color(0xFF333333))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth((currentQuestionIndex + 1).toFloat() / totalQuestions)
                        .fillMaxHeight()
                        .background(Color(0xFF00BFFF)) // Sky Blue
                )
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Question ${currentQuestionIndex + 1} of $totalQuestions",
                    color = Color.Gray,
                    fontSize = 14.sp,
                    fontFamily = Sansation
                )
                Text(
                    text = "$currentScore/$totalQuestions",
                    color = Color(0xFF00BFFF),
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    fontStyle = FontStyle.Italic
                )
            }
        }

        Spacer(modifier = Modifier.height(48.dp))

        // --- Question Text ---
        Text(
            text = question.question,
            style = MaterialTheme.typography.headlineMedium.copy(
                fontWeight = FontWeight.Bold,
                color = Color.White
            ),
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            fontFamily = Sansation
        )

        Spacer(modifier = Modifier.height(48.dp))

        // --- Options Grid ---
        Column(
            modifier = Modifier
                .padding(horizontal = 24.dp)
                .weight(1f),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            options.forEachIndexed { index, option ->
                val isSelected = selectedAnswerIndex == index
                OptionCard(
                    text = option,
                    isSelected = isSelected,
                    onClick = { if (!isAnswerConfirmed) onSelectAnswer(index) }
                )
            }
        }

        // --- Action Buttons ---
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 32.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            if (!isAnswerConfirmed) {
                Button(
                    onClick = { selectedAnswerIndex?.let { onConfirm(options[it]) } },
                    enabled = selectedAnswerIndex != null,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(64.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF00BFFF),
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(32.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "Next Question",
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp,
                            fontFamily = Sansation
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null)
                    }
                }

                Button(
                    onClick = onSkip,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(64.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF808080), // Gray
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(32.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "Skip Question",
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp,
                            fontFamily = Sansation
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null)
                    }
                }
            } else {
                // When confirmed, we wait for dialog "Continue" or show a single Next button
                // But the screenshot shows overlays, so we'll rely on the FeedbackOverlay
            }
        }
    }
}

@Composable
fun OptionCard(
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp)
            .border(
                width = 1.dp,
                color = if (isSelected) Color(0xFFFFD700) else Color(0xFF333333),
                shape = RoundedCornerShape(12.dp)
            )
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF1A1A1A)
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.CenterStart
        ) {
            Text(
                text = text,
                color = Color.White,
                fontSize = 16.sp,
                fontFamily = Sansation,
                modifier = Modifier.padding(horizontal = 20.dp)
            )
        }
    }
}

@Composable
fun FeedbackOverlay(
    isCorrect: Boolean,
    onContinue: () -> Unit
) {
    Dialog(
        onDismissRequest = {},
        properties = DialogProperties(dismissOnBackPress = false, dismissOnClickOutside = false)
    ) {
        Box(
            modifier = Modifier
                .width(300.dp)
                .clip(RoundedCornerShape(24.dp))
                .background(Color.Black)
                .border(1.dp, Color(0xFF333333), RoundedCornerShape(24.dp))
                .padding(24.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                // Main Icon
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .clip(CircleShape)
                        .background(if (isCorrect) Color(0xFF00C853) else Color(0xFFFF5252)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = if (isCorrect) Icons.Default.Check else Icons.Default.Close,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(48.dp)
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = if (isCorrect) "Correct!" else "Oops! Wrong Answer",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 22.sp,
                    fontFamily = Sansation
                )

                if (!isCorrect) {
                  Spacer(modifier = Modifier.height(8.dp))
                  Text(
                      text = "Try again with the next one!",
                      color = Color.Gray,
                      fontSize = 14.sp,
                      textAlign = TextAlign.Center,
                      fontFamily = Sansation
                  )
                }

                Spacer(modifier = Modifier.height(24.dp))

                Button(
                    onClick = onContinue,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isCorrect) Color(0xFF00C853) else Color(0xFFFF5252),
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        text = "Continue",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        fontFamily = Sansation
                    )
                }
            }
        }
    }
}

@Composable
fun GameFinishedScreen(
    score: Int,
    totalQuestions: Int,
    onRetake: () -> Unit,
    onDone: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = Icons.Default.EmojiEvents,
            contentDescription = null,
            tint = Color(0xFFFFD700),
            modifier = Modifier.size(100.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Quiz Completed!",
            style = MaterialTheme.typography.headlineLarge.copy(
                fontWeight = FontWeight.Bold,
                color = Color.White
            ),
            fontFamily = Sansation
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "You scored",
            color = Color.Gray,
            fontSize = 18.sp,
            fontFamily = Sansation
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Large Italic Score (cyan like UI)
        Text(
            text = "$score / $totalQuestions",
            fontSize = 64.sp,
            fontWeight = FontWeight.Black,
            fontStyle = FontStyle.Italic,
            color = Color(0xFF00BFFF),
            fontFamily = Sansation
        )

        Spacer(modifier = Modifier.height(64.dp))

        Button(
            onClick = onRetake,
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF00BFFF),
                contentColor = Color.White
            ),
            shape = RoundedCornerShape(16.dp)
        ) {
            Text(
                text = "Retake Quiz",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                fontFamily = Sansation
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onDone,
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF1A1A1A),
                contentColor = Color(0xFF00BFFF)
            ),
            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF001F33)),
            shape = RoundedCornerShape(16.dp)
        ) {
            Text(
                text = "Done",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                fontFamily = Sansation
            )
        }
    }
}

@Preview(uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
fun MiniChallengeGameScreenPreview() {
    CommentaryBoxTheme {
        MiniChallengeGameScreen(onNavigateBack = {})
    }
}
