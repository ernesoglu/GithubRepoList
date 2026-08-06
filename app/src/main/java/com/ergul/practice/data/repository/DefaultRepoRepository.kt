package com.ergul.practice.data.repository

import com.ergul.practice.data.model.Repo
import com.ergul.practice.data.network.GithubApi
import kotlinx.coroutines.CancellationException

class DefaultRepoRepository(
    val githubApi: GithubApi
) : RepoRepository {
    override suspend fun getRepos(
        username: String
    ): Result<List<Repo>> {
        try {
            val repos = githubApi.getRepos(username)
                .filterNot { it.fork }
            return Result.success(repos)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            return Result.failure(e)
        }
    }
}