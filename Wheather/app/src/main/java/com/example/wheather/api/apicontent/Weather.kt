package com.example.wheather.api.apicontent

data class Weather(
    val description: String,
    val icon: String,
    val id: Int,
    val main: String
)