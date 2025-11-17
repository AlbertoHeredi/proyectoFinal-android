package com.example.clase1.data.remote

import androidx.room.PrimaryKey

data class PostDto(
    val userId: Int,
    var title: String,
    var body: String
)