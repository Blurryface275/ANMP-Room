package com.example.todo.view

import com.example.todo.model.Todo

interface TodoItemListener {
    fun onTodoCheck(todo: Todo)
}