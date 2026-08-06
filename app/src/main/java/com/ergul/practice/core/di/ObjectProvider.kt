package com.ergul.practice.core.di

import com.ergul.practice.data.network.GithubApi
import com.ergul.practice.data.repository.DefaultRepoRepository
import com.ergul.practice.data.repository.RepoRepository
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import retrofit2.create

object ObjectProvider {

    private val json = Json { ignoreUnknownKeys = true }
    
    private val retrofit = Retrofit.Builder()
        .baseUrl("https://api.github.com/")
        .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
        .build()
    
    private val api: GithubApi = retrofit.create()
    
    val repository: RepoRepository = DefaultRepoRepository(api)
    
}