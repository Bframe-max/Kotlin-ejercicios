package com.tiffer.apicurso.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.tiffer.apicurso.data.model.Post

@Composable
fun PostItem(post: Post) {
    Card(
        modifier = androidx.compose.ui.Modifier
            .padding(10.dp)
            .fillMaxWidth()
    ) {
        Column(modifier = androidx.compose.ui.Modifier.padding(15.dp)) {
            Text(text = post.title, style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = androidx.compose.ui.Modifier.height(6.dp))
            Text(text = post.body, style = MaterialTheme.typography.bodyMedium)
        }
    }
}
