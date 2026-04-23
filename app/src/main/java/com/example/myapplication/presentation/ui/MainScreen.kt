package com.example.myapplication.presentation.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember

@Composable
fun MainScreen(onLogout: () -> Unit) {
    var currentScreen by remember { mutableStateOf("posts") }

    when (currentScreen) {
        "posts" -> PostsListScreen(onLogout = onLogout)
        else -> PostsListScreen(onLogout = onLogout)
    }
}