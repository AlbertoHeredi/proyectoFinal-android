package com.example.clase1.data.remote

import retrofit2.http.GET

interface PosApi {

    @GET("posts")
    suspend fun getPosts():List<PostDto>
}