package com.example.eisenhower.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.eisenhower.data.AppContainer
import com.example.eisenhower.data.Quadrant
import com.example.eisenhower.data.Task
import com.example.eisenhower.data.TaskRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class TaskUiState(
    val tasks: Map<Quadrant, List<Task>> = emptyMap()
) {
    fun forQuadrant(quadrant: Quadrant): List<Task> = tasks[quadrant].orEmpty()
}

class TaskViewModel(private val repository: TaskRepository) : ViewModel() {

    private val _uiState = MutableStateFlow(TaskUiState())
    val uiState: StateFlow<TaskUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            repository.observeAll().collect { tasks ->
                _uiState.update { state ->
                    state.copy(
                        tasks = Quadrant.entries.associateWith { quadrant ->
                            tasks.filter { it.quadrant == quadrant }
                        }
                    )
                }
            }
        }
    }

    fun addTask(title: String, notes: String, quadrant: Quadrant) {
        viewModelScope.launch {
            repository.addTask(title.trim(), notes.trim(), quadrant)
        }
    }

    fun updateTask(task: Task) {
        viewModelScope.launch {
            repository.updateTask(task)
        }
    }

    fun toggleDone(task: Task) {
        viewModelScope.launch {
            repository.toggleDone(task)
        }
    }

    fun deleteTask(task: Task) {
        viewModelScope.launch {
            repository.deleteTask(task)
        }
    }

    fun restoreTask(task: Task) {
        viewModelScope.launch {
            repository.insertTask(task)
        }
    }

    fun clearQuadrant(quadrant: Quadrant) {
        viewModelScope.launch {
            repository.clearQuadrant(quadrant)
        }
    }

    fun clearCompleted() {
        viewModelScope.launch {
            repository.clearCompleted()
        }
    }

    companion object {
        fun factory(container: AppContainer): ViewModelProvider.Factory = viewModelFactory {
            initializer {
                TaskViewModel(container.repository)
            }
        }
    }
}