package com.example.todolist.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface TodoListDao {
    @Query(value = "SELECT * FROM myTodoTable")
    fun getAllTodoList() : Flow<List<TodoEntityDataClass>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(todo : TodoEntityDataClass)

    @Update
    suspend fun update(todo : TodoEntityDataClass)

    @Delete
    suspend fun delete(todo : TodoEntityDataClass)

}