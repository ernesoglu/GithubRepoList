package com.ergul.practice.data.network

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class SearchResponseDto(
    @SerialName("total_count") val totalCount: Int,
    val items: List<RepoDto>
)
