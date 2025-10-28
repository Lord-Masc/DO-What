package com.example.samachar.presentation.bookMark

import com.example.samachar.domain.model.Article

data class BookmarkState(
    val articles: List<Article> = emptyList()
)