package com.example.module5task4.domain.model

data class Todo(
    val id: Int = 0,
    val title: String,
    val description: String,
    val isCompleted: Boolean
)