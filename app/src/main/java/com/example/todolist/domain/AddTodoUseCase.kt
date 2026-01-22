package com.example.todolist.domain


class AddTodoUseCase(private  val  todoRepository: TodoRepository) {
    suspend fun execute(title : String){
            todoRepository.addTodo(TodoDao(title = title, isDone = false))
    }
}