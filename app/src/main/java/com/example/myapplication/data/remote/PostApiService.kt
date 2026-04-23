package com.example.myapplication.data.remote

import com.example.myapplication.data.remote.response.PostsResponse
import io.ktor.client.call.body
import io.ktor.client.request.get


suspend fun getPosts(): PostsResponse {
    return KtorClient.client.get("posts?limit=50").body()
}