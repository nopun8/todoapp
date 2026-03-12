package com.example.todoapp.model

data class Todo(
    var userID: Int,
    var id: Int,
    var title: String,
    var completed: Boolean
)