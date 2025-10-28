package com.example.samachar.presentation.search

import androidx.paging.PagingData
import com.example.samachar.domain.model.Article
import kotlinx.coroutines.flow.Flow

data class SearchState(
    val searchQuery: String = "",
    val articles: Flow<PagingData<Article>>? = null
)