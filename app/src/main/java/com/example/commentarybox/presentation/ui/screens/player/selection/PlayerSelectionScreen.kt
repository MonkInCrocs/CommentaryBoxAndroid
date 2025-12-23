package com.example.commentarybox.presentation.ui.screens.player.selection

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.commentarybox.presentation.ui.theme.CommentaryBoxTheme
import com.example.commentarybox.presentation.ui.theme.SelectionPurple


@Composable
fun PlayerSelectionScreen(
    viewModel: PlayerSelectionViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit,
    onDone: (List<SelectablePlayer>) -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    PlayerSelectionScreenContent(
        uiState = uiState,
        onNavigateBack = onNavigateBack,
        onSearchQueryChange = { viewModel.onSearchQueryChange(it) },
        onPlayerToggle = { viewModel.onPlayerToggle(it) },
        onDone = { onDone(uiState.players.filter { it.isSelected }) }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlayerSelectionScreenContent(
    uiState: PlayerSelectionUiState,
    onNavigateBack: () -> Unit,
    onSearchQueryChange: (String) -> Unit,
    onPlayerToggle: (String) -> Unit,
    onDone: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "SELECT PLAYERS",
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.Bold
                        )
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background,
                    titleContentColor = MaterialTheme.colorScheme.onBackground
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(paddingValues)
        ) {
            // Search Bar
            OutlinedTextField(
                value = uiState.searchQuery,
                onValueChange = onSearchQueryChange,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                placeholder = {
                   Text(
                       "Search for players",
                       style = MaterialTheme.typography.bodyMedium
                   )
                },
                textStyle = MaterialTheme.typography.bodyLarge,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = SelectionPurple,
                    focusedLabelColor = SelectionPurple,
                    cursorColor = SelectionPurple,
                    unfocusedContainerColor = SelectionPurple.copy(alpha = 0.1f),
                    focusedContainerColor = SelectionPurple.copy(alpha = 0.15f)
                ),
                shape = RoundedCornerShape(8.dp),
                singleLine = true
            )

            // Player List
            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(uiState.filteredPlayers) { player ->
                    PlayerSelectionItem(
                        player = player,
                        onToggle = { onPlayerToggle(player.id) },
                        enabled = player.isSelected || uiState.selectedCount < uiState.maxSelections
                    )
                }
            }

            // Done Button
            Button(
                onClick = onDone,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .height(52.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = SelectionPurple
                ),
                shape = RoundedCornerShape(8.dp),
                enabled = uiState.selectedCount == uiState.maxSelections
            ) {
                Text(
                    "Done",
                    style = MaterialTheme.typography.bodyLarge.copy(
                        fontWeight = FontWeight.Bold
                    )
                )
            }
        }
    }
}

@Composable
fun PlayerSelectionItem(
    player: SelectablePlayer,
    onToggle: () -> Unit,
    enabled: Boolean,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .background(
                if (enabled) MaterialTheme.colorScheme.surface
                else MaterialTheme.colorScheme.surface.copy(alpha = 0.5f)
            )
            .clickable(enabled = enabled) { onToggle() }
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.weight(1f)
        ) {
            // Player Image Placeholder
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.surfaceVariant),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = player.name.split(" ").mapNotNull { it.firstOrNull() }.take(2).joinToString(""),
                    style = MaterialTheme.typography.labelLarge.copy(
                        fontWeight = FontWeight.Bold
                    ),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column {
                Text(
                    text = player.name,
                    style = MaterialTheme.typography.bodyLarge.copy(
                        fontWeight = FontWeight.Bold
                    ),
                    color = if (enabled) MaterialTheme.colorScheme.onSurface
                    else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                )
                Text(
                    text = player.country,
                    style = MaterialTheme.typography.bodyMedium,
                    color = if (enabled) MaterialTheme.colorScheme.onSurfaceVariant
                    else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
                )
            }
        }

        // Checkbox
        Checkbox(
            checked = player.isSelected,
            onCheckedChange = { onToggle() },
            enabled = enabled,
            colors = CheckboxDefaults.colors(
                checkedColor = SelectionPurple,
                checkmarkColor = Color.White
            )
        )
    }
}

@Preview(
    name = "Player Selection Screen – Dark",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun PlayerSelectionScreenPreview() {
    val previewState = PlayerSelectionUiState(
        players = PlayerSelectionDummyData.players,
        filteredPlayers = PlayerSelectionDummyData.players,
        selectedCount = 2
    )

    CommentaryBoxTheme {
        PlayerSelectionScreenContent(
            uiState = previewState,
            onNavigateBack = {},
            onSearchQueryChange = {},
            onPlayerToggle = {},
            onDone = {}
        )
    }
}
