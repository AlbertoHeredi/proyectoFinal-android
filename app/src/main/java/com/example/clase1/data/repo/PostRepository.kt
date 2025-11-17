package com.example.clase1.data.repo

import com.example.clase1.data.remote.ApiClient
import com.example.clase1.data.remote.PostDto

class PostRepository {
    private val api = ApiClient.api
    suspend fun getPosts():List<PostDto>{
        return api.getPosts()
    }
}