package com.example.samachar.domain.manager.useCases.news

import com.example.samachar.data.local.NewsDao
import com.example.samachar.domain.model.Article
import javax.inject.Inject

class SelectArticle @Inject constructor(
    private val newsDao: NewsDao
) {

    suspend operator fun invoke(url: String): Article?{
        return newsDao.getArticle(url = url)
    }

}