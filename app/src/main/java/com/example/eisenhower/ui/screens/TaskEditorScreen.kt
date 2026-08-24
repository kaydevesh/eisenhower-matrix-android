package com.example.eisenhower.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.eisenhower.data.Quadrant
import com.example.eisenhower.ui.info
import com.example.eisenhower.ui.rememberQuadrantColors
import com.example.eisenhower.ui.viewmodel.TaskViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskEditorScreen(
    viewModel: TaskViewModel,
    taskId: Long,
    initialQuadrant: Quadrant,
    onDone: () -> Unit,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val existing = remember(taskId, uiState) {
        if (taskId >= 0) {
            uiState.tasks.values.flatten().firstOrNull { it.id == taskId }
        } else null
    }
    val isEditing = existing != null

    var title by remember(taskId) { mutableStateOf("") }
    var notes by remember(taskId) { mutableStateOf("") }
    var quadrant by remember(taskId) { mutableStateOf(initialQuadrant) }

    LaunchedEffect(existing) {
        if (existing != null) {
            title = existing.title
            notes = existing.notes
            quadrant = existing.quadrant
        }
    }

    val canSave = title.isNotBlank()

    fun save() {
        if (!canSave) return
        val trimmedTitle = title.trim()
        val trimmedNotes = notes.trim()
        if (isEditing && existing != null) {
            viewModel.updateTask(
                existing.copy(title = trimmedTitle, notes = trimmedNotes, quadrant = quadrant)
            )
        } else {
            viewModel.addTask(trimmedTitle, trimmedNotes, quadrant)
        }
        onDone()
    }

    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                navigationIcon = {
                    IconButton(onClick = onDone) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                title = { Text(if (isEditing) "Edit Task" else "New Task") },
                actions = {
                    if (isEditing && existing != null) {
                        IconButton(onClick = {
                            viewModel.deleteTask(existing)
                            onDone()
                        }) {
                            Icon(Icons.Default.Delete, contentDescription = "Delete task")
                        }
                    }
                    IconButton(onClick = ::save, enabled = canSave) {
                        Icon(Icons.Default.Check, contentDescription = "Save")
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .imePadding()
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Spacer(modifier = Modifier.height(4.dp))

            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("Task title") },
                placeholder = { Text("e.g. Finish project report") },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = notes,
                onValueChange = { notes = it },
                label = { Text("Notes (optional)") },
                minLines = 2,
                maxLines = 4,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth()
            )

            Text(
                text = "Quadrant",
                style = MaterialTheme.typography.titleSmall
            )

            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    QuadrantOption(
                        quadrant = Quadrant.DO_FIRST,
                        selected = quadrant == Quadrant.DO_FIRST,
                        onClick = { quadrant = Quadrant.DO_FIRST },
                        modifier = Modifier.weight(1f)
                    )
                    QuadrantOption(
                        quadrant = Quadrant.SCHEDULE,
                        selected = quadrant == Quadrant.SCHEDULE,
                        onClick = { quadrant = Quadrant.SCHEDULE },
                        modifier = Modifier.weight(1f)
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    QuadrantOption(
                        quadrant = Quadrant.DELEGATE,
                        selected = quadrant == Quadrant.DELEGATE,
                        onClick = { quadrant = Quadrant.DELEGATE },
                        modifier = Modifier.weight(1f)
                    )
                    QuadrantOption(
                        quadrant = Quadrant.ELIMINATE,
                        selected = quadrant == Quadrant.ELIMINATE,
                        onClick = { quadrant = Quadrant.ELIMINATE },
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
private fun QuadrantOption(
    quadrant: Quadrant,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = rememberQuadrantColors(quadrant)
    val info = quadrant.info()

    Surface(
        onClick = onClick,
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        color = colors.container,
        border = if (selected) BorderStroke(2.dp, colors.accent) else BorderStroke(0.dp, androidx.compose.ui.graphics.Color.Transparent)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = info.title,
                    style = MaterialTheme.typography.titleSmall,
                    color = colors.onContainer,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = info.subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = colors.onContainer.copy(alpha = 0.7f),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            if (selected) {
                Icon(
                    imageVector = Icons.Default.Check,
                    contentDescription = null,
                    tint = colors.accent
                )
            }
        }
    }
}