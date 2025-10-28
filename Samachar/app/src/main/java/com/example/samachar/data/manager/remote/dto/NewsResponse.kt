package com.example.samachar.data.manager.remote.dto

import com.example.samachar.domain.model.Article

data class NewsResponse(
    val articles: List<Article>,
    val status: String,
    val totalResults: Int
)