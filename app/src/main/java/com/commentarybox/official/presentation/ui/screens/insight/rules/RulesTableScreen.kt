package com.commentarybox.official.presentation.ui.screens.insight.rules

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.commentarybox.official.domain.models.Rule
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.commentarybox.official.presentation.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RulesTableScreen(
    viewModel: RulesViewModel = hiltViewModel(),
    onBack: () -> Unit,
    onRuleClick: (Rule) -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    Scaffold(
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(DarkBackground)
                    .statusBarsPadding()
                    .padding(horizontal = 8.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBack) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = OnDark
                    )
                }
                Text(
                    text = "Rules",
                    style = MaterialTheme.typography.displayLarge.copy(
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = Sansation
                    ),
                    color = OnDark
                )
            }
        },
        containerColor = Color.Black
    ) { padding ->
        Column(modifier = Modifier.padding(padding).background(DarkBackground)) {
            // Removed table header as per redesign

            when (val state = uiState) {
                is RulesUiState.Loading -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator(color = AppYellow)
                    }
                }
                is RulesUiState.Error -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text(state.message, color = Color.Red)
                    }
                }
                is RulesUiState.Success -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        items(state.rules) { rule ->
                            RuleCard(rule = rule, onClick = { onRuleClick(rule) })
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun RuleCard(rule: Rule, onClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(vertical = 8.dp)
    ) {
        Text(
            text = rule.title,
            style = MaterialTheme.typography.titleMedium.copy(
                fontWeight = FontWeight.Bold,
                fontFamily = Sansation
            ),
            color = OnDark
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = rule.description,
            style = MaterialTheme.typography.bodyMedium.copy(
                lineHeight = 20.sp,
                fontFamily = Sansation
            ),
            color = OnDarkSecondary
        )
        Spacer(modifier = Modifier.height(16.dp))
    }
}
