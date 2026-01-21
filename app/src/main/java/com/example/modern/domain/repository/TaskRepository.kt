package com.example.modern.domain.repository

import com.example.modern.domain.model.Task
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow

interface TaskRepository{
    fun getTasks(): Flow<List<Task>>
    suspend fun addTask(task: Task)
    suspend fun deleteTask(task: Task)
    suspend fun updateTask(task: Task)

}