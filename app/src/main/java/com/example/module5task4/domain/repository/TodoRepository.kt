package com.example.module5task4.domain.repository

import com.example.module5task4.domain.model.Todo
import kotlinx.coroutines.flow.Flow

interface TodoRepository {
    fun getAllTodos(): Flow<List<Todo>>
    suspend fun addTodo(todo: Todo)
    suspend fun updateTodo(todo: Todo)
    suspend fun deleteTodo(todo: Todo)
    suspend fun importFromJson(todos: List<Todo>)
    suspend fun getCount(): Int
}