package com.example.todoapp.presenter.create

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todoapp.data.model.TaskEntity
import com.example.todoapp.data.model.TaskState
import com.example.todoapp.domain.CreateTaskUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject

class CreateViewModel @Inject constructor(
    private val createTaskUseCase: CreateTaskUseCase
): ViewModel() {
    private var startDate: Long? = null
    private var endDate: Long? = null

    fun createTask(
        title: String?,
        description: String?,
    ){
        viewModelScope.launch(Dispatchers.IO) {
            createTaskUseCase(
                TaskEntity(
                    title=title!!,
                    description = description!!,
                    startTime = startDate!!,
                    endTime = endDate!!,
                    state = TaskState.TODO,
                )
            )
        }
    }

    fun saveDates(start: Long?, end: Long?){
        startDate = start
        endDate = end
    }

}