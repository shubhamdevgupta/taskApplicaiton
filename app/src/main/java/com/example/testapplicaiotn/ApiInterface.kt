package com.example.testapplicaiotn
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("posts")
    suspend fun getPosts(
    ): List<Post>
}
