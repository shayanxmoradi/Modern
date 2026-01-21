package com.example.modern.domain.usecase

import com.example.modern.domain.model.Task
import com.example.modern.domain.repository.TaskRepository
import javax.inject.Inject

//bussiness logic check
class AddTaskUseCase @Inject constructor(private val repository: TaskRepository) {
    suspend operator fun invoke(task: Task) = if(task.title.isNotEmpty()) repository.addTask(task) else throw IllegalArgumentException("Task title cannot be empty")
}