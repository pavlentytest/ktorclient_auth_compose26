package com.example.myapplication.data.repository

import com.example.myapplication.domain.model.Post
import com.example.myapplication.domain.repository.PostsRepository

class PostsRepositoryImpl : PostsRepository {
    override suspend fun getPosts(): Result<List<Post>> = runCatching {
        val response = com.example.myapplication.data.remote.getPosts()
        response.posts
    }
    override suspend fun logout() {

    }
}