package com.example.samachar.presentation.detail

import com.example.samachar.domain.model.Article


sealed class DetailsEvent {

    data class UpsertDeleteArticle(val article : Article) : DetailsEvent()

    object RemoveSideEffect : DetailsEvent()

}