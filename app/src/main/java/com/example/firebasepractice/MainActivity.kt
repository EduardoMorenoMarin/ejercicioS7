package com.example.firebasepractice

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.example.firebasepractice.navigation.AppNavigation
import com.example.firebasepractice.ui.theme.FirebasePracticeTheme
import com.example.firebasepractice.viewmodel.ItemViewModel

class MainActivity : ComponentActivity() {
    private val viewModel: ItemViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FirebasePracticeTheme {
                AppNavigation(viewModel = viewModel)
            }
        }
    }
}
