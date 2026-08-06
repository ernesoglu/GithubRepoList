package com.ergul.practice.feature.repolist.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.ergul.practice.data.model.Repo

@Composable
fun RepoItem(repo: Repo, modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxSize()) {
        Text(
            text = repo.name,
            style = MaterialTheme.typography.titleMedium
        )
        
        repo.description?.let { description ->
            Spacer(Modifier.height(4.dp))
            Text(
                text = description,
                style = MaterialTheme.typography.bodyMedium,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
        Spacer(Modifier.height(8.dp))
        
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("★ ${repo.stars}", style = MaterialTheme.typography.labelMedium)

            repo.language?.let { language ->
                Spacer(Modifier.width(12.dp))
                Text(
                    text = language,
                    style = MaterialTheme.typography.labelMedium,
                )
            }
        }
    }
}