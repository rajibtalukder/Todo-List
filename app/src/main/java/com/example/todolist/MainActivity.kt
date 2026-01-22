package com.example.todolist
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import com.example.todolist.presentation.TodoListViewModel
import com.example.todolist.views.TodoMainScreen

class MainActivity : ComponentActivity() {
    private val todoViewModel : TodoListViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface {
                    TodoMainScreen(todoListViewModel = todoViewModel)
                }
            }
        }
    }
}
