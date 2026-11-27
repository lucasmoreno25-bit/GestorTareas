package com.example.gestortareas.network

import retrofit2.http.GET
import retrofit2.http.Query

interface JsonPlaceholderApi {
    @GET("todos")
    suspend fun getTodos(@Query("userId") userId: Int): List<TodoDto>
}
