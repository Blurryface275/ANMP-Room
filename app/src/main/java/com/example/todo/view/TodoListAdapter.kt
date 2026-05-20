package com.example.todo.view

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.todo.databinding.TodoItemBinding
import com.example.todo.model.Todo

class TodoListAdapter(val todoList:ArrayList<Todo>, val listener: TodoItemListener)
    : RecyclerView.Adapter<TodoListAdapter.TodoViewHolder>() {
    class TodoViewHolder(var binding: TodoItemBinding):
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int)
    : TodoViewHolder {
        var binding = TodoItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return TodoViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TodoViewHolder, position: Int)
    {
        holder.binding.checkBox.text = todoList[position].title
        holder.binding.checkBox.setOnCheckedChangeListener { cb, isChecked ->
            if(cb.isPressed && isChecked){
                listener.onTodoCheck(todoList[position])}
        }

        holder.binding.checkBox.isChecked = false
    }

    override fun getItemCount(): Int {
        return  todoList.size ;
    }

    fun updateTodoList(newTodoList: List<Todo>) {
        todoList.clear()
        todoList.addAll(newTodoList)
        notifyDataSetChanged()
    }
}






