package com.example.myapplication.data.remote

import com.example.myapplication.data.remote.response.LoginResponse
import io.ktor.client.call.*
import io.ktor.client.request.*
import io.ktor.http.*

suspend fun login(username: String, password: String): LoginResponse {
    return KtorClient.client.post("auth/login") {
        contentType(ContentType.Application.Json)
        setBody(mapOf("username" to username, "password" to password))
    }.body()
}