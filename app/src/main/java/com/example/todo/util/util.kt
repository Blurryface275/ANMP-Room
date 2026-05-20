package com.example.todo.util

import android.content.Context
import androidx.room.Room
import com.example.todo.model.TodoDao
import com.example.todo.model.TodoDatabase

val DB_NAME = "tododb"

fun buildDb(context: Context): TodoDatabase{
    val db = TodoDatabase.buildDatabase(context)
    return db
}