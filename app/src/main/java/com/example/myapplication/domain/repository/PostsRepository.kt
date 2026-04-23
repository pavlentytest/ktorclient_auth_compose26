package com.example.myapplication.domain.repository

import com.example.myapplication.domain.model.Post


interface PostsRepository {
    suspend fun getPosts(): Result<List<Post>>
    suspend fun logout()
}