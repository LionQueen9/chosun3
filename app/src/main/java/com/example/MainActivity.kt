package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.example.data.SillokRepository
import com.example.data.local.SillokDatabase
import com.example.ui.SillokViewModel
import com.example.ui.SillokViewModelFactory
import com.example.ui.screens.MainScreen
import com.example.ui.theme.JoseonSillokTheme

class MainActivity : ComponentActivity() {

    private val database by lazy { SillokDatabase.getDatabase(this) }
    private val repository by lazy {
        SillokRepository(
            searchHistoryDao = database.searchHistoryDao(),
            bookmarkDao = database.bookmarkDao()
        )
    }

    private val viewModel: SillokViewModel by viewModels {
        SillokViewModelFactory(repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            JoseonSillokTheme {
                MainScreen(viewModel = viewModel)
            }
        }
    }
}
