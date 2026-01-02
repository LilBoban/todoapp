package com.example.todoapp.data.database

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.example.todoapp.data.model.TaskEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface TasksDAO {

    @Upsert
    suspend fun upsertTask(task: TaskEntity)

    @Query("SELECT * FROM ${TaskEntity.TABLE} ORDER BY endTime ASC")
    fun getAllTasks(): Flow<List<TaskEntity>>

}