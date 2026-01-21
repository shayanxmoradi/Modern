package com.example.modern.domain.repository

import com.example.modern.data.TaskDao
import com.example.modern.data.toDomain
import com.example.modern.data.toEntity
import com.example.modern.domain.model.Task
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class TaskRepositoryImpl(private val dao: TaskDao) : TaskRepository {
    override fun getTasks(): Flow<List<Task>> {
        return dao.getAllTasks().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override suspend fun addTask(task: Task) = dao.insertTask(task.toEntity())
    override suspend fun deleteTask(task: Task) = dao.deleteTask(task.toEntity())
    override suspend fun updateTask(task: Task) = dao.updateTask(task.toEntity())
}