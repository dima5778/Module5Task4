package com.example.module5task4.domain.usecase

import com.example.module5task4.domain.model.Todo
import com.example.module5task4.domain.repository.TodoRepository
import kotlinx.coroutines.flow.Flow

class GetAllTodosUseCase(private val repository: TodoRepository) {
    operator fun invoke(): Flow<List<Todo>> = repository.getAllTodos()
}

class AddTodoUseCase(private val repository: TodoRepository) {
    suspend operator fun invoke(todo: Todo) = repository.addTodo(todo)
}

class UpdateTodoUseCase(private val repository: TodoRepository) {
    suspend operator fun invoke(todo: Todo) = repository.updateTodo(todo)
}

class DeleteTodoUseCase(private val repository: TodoRepository) {
    suspend operator fun invoke(todo: Todo) = repository.deleteTodo(todo)
}

class ImportTodosFromJsonUseCase(private val repository: TodoRepository) {
    suspend operator fun invoke(todos: List<Todo>) = repository.importFromJson(todos)
}

class GetTodoCountUseCase(private val repository: TodoRepository) {
    suspend operator fun invoke(): Int = repository.getCount()
}