package com.example.todolist.presentation

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.Room
import com.example.todolist.data.TodoDataListRepository
import com.example.todolist.data.TodolistDataBase
import com.example.todolist.domain.AddTodoUseCase
import com.example.todolist.domain.TodoDao
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch


open class TodoListViewModel (application: Application) : AndroidViewModel(application) {

    private val db = Room.databaseBuilder(
        application,
        TodolistDataBase::class.java,
        "my-todolist-db"
    ).build()

    private val todoRepository = TodoDataListRepository(db.todoDao())
    private  val addTodoUseCase = AddTodoUseCase(todoRepository)

    open val todos = todoRepository.getTodoRepo().stateIn(
        viewModelScope, SharingStarted.Lazily, emptyList()
    )

    fun addTodo(title : String){
        viewModelScope.launch {
            addTodoUseCase.execute(title)
        }
    }

    fun toggleTodoDone(todo : TodoDao){
        viewModelScope.launch {
            todoRepository.updateTodo(todo.copy(isDone = !todo.isDone))
        }
    }

    fun editTodo(todo : TodoDao, newTitle : String){
        viewModelScope.launch {
            if(newTitle.isNotBlank()){
                todoRepository.updateTodo(todo.copy(title = newTitle))
            }
        }
    }

    fun deleteTodo(todo : TodoDao){
        viewModelScope.launch {
            todoRepository.deleteTodo(todo)
        }
    }




}