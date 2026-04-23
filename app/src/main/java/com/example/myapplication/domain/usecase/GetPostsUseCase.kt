package com.example.myapplication.domain.usecase

import com.example.myapplication.domain.model.Post
import com.example.myapplication.domain.repository.PostsRepository


class GetPostsUseCase(
    private val repository: PostsRepository
) {
    suspend operator fun invoke(): Result<List<Post>> {
        return repository.getPosts()
    }
}