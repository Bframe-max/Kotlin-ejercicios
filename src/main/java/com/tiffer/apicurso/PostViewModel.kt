package com.tiffer.apicurso

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tiffer.apicurso.data.PostRepository
import com.tiffer.apicurso.data.model.Post
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PostViewModel : ViewModel() {

    private val repo = PostRepository()

    private val _posts = MutableStateFlow<List<Post>>(emptyList())
    val posts: StateFlow<List<Post>> = _posts

    init { getPostList() }

    fun getPostList() {
        viewModelScope.launch {
            _posts.value = repo.getPosts()
        }
    }
}
