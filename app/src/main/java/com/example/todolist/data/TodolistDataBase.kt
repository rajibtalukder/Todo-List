package com.example.todolist.data

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [TodoEntityDataClass::class], version = 1, exportSchema = false)
abstract class TodolistDataBase : RoomDatabase(){
    abstract fun todoDao() : TodoListDao
}