package com.example.todolist.domain

import kotlinx.coroutines.flow.Flow


interface TodoRepository {
     fun getTodoRepo () : Flow<List<TodoDao>>

    suspend fun addTodo(todo : TodoDao)
    suspend fun updateTodo(todo : TodoDao)
    suspend fun deleteTodo(todo : TodoDao)
}