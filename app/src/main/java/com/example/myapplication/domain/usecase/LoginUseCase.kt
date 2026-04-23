package com.example.myapplication.domain.usecase

import com.example.myapplication.domain.repository.AuthRepository

class LoginUseCase(
    private val repository: AuthRepository
) {
    suspend operator fun invoke(username: String, password: String): Result<String> {
        return repository.login(username, password)
    }
}