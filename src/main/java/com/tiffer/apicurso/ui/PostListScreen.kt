package com.tiffer.apicurso.ui

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import com.tiffer.apicurso.PostViewModel

@Composable
fun PostListScreen(viewModel: PostViewModel) {
    val posts by viewModel.posts.collectAsState()

    Scaffold(
        topBar = { TopAppBar(title = { Text("Posts API - Retrofit") }) }
    ) { padding ->
        LazyColumn(modifier = androidx.compose.ui.Modifier.padding(padding)) {
            items(posts) { post ->
                PostItem(post)
            }
        }
    }
}
