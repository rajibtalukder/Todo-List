package com.example.todolist.domain


data class TodoDao(
    var id : Int =0,
    var title : String,
    var isDone: Boolean = false
)
