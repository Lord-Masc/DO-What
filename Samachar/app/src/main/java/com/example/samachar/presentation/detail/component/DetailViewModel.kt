package com.example.samachar.presentation.detail.component

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.samachar.domain.manager.useCases.news.NewsUseCases
import com.example.samachar.domain.model.Article
import com.example.samachar.presentation.detail.DetailsEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailViewModel @Inject constructor(
    private val newsUseCases: NewsUseCases
) : ViewModel() {
    var sideEffect by mutableStateOf<String?>(null)
       private set

    fun onEvent(event: DetailsEvent){
        when(event){
            is DetailsEvent.UpsertDeleteArticle ->{
                viewModelScope.launch{
                    val article = newsUseCases.selectArticle(event.article.url)
                    if(article == null) upsertArticle(event.article) else deleteArticle(event.article)
                    
                }
            }
            is DetailsEvent.RemoveSideEffect->{
                sideEffect = null
            }
        }

    }

    private suspend  fun upsertArticle(article: Article){
        newsUseCases.upsertArticle(article = article)
        sideEffect = "Update Article"
    }

     private  suspend fun deleteArticle(article: Article): Unit {
        newsUseCases.deleteArticle(article = article)
        sideEffect = "Update Article"
    }
}