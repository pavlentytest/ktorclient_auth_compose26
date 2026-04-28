package com.example.myapplication.data.remote

import com.example.myapplication.data.remote.response.LoginResponse
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.*
import io.ktor.client.call.body
import io.ktor.client.engine.android.*
import io.ktor.client.plugins.auth.*
import io.ktor.client.plugins.auth.providers.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.plugins.logging.*
import io.ktor.client.request.HttpRequestPipeline
import io.ktor.client.request.header
import io.ktor.client.request.post
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.json.Json


object KtorClient {

    private var currentAccessToken: String? = null

    val client = HttpClient(Android) {

        install(ContentNegotiation) {
            json(Json {
                ignoreUnknownKeys = true
                isLenient = true
            })
        }

        install(Logging) {
            logger = object : Logger {
                override fun log(message: String) {
                    android.util.Log.d("RRR", message)
                }
            }
            level = LogLevel.ALL
        }

        install("TokenInterceptor") {
            requestPipeline.intercept(HttpRequestPipeline.State) {
                currentAccessToken?.let { token ->
                    context.header("Authorization", "Bearer $token")
                }
            }
        }

        install(Auth) {
            bearer {
                sendWithoutRequest { true }
                loadTokens {
                    currentAccessToken?.let { BearerTokens(it, "") }
                }
            }
        }

        defaultRequest {
            url("https://dummyjson.com/")
        }
    }

    fun updateAccessToken(token: String) {
        currentAccessToken = token
    }

    fun clearTokens() {
        currentAccessToken = null
    }
}
