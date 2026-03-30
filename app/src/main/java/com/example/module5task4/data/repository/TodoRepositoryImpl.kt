package com.example.module5task4.data.repository

import com.example.module5task4.data.local.TodoDao
import com.example.module5task4.data.local.TodoEntity
import com.example.module5task4.domain.model.Todo
import com.example.module5task4.domain.repository.TodoRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class TodoRepositoryImpl(private val dao: TodoDao) : TodoRepository {

    override fun getAllTodos(): Flow<List<Todo>> =
        dao.getAllTodos().map { list -> list.map { it.toDomain() } }

    override suspend fun addTodo(todo: Todo) =
        dao.insertTodo(todo.toEntity())

    override suspend fun updateTodo(todo: Todo) =
        dao.updateTodo(todo.toEntity())

    override suspend fun deleteTodo(todo: Todo) =
        dao.deleteTodo(todo.toEntity())

    override suspend fun importFromJson(todos: List<Todo>) =
        dao.insertAll(todos.map { it.toEntity() })

    override suspend fun getCount(): Int = dao.getCount()

    // Маппинг Entity → Domain
    private fun TodoEntity.toDomain() = Todo(
        id = id,
        title = title,
        description = description,
        isCompleted = isCompleted
    )

    // Маппинг Domain → Entity
    private fun Todo.toEntity() = TodoEntity(
        id = id,
        title = title,
        description = description,
        isCompleted = isCompleted
    )
}