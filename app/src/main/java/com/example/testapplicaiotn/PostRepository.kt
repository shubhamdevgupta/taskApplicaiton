package com.example.testapplicaiotn


class PostRepository {
    private var allPosts: List<Post> = emptyList()

    suspend fun fetchAllPosts(): List<Post> {
        if (allPosts.isEmpty()) {
            allPosts = RetrofitClient.api.getPosts()
        }
        return allPosts
    }

    suspend fun getPostsByPage(page: Int, pageSize: Int): List<Post> {
        val startIndex = (page - 1) * pageSize
        val endIndex = minOf(startIndex + pageSize, fetchAllPosts().size)
        return fetchAllPosts().subList(startIndex, endIndex)
    }
}
