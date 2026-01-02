package com.example.todoapp.di

import android.app.Application
import android.content.Context
import androidx.room.Room
import com.example.todoapp.data.TasksRepository
import com.example.todoapp.data.TasksRepositoryImpl
import com.example.todoapp.data.database.TaskDatabase
import com.example.todoapp.data.database.TasksDAO
import com.example.todoapp.domain.CreateTaskUseCase
import com.example.todoapp.domain.CreateTaskUseCaseImpl
import com.example.todoapp.domain.GetTaskUseCase
import com.example.todoapp.domain.GetTaskUseCaseImpl
import com.example.todoapp.domain.UpdateTaskStateUseCase
import com.example.todoapp.domain.UpdateTaskUseCaseImpl

import dagger.Binds
import dagger.Module
import dagger.Provides
import javax.inject.Singleton

@Module
interface AppBindsModule {
    @Binds
    @Singleton
    fun bindTasksRepository(impl: TasksRepositoryImpl): TasksRepository

    @Binds
    @Singleton
    fun bindGetTasksUseCase(impl: GetTaskUseCaseImpl): GetTaskUseCase

    @Binds
    @Singleton
    fun bindUpdateTasksStateUseCase(impl: UpdateTaskUseCaseImpl): UpdateTaskStateUseCase

    @Binds
    @Singleton
    fun bindCreateTaskUseCase(impl: CreateTaskUseCaseImpl): CreateTaskUseCase

    companion object{

        @Provides
        fun provideContext(
            app: Application
        ): Context =
            app.applicationContext

        @Provides
        @Singleton
        fun provideDb(
            context: Context,
        ): TaskDatabase =
            Room.databaseBuilder(
                context,
                TaskDatabase::class.java,
                "tasks.db"
            ).build()

        @Provides
        @Singleton
        fun provideDao(
            db: TaskDatabase
        ): TasksDAO =
            db.tasksDAO
    }

}
