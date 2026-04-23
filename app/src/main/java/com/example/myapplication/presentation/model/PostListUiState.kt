package com.example.myapplication.presentation.model

import com.example.myapplication.domain.model.Post

sealed class PostListUiState {
    object Loading : PostListUiState()
    data class Success(val posts: List<Post>) : PostListUiState()
    data class Error(val message: String) : PostListUiState()
    object Empty : PostListUiState()
}