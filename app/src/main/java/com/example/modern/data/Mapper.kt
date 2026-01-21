package com.example.modern.data

import com.example.modern.domain.model.Task

fun TaskEntity.toDomain() = Task(id, title, isCompleted, description = description)
fun Task.toEntity() = TaskEntity(id, title, isCompleted = isCompleted,description=description)