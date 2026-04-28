package com.example.myapplication.data.repository

import com.example.myapplication.data.local.TokenManager
import com.example.myapplication.data.remote.KtorClient
import com.example.myapplication.domain.model.Post
import com.example.myapplication.domain.repository.PostsRepository

class PostsRepositoryImpl(
    private val tokenManager: TokenManager
) : PostsRepository {
    override suspend fun getPosts(): Result<List<Post>> = runCatching {
        val response = com.example.myapplication.data.remote.getPosts()
        response.posts
    }
    override suspend fun logout() {
        tokenManager.clearTokens()
        KtorClient.clearTokens()
    }
}