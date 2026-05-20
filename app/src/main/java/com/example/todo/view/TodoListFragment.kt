package com.example.todo.view

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.Navigation
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.todo.R
import com.example.todo.databinding.FragmentTodoListBinding
import com.example.todo.viewmodel.ListTodoViewModel
import androidx.navigation.findNavController
import com.example.todo.model.Todo


class TodoListFragment : Fragment(), TodoItemListener {
    private lateinit var viewModel: ListTodoViewModel
    private var adapter = TodoListAdapter(arrayListOf(), this)
    private lateinit var binding: FragmentTodoListBinding

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel = ViewModelProvider(this).get(ListTodoViewModel::class.java)
        binding.recViewTodo.layoutManager = LinearLayoutManager(context)
        binding.recViewTodo.adapter = adapter
        viewModel.refresh()

        observeViewModel()

        // btn FAB
        binding.fabAdd.setOnClickListener {
            val action = TodoListFragmentDirections.actionCreateTodo()
            it.findNavController().navigate(action)
        }
    }

    fun observeViewModel() {
        viewModel.todoLD.observe(viewLifecycleOwner, Observer {
            adapter.updateTodoList(it)
            if(it.isEmpty()) {
                binding.txtError.text = "Todo still empty. Create a new one now"
            } else {
                binding.txtError.text = ""
            }
        })

        viewModel.todoLoadErrorLD.observe(viewLifecycleOwner, Observer{
            if(it == true) {
                binding.txtError.text="Error occurred while fetching data"
            } else {
                binding.txtError.text=""
            }
        })

        viewModel.loadingLD.observe(viewLifecycleOwner, Observer{
            if(it == true) {
                binding.progressLoad.visibility = View.VISIBLE
            } else {
                binding.progressLoad.visibility = View.GONE
            }
        })
    }
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding = FragmentTodoListBinding.inflate(inflater, container, false)
        return binding.root
        return inflater.inflate(R.layout.fragment_todo_list, container, false)
    }

    override fun onTodoCheck(todo: Todo) {
        viewModel.clearTask(todo)
    }
}