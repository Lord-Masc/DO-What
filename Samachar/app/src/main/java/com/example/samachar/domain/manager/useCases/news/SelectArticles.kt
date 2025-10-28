package com.example.samachar.domain.manager.useCases.news

import com.example.samachar.data.local.NewsDao
import com.example.samachar.domain.model.Article
import kotlinx.coroutines.flow.Flow

class SelectArticles(
    private val newsDao: NewsDao
) {

    operator fun invoke():Flow<List<Article>>{
        return newsDao.getArticles()
    }

}