package com.ergul.practice

import com.ergul.practice.data.model.Repo
import com.ergul.practice.data.repository.RepoRepository

class FakeRepoRepository: RepoRepository {
    var result: Result<List<Repo>> = Result.success(emptyList())
    
    
    override suspend fun getRepos(username: String): Result<List<Repo>> = result
    override suspend fun search(query: String): Result<List<Repo>> {
        TODO("Not yet implemented")
    }
}