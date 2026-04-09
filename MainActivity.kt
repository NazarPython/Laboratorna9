package com.example.laboratorna9

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.runtime.*
import com.example.laboratorna9.ui.theme.Laboratorna9Theme

class MainActivity : ComponentActivity() {
    // Створюємо ViewModel через стандартний делегат
    private val viewModel: LocationViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Laboratorna9Theme {
                var hasPermission by remember { mutableStateOf(false) }

                if (hasPermission) {
                    LocationScreen(viewModel)
                } else {
                    LocationPermissionScreen(onPermissionsGranted = {
                        hasPermission = true
                    })
                }
            }
        }
    }
}