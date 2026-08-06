package com.ergul.practice.feature.repolist

import com.ergul.practice.data.model.Repo

sealed interface RepoListUiState {
    data object Loading: RepoListUiState
    data class Success(val repos: List<Repo>): RepoListUiState
    data class Failure(val message: String): RepoListUiState
}