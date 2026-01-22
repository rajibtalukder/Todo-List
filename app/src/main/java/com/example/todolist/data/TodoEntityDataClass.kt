package com.example.todolist.data

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "myTodoTable")
data class TodoEntityDataClass(
    @PrimaryKey(autoGenerate = true)
    var id : Int =0,
    var title : String,
    var isDone: Boolean = false
)
