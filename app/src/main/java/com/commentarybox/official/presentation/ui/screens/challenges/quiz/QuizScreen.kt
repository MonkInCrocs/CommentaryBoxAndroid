package com.commentarybox.official.presentation.ui.screens.challenges.quiz

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.commentarybox.official.presentation.ui.theme.CommentaryBoxTheme
import com.commentarybox.official.presentation.ui.theme.Sansation
import com.commentarybox.official.presentation.ui.theme.SelectionPurple

@Composable
fun QuizScreen(
    viewModel: QuizViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    QuizScreenContent(
        uiState = uiState,
        onNavigateBack = onNavigateBack,
        onSelectAnswer = viewModel::selectAnswer,
        onSubmit = viewModel::submitAnswer,
        onNext = viewModel::nextQuestion,
        onRetry = viewModel::retryQuiz
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizScreenContent(
    uiState: QuizUiState,
    onNavigateBack: () -> Unit,
    onSelectAnswer: (Int) -> Unit,
    onSubmit: () -> Unit,
    onNext: () -> Unit,
    onRetry: () -> Unit
) {
    Scaffold(
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.background)
                    .statusBarsPadding()
                    .padding(horizontal = 8.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onNavigateBack) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = MaterialTheme.colorScheme.onBackground
                    )
                }
                Text(
                    text = uiState.challengeName.uppercase(),
                    style = MaterialTheme.typography.displayLarge.copy(
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = Sansation
                    ),
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(paddingValues)
        ) {
            when {
                uiState.showResult -> {
                    ResultScreen(
                        result = uiState.result!!,
                        onRetry = onRetry,
                        onBack = onNavigateBack
                    )
                }
                else -> {
                    QuizQuestionScreen(
                        uiState = uiState,
                        onSelectAnswer = onSelectAnswer,
                        onSubmit = onSubmit,
                        onNext = onNext
                    )
                }
            }
        }
    }
}

@Composable
fun QuizQuestionScreen(
    uiState: QuizUiState,
    onSelectAnswer: (Int) -> Unit,
    onSubmit: () -> Unit,
    onNext: () -> Unit
) {
    val currentQuestion = uiState.currentQuestion ?: return

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Progress Text
        Text(
            text = uiState.progressText,
            style = MaterialTheme.typography.bodyMedium.copy(
                fontWeight = FontWeight.Medium
            ),
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Progress Bar
        LinearProgressIndicator(
            progress = { uiState.progress },
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(4.dp)),
            color = SelectionPurple,
            trackColor = MaterialTheme.colorScheme.surfaceVariant
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Score Display
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Score: ${uiState.currentScore}",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold
                ),
                color = SelectionPurple
            )
            Text(
                text = "Correct: ${uiState.correctAnswers}/${uiState.totalQuestions}",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Question Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(
                modifier = Modifier.padding(20.dp)
            ) {
                // Question Icon
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(100.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "🏏",
                        style = MaterialTheme.typography.displayLarge
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Question Text
                Text(
                    text = currentQuestion.questionText,
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.Bold
                    ),
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Start
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Answer Options
        currentQuestion.options.forEachIndexed { index, option ->
            AnswerOptionButton(
                text = option,
                optionLabel = ('A' + index).toString(),
                isSelected = uiState.selectedAnswerIndex == index,
                isCorrect = if (uiState.isSubmitted) index == currentQuestion.correctAnswerIndex else null,
                isWrong = if (uiState.isSubmitted)
                    uiState.selectedAnswerIndex == index && index != currentQuestion.correctAnswerIndex
                else false,
                onClick = { if (!uiState.isSubmitted) onSelectAnswer(index) },
                modifier = Modifier.padding(vertical = 6.dp)
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        // Explanation (if submitted)
        if (uiState.isSubmitted && currentQuestion.explanation.isNotEmpty()) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "💡",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        text = currentQuestion.explanation,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }

        // Submit/Next Button
        Button(
            onClick = {
                if (uiState.isSubmitted) {
                    onNext()
                } else {
                    onSubmit()
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            enabled = uiState.canSubmit,
            colors = ButtonDefaults.buttonColors(
                containerColor = SelectionPurple,
                disabledContainerColor = MaterialTheme.colorScheme.surfaceVariant
            ),
            shape = RoundedCornerShape(8.dp)
        ) {
            Text(
                text = if (uiState.isSubmitted) {
                    if (uiState.isLastQuestion) "VIEW RESULTS" else "NEXT QUESTION"
                } else {
                    "SUBMIT ANSWER"
                },
                style = MaterialTheme.typography.bodyLarge.copy(
                    fontWeight = FontWeight.Bold
                )
            )
        }

        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Composable
fun AnswerOptionButton(
    text: String,
    optionLabel: String,
    isSelected: Boolean,
    isCorrect: Boolean?,
    isWrong: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val backgroundColor = when {
        isCorrect == true -> Color(0xFF4CAF50).copy(alpha = 0.15f)
        isWrong -> Color(0xFFF44336).copy(alpha = 0.15f)
        isSelected -> SelectionPurple.copy(alpha = 0.15f)
        else -> MaterialTheme.colorScheme.surface
    }

    val borderColor = when {
        isCorrect == true -> Color(0xFF4CAF50)
        isWrong -> Color(0xFFF44336)
        isSelected -> SelectionPurple
        else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)
    }

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
            .border(2.dp, borderColor, RoundedCornerShape(12.dp)),
        color = backgroundColor,
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Option Label (A, B, C, D)
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(
                        when {
                            isCorrect == true -> Color(0xFF4CAF50)
                            isWrong -> Color(0xFFF44336)
                            isSelected -> SelectionPurple
                            else -> MaterialTheme.colorScheme.surfaceVariant
                        }
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = when {
                        isCorrect == true -> "✓"
                        isWrong -> "✗"
                        else -> optionLabel
                    },
                    style = MaterialTheme.typography.labelLarge.copy(
                        fontWeight = FontWeight.Bold
                    ),
                    color = if (isCorrect == true || isWrong || isSelected) {
                        Color.White
                    } else {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    }
                )
            }

            // Option Text
            Text(
                text = text,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
fun ResultScreen(
    result: QuizResultDisplay,
    onRetry: () -> Unit,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Result Icon
        Text(
            text = if (result.passed) "🎉" else "😔",
            style = MaterialTheme.typography.displayLarge,
            fontSize = MaterialTheme.typography.displayLarge.fontSize * 3
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Result Title
        Text(
            text = if (result.passed) "Excellent!" else "Keep Trying!",
            style = MaterialTheme.typography.headlineLarge.copy(
                fontWeight = FontWeight.Bold
            ),
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Score Percentage
        Text(
            text = "${result.scorePercentage}%",
            style = MaterialTheme.typography.displayLarge.copy(
                fontWeight = FontWeight.Bold
            ),
            color = SelectionPurple
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Result Message
        Text(
            text = result.message,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Stats Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                StatRow("Total Questions", result.totalQuestions.toString())
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                StatRow("Correct Answers", result.correctAnswers.toString(), Color(0xFF4CAF50))
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                StatRow("Wrong Answers", result.wrongAnswers.toString(), Color(0xFFF44336))
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                StatRow("Accuracy", "${result.scorePercentage}%", SelectionPurple)
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Try Again Button
        Button(
            onClick = onRetry,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = SelectionPurple
            ),
            shape = RoundedCornerShape(8.dp)
        ) {
            Text(
                "TRY AGAIN",
                style = MaterialTheme.typography.bodyLarge.copy(
                    fontWeight = FontWeight.Bold
                )
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Back Button
        OutlinedButton(
            onClick = onBack,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = SelectionPurple
            ),
            border = androidx.compose.foundation.BorderStroke(2.dp, SelectionPurple),
            shape = RoundedCornerShape(8.dp)
        ) {
            Text(
                "BACK TO CHALLENGES",
                style = MaterialTheme.typography.bodyLarge.copy(
                    fontWeight = FontWeight.Bold
                )
            )
        }
    }
}

@Composable
fun StatRow(
    label: String,
    value: String,
    valueColor: Color = MaterialTheme.colorScheme.onSurface
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Text(
            text = value,
            style = MaterialTheme.typography.titleLarge.copy(
                fontWeight = FontWeight.Bold
            ),
            color = valueColor
        )
    }
}

@Preview(
    name = "Quiz Screen – Dark",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun QuizScreenPreview() {
    val previewState = QuizUiState(
        challengeName = "Famous Records",
        questions = QuizDummyData.famousRecordsQuestions,
        currentQuestionIndex = 0,
        selectedAnswerIndex = null
    )

    CommentaryBoxTheme {
        QuizScreenContent(
            uiState = previewState,
            onNavigateBack = {},
            onSelectAnswer = {},
            onSubmit = {},
            onNext = {},
            onRetry = {}
        )
    }
}

@Preview(
    name = "Result Screen – Dark",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun ResultScreenPreview() {
    val previewResult = QuizResultDisplay(
        totalQuestions = 10,
        correctAnswers = 8,
        wrongAnswers = 2,
        scorePercentage = 80
    )

    CommentaryBoxTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            ResultScreen(
                result = previewResult,
                onRetry = {},
                onBack = {}
            )
        }
    }
}