package com.example.module5task4.data.model

// Модель для парсинга JSON из assets/todos.json
data class TodoDataModel(
    val title: String,
    val description: String,
    val isCompleted: Boolean
)