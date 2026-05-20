package com.example.todo.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.example.todo.model.Todo
import com.example.todo.model.TodoDatabase
import com.example.todo.util.buildDb
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import kotlin.coroutines.CoroutineContext

class DetailTodoViewModel(application: Application)
    :AndroidViewModel(application), CoroutineScope {
        private  val job = Job()
    override val coroutineContext: CoroutineContext
        get() = job + Dispatchers.IO

    fun insert(todo: Todo) {
        launch{
            buildDb(getApplication()).todoDao().insert(todo)
        }
    }
}