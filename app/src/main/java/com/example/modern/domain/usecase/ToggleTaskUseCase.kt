package com.example.modern.domain.usecase

import com.example.modern.domain.model.Task
import com.example.modern.domain.repository.TaskRepository
import javax.inject.Inject

class ToggleTaskUseCase @Inject constructor (private val repository: TaskRepository)  {
    suspend operator fun invoke(task: Task)= repository.updateTask(task = task.copy(isCompleted = !task.isCompleted))
}