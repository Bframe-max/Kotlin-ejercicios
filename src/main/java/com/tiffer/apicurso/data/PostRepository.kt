package com.tiffer.apicurso.data

import com.tiffer.apicurso.data.remote.RetrofitClient

class PostRepository {
    suspend fun getPosts() = RetrofitClient.api.getPosts()
}
