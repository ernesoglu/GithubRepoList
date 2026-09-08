package com.ergul.practice

import com.ergul.practice.data.model.Repo
import com.ergul.practice.feature.repolist.RepoListUiState
import com.ergul.practice.feature.repolist.RepoListViewModel
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertTrue
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import okio.IOException
import org.junit.Rule
import org.junit.Test

class RepoListViewModelTest {
    
    @get:Rule
    val mainDispatcherRule = MainDispatcherRule(StandardTestDispatcher())
    
    private val repository = FakeRepoRepository()
    
    @Test
    fun `emits Success when repository returns repos`() = runTest {
        repository.result = Result.success(listOf(testRepo))
        
        val viewModel = RepoListViewModel(repository)
        advanceUntilIdle()
        
        val state = viewModel.uiState.value
        assertTrue(state is RepoListUiState.Success)
        assertEquals(1, (state as RepoListUiState.Success).repos.size)
    }
    
    @Test
    fun `emits Error when repository fails`() = runTest {
        repository.result = Result.failure(IOException())
        
        val viewModel = RepoListViewModel(repository)
        advanceUntilIdle()
        assertTrue(viewModel.uiState.value is RepoListUiState.Failure)
    }
    
    @OptIn(ExperimentalCoroutinesApi::class)
    @Test
    fun `emits Loading then Success`() = runTest {
        repository.result = Result.success(listOf(testRepo))
        
        val viewModel = RepoListViewModel(repository)
        
        val states = mutableListOf<RepoListUiState>()
        val job = launch(UnconfinedTestDispatcher(testScheduler)) {
            viewModel.uiState.toList(states)
        }
        
        advanceUntilIdle()
        job.cancel()
        
        assertEquals(RepoListUiState.Loading, states.first())
        assertTrue(states.last() is RepoListUiState.Success)
    }

    private val testRepo = Repo(
        id = 1,
        name = "kotlin",
        description = "The Kotlin Programming Language",
        stars = 42,
        language = "Kotlin",
        fork = true
    )
}