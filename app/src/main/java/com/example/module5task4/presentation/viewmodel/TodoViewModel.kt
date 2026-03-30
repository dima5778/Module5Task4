package com.example.module5task4.presentation.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.module5task4.TodoApp
import com.example.module5task4.data.local.TodoDatabase
import com.example.module5task4.data.preferences.TodoPreferencesRepository
import com.example.module5task4.data.repository.TodoRepositoryImpl
import com.example.module5task4.domain.model.Todo
import com.example.module5task4.domain.usecase.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import org.json.JSONArray

data class TodoUiState(
    val todos: List<Todo> = emptyList(),
    val highlightCompleted: Boolean = false
)

class TodoViewModel(
    private val getAllTodos: GetAllTodosUseCase,
    private val addTodo: AddTodoUseCase,
    private val updateTodo: UpdateTodoUseCase,
    private val deleteTodo: DeleteTodoUseCase,
    private val importTodos: ImportTodosFromJsonUseCase,
    private val getCount: GetTodoCountUseCase,
    private val prefsRepository: TodoPreferencesRepository,
    private val context: Context
) : ViewModel() {

    val uiState: StateFlow<TodoUiState> = combine(
        getAllTodos(),
        prefsRepository.highlightCompleted
    ) { todos, highlight ->
        TodoUiState(todos = todos, highlightCompleted = highlight)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = TodoUiState()
    )

    init {
        // Разовый импорт JSON при первом запуске (если БД пустая)
        viewModelScope.launch {
            if (getCount() == 0) {
                importFromJson()
            }
        }
    }

    private suspend fun importFromJson() {
        try {
            val json = context.assets.open("todos.json")
                .bufferedReader().use { it.readText() }
            val array = JSONArray(json)
            val todos = (0 until array.length()).map { i ->
                val obj = array.getJSONObject(i)
                Todo(
                    title = obj.getString("title"),
                    description = obj.optString("description", ""),
                    isCompleted = obj.optBoolean("isCompleted", false)
                )
            }
            importTodos(todos)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun addNewTodo(title: String, description: String) {
        if (title.isBlank()) return
        viewModelScope.launch {
            addTodo(Todo(title = title, description = description, isCompleted = false))
        }
    }

    fun toggleCompleted(todo: Todo) {
        viewModelScope.launch {
            updateTodo(todo.copy(isCompleted = !todo.isCompleted))
        }
    }

    fun editTodo(todo: Todo) {
        viewModelScope.launch {
            updateTodo(todo)
        }
    }

    fun removeTodo(todo: Todo) {
        viewModelScope.launch {
            deleteTodo(todo)
        }
    }

    fun setHighlightCompleted(enabled: Boolean) {
        viewModelScope.launch {
            prefsRepository.setHighlightCompleted(enabled)
        }
    }
}

class TodoViewModelFactory(private val context: Context) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val db = TodoDatabase.getDatabase(context)
        val repo = TodoRepositoryImpl(db.todoDao())
        val appContext = context.applicationContext

        // DataStore из Application
        val app = appContext as TodoApp
        val prefs = app.preferencesRepository

        @Suppress("UNCHECKED_CAST")
        return TodoViewModel(
            getAllTodos = GetAllTodosUseCase(repo),
            addTodo = AddTodoUseCase(repo),
            updateTodo = UpdateTodoUseCase(repo),
            deleteTodo = DeleteTodoUseCase(repo),
            importTodos = ImportTodosFromJsonUseCase(repo),
            getCount = GetTodoCountUseCase(repo),
            prefsRepository = prefs,
            context = appContext
        ) as T
    }
}