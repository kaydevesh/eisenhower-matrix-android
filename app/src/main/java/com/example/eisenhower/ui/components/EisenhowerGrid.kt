package com.example.eisenhower.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.eisenhower.data.Quadrant
import com.example.eisenhower.data.Task
import com.example.eisenhower.ui.viewmodel.TaskUiState

@Composable
fun EisenhowerGrid(
    uiState: TaskUiState,
    onAddTask: (Quadrant) -> Unit,
    onToggleDone: (Task) -> Unit,
    onEditTask: (Task) -> Unit,
    onDeleteTask: (Task) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxSize()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 28.dp, top = 4.dp, end = 12.dp, bottom = 4.dp)
        ) {
            AxisLabel("URGENT", Modifier.weight(1f))
            AxisLabel("NOT URGENT", Modifier.weight(1f))
        }

        Row(modifier = Modifier.weight(1f)) {
            Column(
                modifier = Modifier
                    .width(28.dp)
                    .fillMaxHeight()
            ) {
                Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
                    VerticalAxisLabel("IMPORTANT")
                }
                Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
                    VerticalAxisLabel("NOT IMPORTANT")
                }
            }

            Column(modifier = Modifier.weight(1f)) {
                Row(modifier = Modifier.weight(1f)) {
                    QuadrantCard(
                        quadrant = Quadrant.DO_FIRST,
                        tasks = uiState.forQuadrant(Quadrant.DO_FIRST),
                        onAddTask = { onAddTask(Quadrant.DO_FIRST) },
                        onToggleDone = onToggleDone,
                        onEditTask = onEditTask,
                        onDeleteTask = onDeleteTask,
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .padding(start = 12.dp, top = 2.dp, end = 2.dp, bottom = 2.dp)
                    )
                    QuadrantCard(
                        quadrant = Quadrant.SCHEDULE,
                        tasks = uiState.forQuadrant(Quadrant.SCHEDULE),
                        onAddTask = { onAddTask(Quadrant.SCHEDULE) },
                        onToggleDone = onToggleDone,
                        onEditTask = onEditTask,
                        onDeleteTask = onDeleteTask,
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .padding(start = 2.dp, top = 2.dp, end = 6.dp, bottom = 2.dp)
                    )
                }

                Row(modifier = Modifier.weight(1f)) {
                    QuadrantCard(
                        quadrant = Quadrant.DELEGATE,
                        tasks = uiState.forQuadrant(Quadrant.DELEGATE),
                        onAddTask = { onAddTask(Quadrant.DELEGATE) },
                        onToggleDone = onToggleDone,
                        onEditTask = onEditTask,
                        onDeleteTask = onDeleteTask,
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .padding(start = 12.dp, top = 2.dp, end = 2.dp, bottom = 2.dp)
                    )
                    QuadrantCard(
                        quadrant = Quadrant.ELIMINATE,
                        tasks = uiState.forQuadrant(Quadrant.ELIMINATE),
                        onAddTask = { onAddTask(Quadrant.ELIMINATE) },
                        onToggleDone = onToggleDone,
                        onEditTask = onEditTask,
                        onDeleteTask = onDeleteTask,
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .padding(start = 2.dp, top = 2.dp, end = 6.dp, bottom = 6.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun AxisLabel(text: String, modifier: Modifier = Modifier) {
    Text(
        text = text,
        modifier = modifier,
        textAlign = TextAlign.Center,
        style = MaterialTheme.typography.labelSmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant
    )
}

@Composable
private fun VerticalAxisLabel(text: String) {
    Text(
        text = text,
        maxLines = 1,
        softWrap = false,
        style = MaterialTheme.typography.labelSmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier
            .wrapContentSize(unbounded = true)
            .graphicsLayer { rotationZ = -90f }
    )
}