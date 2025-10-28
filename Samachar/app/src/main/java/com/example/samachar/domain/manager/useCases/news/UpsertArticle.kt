package com.example.samachar.domain.manager.useCases.news

import com.example.samachar.data.local.NewsDao
import com.example.samachar.domain.model.Article

class UpsertArticle(
    private val newsDao: NewsDao
) {

    suspend operator fun invoke(article: Article){
        newsDao.upsert(article = article)
    }

}