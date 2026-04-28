package com.example.myapplication.presentation.ui


import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.myapplication.data.local.TokenManager
import com.example.myapplication.data.repository.AuthRepositoryImpl
import com.example.myapplication.data.repository.PostsRepositoryImpl
import com.example.myapplication.domain.model.Post
import com.example.myapplication.domain.repository.PostsRepository
import com.example.myapplication.domain.usecase.GetPostsUseCase
import com.example.myapplication.domain.usecase.LoginUseCase
import com.example.myapplication.presentation.model.PostListUiState


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PostsListScreen(
    onLogout: () -> Unit
) {
    val context = LocalContext.current

    val viewModel = remember {
        val repository: PostsRepository = PostsRepositoryImpl(TokenManager(context))
        val useCase = GetPostsUseCase(repository)
        PostsListViewModel(useCase)
    }

    val state by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Посты") },
                actions = {
                    TextButton(onClick = onLogout) {
                        Text("Выйти")
                    }
                }
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            when (state) {
                is PostListUiState.Loading -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator()
                    }
                }

                is PostListUiState.Success -> {
                    val posts = (state as PostListUiState.Success).posts

                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(8.dp)
                    ) {
                        items(posts) { post ->
                            PostItem(post = post)
                        }
                    }
                }

                is PostListUiState.Error -> {
                    ErrorContent(
                        message = (state as PostListUiState.Error).message,
                        onRetry = { viewModel.loadPosts() }
                    )
                }

                is PostListUiState.Empty -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("Список постов пуст")
                    }
                }
            }
        }
    }
}

@Composable
fun PostItem(post: Post) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = post.title,
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = post.body,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

@Composable
fun ErrorContent(
    message: String,
    onRetry: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Ошибка: $message", color = MaterialTheme.colorScheme.error)
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = onRetry) {
            Text("Повторить")
        }
    }
}