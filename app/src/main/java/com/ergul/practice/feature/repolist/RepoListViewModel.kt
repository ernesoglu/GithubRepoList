package com.ergul.practice.feature.repolist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.ergul.practice.core.di.ObjectProvider
import com.ergul.practice.data.repository.RepoRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

@HiltViewModel
class RepoListViewModel @Inject constructor(
    private val repository: RepoRepository,
) : ViewModel() {
    private val username: String = "JetBrains"

    private val _uiState = MutableStateFlow<RepoListUiState>(RepoListUiState.Loading)
    val uiState: StateFlow<RepoListUiState> = _uiState.asStateFlow()
    
    init {
        load()
    }
    
    fun onRetry() {
        load()
    }
    
    private fun load() {
        viewModelScope.launch { 
            _uiState.value = RepoListUiState.Loading
            _uiState.value = repository.getRepos(username).fold(
                onSuccess = { RepoListUiState.Success(it) },
                onFailure = { RepoListUiState.Failure(it.toUserMessage()) },
            )
        }
    }
    
    private fun Throwable.toUserMessage() = when (this) {
        is IOException -> "No connection. Check your network and try again."
        is HttpException -> "Server error (${code()}). Please try again."
        else -> "Something went wrong."
    }
    
    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {  
            initializer {
                RepoListViewModel(ObjectProvider.repository)
            }
        }
    }
}