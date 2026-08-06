package com.ergul.practice.feature.repolist.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.ergul.practice.feature.repolist.RepoListViewModel

@Composable
fun RepoListScreen(
    viewModel: RepoListViewModel,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    
    RepoListContent(
        uiState = uiState,
        onRetryClick = viewModel::onRetry,
        modifier = modifier
    )
}