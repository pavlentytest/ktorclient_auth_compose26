package com.example.myapplication.presentation.ui

import com.example.myapplication.domain.model.Post

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.domain.usecase.GetPostsUseCase
import com.example.myapplication.presentation.model.PostListUiState

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PostsListViewModel(
    private val getPostsUseCase: GetPostsUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<PostListUiState>(PostListUiState.Loading)
    val uiState: StateFlow<PostListUiState> = _uiState.asStateFlow()

    init {
        loadPosts()
    }

    fun loadPosts() {
        viewModelScope.launch {
            _uiState.value = PostListUiState.Loading

            getPostsUseCase().onSuccess { posts ->
                _uiState.value = if (posts.isEmpty()) {
                    PostListUiState.Empty
                } else {
                    PostListUiState.Success(posts)
                }
            }.onFailure { e ->
                _uiState.value = PostListUiState.Error(e.message ?: "Ошибка загрузки постов")
            }
        }
    }
}

