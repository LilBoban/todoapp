package com.example.todoapp.domain

import com.example.todoapp.data.TasksRepository
import com.example.todoapp.data.model.TaskEntity
import com.example.todoapp.data.model.TaskState
import javax.inject.Inject

interface UpdateTaskStateUseCase {
    suspend operator fun invoke(
        task: TaskEntity,
        taskState: TaskState
    )
}

class UpdateTaskUseCaseImpl @Inject constructor(
    private val repository: TasksRepository
): UpdateTaskStateUseCase{
    override suspend fun invoke(task: TaskEntity, taskState: TaskState) =
        repository.updatetaskState(
            taskEntity = task,
            taskState = taskState
        )
}
