package com.example.modern.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.modern.domain.model.Task
import com.example.modern.domain.repository.TaskRepository
import com.example.modern.domain.usecase.AddTaskUseCase
import com.example.modern.domain.usecase.DeleteTaskUseCAse
import com.example.modern.domain.usecase.GetTasksUseCase
import com.example.modern.domain.usecase.ToggleTaskUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
@HiltViewModel
class TaskViewModel @Inject constructor(
    private val getTasksUseCase: GetTasksUseCase,
    private val addTaskUseCase: AddTaskUseCase,
    private val deleteTaskUseCase: DeleteTaskUseCAse,
    private val toggleTaskUseCase: ToggleTaskUseCase
) : ViewModel() {
    private val _tasks = MutableStateFlow<List<Task>>(emptyList())
    val tasks: StateFlow<List<Task>> = _tasks.asStateFlow()


    init {
        loadTasks()
    }

    private fun loadTasks() {
        viewModelScope.launch {
            getTasksUseCase().collect { taskList ->
                _tasks.value = taskList
            }
        }
    }

    fun addTask(title: String, id: Int, isCompleted: Boolean, description: String) {
        viewModelScope.launch {
            addTaskUseCase(
                Task(
                    title = title,
                    id = id,
                    isCompleted = isCompleted,
                    description = description
                )
            )
        }
    }

    fun toggleTask(task: Task) {
        viewModelScope.launch {
            toggleTaskUseCase(task)
        }
    }

    fun deleteTask(task: Task) {
        viewModelScope.launch {
            deleteTaskUseCase(task)
        }
    }


}