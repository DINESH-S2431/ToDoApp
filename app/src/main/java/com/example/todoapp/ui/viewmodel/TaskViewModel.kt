package com.example.todoapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todoapp.data.local.entity.TaskEntity
import com.example.todoapp.data.repository.TaskRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch


data class TaskUiState(
    val allTasks: List<TaskEntity> = emptyList(),
    val pendingTasks: List<TaskEntity> = emptyList()
)

class TaskViewModel(private val repo: TaskRepository) : ViewModel() {

    private val _uiState = MutableStateFlow(TaskUiState())
    val uiState: StateFlow<TaskUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            combine(repo.allTasks, repo.pendingTasks) { all, pending ->
                TaskUiState(allTasks = all, pendingTasks = pending)
            }.collect { _uiState.value = it }
        }
        checkAndUpdateTasks()
    }

    fun addTask(title: String, desc: String, dueDateTime: Long) = viewModelScope.launch {
        repo.insert(TaskEntity(title = title, description = desc, dueDateTime = dueDateTime))
    }

    fun updateTask(task: TaskEntity) = viewModelScope.launch { repo.update(task) }

    fun deleteTask(task: TaskEntity) = viewModelScope.launch { repo.delete(task) }

    fun toggleComplete(task: TaskEntity) = viewModelScope.launch {
        repo.update(task.copy(isCompleted = !task.isCompleted))
    }

    fun checkAndUpdateTasks() {
        viewModelScope.launch {

            val now = System.currentTimeMillis()

            repo.allTasks.collect { tasks ->
                tasks.forEach { task ->
                    if (!task.isCompleted && task.dueDateTime < now) {
                        repo.update(task.copy(isCompleted = true))
                    }
                }
            }
        }
    }
}
