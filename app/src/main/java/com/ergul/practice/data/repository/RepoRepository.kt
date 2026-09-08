package com.ergul.practice.data.repository

import com.ergul.practice.data.model.Repo

interface RepoRepository {
    suspend fun getRepos(username: String): Result<List<Repo>>
    suspend fun search(query: String): Result<List<Repo>>
}