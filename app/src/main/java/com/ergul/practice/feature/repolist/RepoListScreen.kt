package com.ergul.practice.feature.repolist

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.ergul.practice.core.ui.ErrorState
import com.ergul.practice.core.ui.RepoList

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

@Composable
fun RepoListContent(
    uiState: RepoListUiState,
    onRetryClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier.fillMaxSize()) {
        when (uiState) {
            is RepoListUiState.Loading -> {
                CircularProgressIndicator(Modifier.align(Alignment.Center))
            }

            is RepoListUiState.Failure -> {
                ErrorState(
                    message = uiState.message,
                    onRetryClick = onRetryClick,
                    modifier = Modifier.align(Alignment.Center)
                )
            }

            is RepoListUiState.Success -> {
                if (uiState.repos.isEmpty()) {
                    Text(
                        "No repositories found.",
                        modifier = Modifier.align(Alignment.Center)
                    )
                } else {
                    RepoList(uiState.repos)
                }
            }

        }
    }
}