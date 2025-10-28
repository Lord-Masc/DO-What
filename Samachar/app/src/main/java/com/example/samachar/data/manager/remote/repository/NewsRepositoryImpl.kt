package com.example.samachar.data.manager.remote.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.example.samachar.data.manager.remote.NewsApi
import com.example.samachar.data.manager.remote.NewsPagingSource
import com.example.samachar.data.manager.remote.SearchNewsPagingSource
import com.example.samachar.domain.model.Article
import com.example.samachar.domain.repository.NewsRepository
import kotlinx.coroutines.flow.Flow

class NewsRepositoryImpl(
   private val newsApi: NewsApi
): NewsRepository {
    override fun getNews(source: List<String>): Flow<PagingData<Article>> {
        TODO("Not yet implemented")
        return Pager(
            config = PagingConfig(pageSize = 10),
            pagingSourceFactory = {
                NewsPagingSource(
                    newsApi=newsApi,
                    sources = source.joinToString(separator = ",")
                )
            }
        ).flow
    }
    override fun searchNews(searchQuery: String, sources: List<String>): Flow<PagingData<Article>> {
        return Pager(
            config = PagingConfig(pageSize = 10),
            pagingSourceFactory = {
                SearchNewsPagingSource(
                    api = newsApi,
                    searchQuery = searchQuery,
                    sources = sources.joinToString(separator = ",")
                )
            }
        ).flow
    }
}