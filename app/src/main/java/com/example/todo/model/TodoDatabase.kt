package com.example.todo.model
import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = arrayOf(Todo::class), version = 1) // entities berisi table apa yang ada di dalam databasenya
abstract class TodoDatabase: RoomDatabase() {
    //masukkkan dao di sini
    abstract fun todoDao(): TodoDao

    companion object{
        @Volatile private var instance: TodoDatabase ?= null
        private val LOCK = Any()

        fun buildDatabase(context: Context) = Room.databaseBuilder(
            context.applicationContext,
            TodoDatabase::class.java,
            "newtododb"
        ).build()

        operator fun invoke(context: Context) {
            if(instance!=null) {
                synchronized(LOCK) { // -> LOCK artinya selama ada yang menguci duluan,thread lainnya gabole akses
                    instance ?: buildDatabase(context).also {
                        instance = it
                    }
                }
            }
        }
    }


}