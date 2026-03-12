package com.example.commentarybox.presentation.ui.screens.insight.facts

import androidx.compose.foundation.background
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
import com.example.commentarybox.presentation.ui.theme.Sansation
import com.example.commentarybox.presentation.ui.screens.insight.facts.SampleFacts
import com.example.commentarybox.presentation.ui.screens.insight.facts.FactCategory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FactsTableScreen(
    onBack: () -> Unit
) {
    // Reusing sample facts or providing local ones if needed
    val facts = SampleFacts.facts

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Facts Table", fontFamily = Sansation, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Black,
                    titleContentColor = Color.White
                )
            )
        },
        containerColor = Color.Black
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            // Table Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White.copy(alpha = 0.05f))
                    .padding(vertical = 12.dp, horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Category", Modifier.weight(0.8f), fontSize = 12.sp, color = Color.Gray, fontFamily = Sansation)
                Text("Fact", Modifier.weight(2.2f), fontSize = 12.sp, color = Color.Gray, fontFamily = Sansation)
            }

            LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(facts) { fact ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 16.dp, horizontal = 16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = fact.category.displayName,
                            modifier = Modifier.weight(0.8f),
                            color = Color(0xFFF9EA32),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            fontFamily = Sansation
                        )
                        Text(
                            text = fact.factText,
                            modifier = Modifier.weight(2.2f),
                            color = Color.White,
                            fontSize = 14.sp,
                            fontFamily = Sansation
                        )
                    }
                    HorizontalDivider(color = Color.White.copy(alpha = 0.05f), modifier = Modifier.padding(horizontal = 16.dp))
                }
            }
        }
    }
}
