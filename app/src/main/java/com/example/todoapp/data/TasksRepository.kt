package com.example.todoapp.data

import com.example.todoapp.data.database.TasksDAO
import com.example.todoapp.data.model.TaskEntity
import com.example.todoapp.data.model.TaskState
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

interface TasksRepository {
    fun getTasks(): Flow<List<TaskEntity>>
    suspend fun updatetaskState(taskEntity: TaskEntity, taskState: TaskState)

    suspend fun createTask(taskEntity: TaskEntity)
}

class TasksRepositoryImpl @Inject constructor(
    private val dao: TasksDAO,
): TasksRepository {
    override fun getTasks(): Flow<List<TaskEntity>> =dao.getAllTasks()

    override suspend fun updatetaskState(taskEntity: TaskEntity, taskState: TaskState) =
        dao.upsertTask(
            taskEntity.copy(
                state = taskState
            )
        )

    override suspend fun createTask(taskEntity: TaskEntity) {
        dao.upsertTask(
            taskEntity
        )
    }
}