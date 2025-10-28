package com.example.samachar.di

import android.app.Application
import androidx.room.Room
import com.example.samachar.data.local.NewsDao
import com.example.samachar.data.local.NewsDatabase
import com.example.samachar.data.local.NewsTypeConvertor
import com.example.samachar.data.manager.LocalUserMangerImpl
import com.example.samachar.data.manager.remote.NewsApi
import com.example.samachar.data.manager.remote.repository.NewsRepositoryImpl
import com.example.samachar.domain.manager.LocalUserManger

import com.example.samachar.domain.manager.useCases.app_entry.AppEntryUseCases
import com.example.samachar.domain.manager.useCases.app_entry.ReadAppEntry
import com.example.samachar.domain.manager.useCases.app_entry.SaveAppEntry
import com.example.samachar.domain.manager.useCases.news.DeleteArticle
import com.example.samachar.domain.manager.useCases.news.GetNews
import com.example.samachar.domain.manager.useCases.news.NewsUseCases
import com.example.samachar.domain.manager.useCases.news.SearchNews
import com.example.samachar.domain.manager.useCases.news.SelectArticle
import com.example.samachar.domain.manager.useCases.news.SelectArticles
import com.example.samachar.domain.manager.useCases.news.UpsertArticle
import com.example.samachar.domain.repository.NewsRepository
import com.example.samachar.utils.Constants.BASE_URL
import com.example.samachar.utils.Constants.NEWS_DATABASE_NAME
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideLocalUserManager(
        application: Application
   ): LocalUserManger = LocalUserMangerImpl(context = application)

    @Provides
    @Singleton
    fun provideAppEntryUseCases( // 🔁 Renamed to avoid name conflict
        localUserManager: LocalUserManger
    ): AppEntryUseCases = AppEntryUseCases(
        readAppEntry = ReadAppEntry(localUserManager),
        saveAppEntry = SaveAppEntry(localUserManager)
    )

    @Provides
    @Singleton
    fun ProvideNewsUseCases(
        newsRepository: NewsRepository,
        newsDao : NewsDao
    ): NewsUseCases {
        return NewsUseCases(
            getNews = GetNews(newsRepository),
            searchNews = SearchNews(newsRepository),
            upsertArticle = UpsertArticle(newsDao),
            deleteArticle = DeleteArticle(newsDao),
            selectArticles = SelectArticles(newsDao),
            selectArticle = SelectArticle(newsDao)
        )
    }

    @Provides
    @Singleton
    fun provideNewsRepository(
        newsApi: NewsApi
    ): NewsRepository {
        return NewsRepositoryImpl(newsApi)
    }

    @Provides
    @Singleton
    fun provideNewsApi(): NewsApi {
        return Retrofit
            .Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(NewsApi::class.java)
    }
    @Provides
    @Singleton
    fun provideNewsDatabase(
        application: Application
    ): NewsDatabase {
        return Room.databaseBuilder(
            context = application,
            klass = NewsDatabase::class.java,
            name = NEWS_DATABASE_NAME
        ).addTypeConverter(NewsTypeConvertor())
            .fallbackToDestructiveMigration()
            .build()
    }

    @Provides
    @Singleton
    fun provideNewsDao(
        newsDatabase: NewsDatabase
    ): NewsDao = newsDatabase.newsDao
}
