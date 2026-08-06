package com.ergul.practice.data.network

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class RepoDto(
    val id: Int,
    val name: String,
    val description: String? = null,
    @SerialName("stargazers_count")
    val stargazersCount: Int,
    val language: String? = null,
    val fork: Boolean
) {}