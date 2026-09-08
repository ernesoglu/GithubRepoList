package com.ergul.practice.data.repository

import com.ergul.practice.data.model.Repo
import com.ergul.practice.data.network.GithubApi
import com.ergul.practice.data.network.RepoDto
import kotlinx.coroutines.CancellationException
import javax.inject.Inject

class DefaultRepoRepository @Inject constructor(
    val githubApi: GithubApi
) : RepoRepository {
    override suspend fun getRepos(
        username: String
    ): Result<List<Repo>> {
        try {
            val repos = githubApi.getRepos(username)
                .filterNot { it.fork }
                .map { it.toRepo() }
            return Result.success(repos)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            return Result.failure(e)
        }
    }

    override suspend fun search(query: String): Result<List<Repo>> {
        try {
            val repos = githubApi.searchRepos(query).items.map {
                it.toRepo()
            }
            return Result.success(repos)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            return Result.failure(e)
        }
    }

    private fun RepoDto.toRepo() = Repo(
        id = id,
        name = name,
        description = description,
        stars = stargazersCount,
        language = language,
        fork = fork
    )
}