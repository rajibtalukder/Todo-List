package com.example.todolist.data

import com.example.todolist.domain.TodoDao
import com.example.todolist.domain.TodoRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map


class TodoDataListRepository(private val dao : TodoListDao) : TodoRepository{
    override fun getTodoRepo(): Flow<List<TodoDao>> {
        return dao.getAllTodoList().map { list ->
            list.map {entity ->
                TodoDao(id = entity.id, title = entity.title, isDone = entity.isDone)
            }
        }
    }

    override suspend fun addTodo(todo: TodoDao) {
        dao.insert(TodoEntityDataClass(title = todo.title, isDone = todo.isDone))
    }

    override suspend fun updateTodo(todo: TodoDao) {
        dao.update(TodoEntityDataClass(id = todo.id, title = todo.title, isDone = todo.isDone))
    }

    override suspend fun deleteTodo(todo: TodoDao) {
        dao.delete(TodoEntityDataClass(id = todo.id, title = todo.title, isDone = todo.isDone))
    }

}
