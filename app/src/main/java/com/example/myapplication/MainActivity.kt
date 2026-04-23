package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Scaffold

import androidx.compose.runtime.*
import com.example.myapplication.data.local.TokenManager
import com.example.myapplication.presentation.ui.LoginScreen
import com.example.myapplication.presentation.ui.MainScreen


class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            Scaffold { paddingValues ->
                val tokenManager = remember { TokenManager(this) }
                var isLoggedIn by remember { mutableStateOf(false) }

                LaunchedEffect(Unit) {
                    tokenManager.accessTokenFlow.collect { token ->
                        isLoggedIn = token != null
                    }
                }
                if (isLoggedIn) {
                    MainScreen(onLogout = {
                        // tokenManager.clearTokens()
                        isLoggedIn = false
                    })
                } else {
                    LoginScreen(onLoginSuccess = { isLoggedIn = true })
                }
            }
        }
    }
}