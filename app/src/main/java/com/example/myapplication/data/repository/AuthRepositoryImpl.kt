package com.example.myapplication.data.repository

import com.example.myapplication.data.local.TokenManager
import com.example.myapplication.data.remote.KtorClient
import com.example.myapplication.data.remote.response.LoginResponse
import com.example.myapplication.data.remote.login

import com.example.myapplication.domain.repository.AuthRepository

class AuthRepositoryImpl(
    private val tokenManager: TokenManager
) : AuthRepository {

    override suspend fun login(username: String, password: String): Result<String> = runCatching {
        val response: LoginResponse = com.example.myapplication.data.remote.login(username, password)

        tokenManager.saveAccessToken(response.accessToken)
        tokenManager.saveRefreshToken(response.refreshToken)

        KtorClient.updateAccessToken(response.accessToken)

        response.accessToken
    }

    override suspend fun logout() {
        tokenManager.clearTokens()
        KtorClient.clearTokens()
    }
}

