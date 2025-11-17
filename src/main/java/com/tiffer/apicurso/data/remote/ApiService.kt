package com.tiffer.apicurso.data.remote

import com.tiffer.apicurso.data.model.Post
import retrofit2.http.GET

interface ApiService {
    @GET("posts")
    suspend fun getPosts(): List<Post>
}
