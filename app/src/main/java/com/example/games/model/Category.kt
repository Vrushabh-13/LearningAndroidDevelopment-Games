package com.example.games.model

data class Category(
    val title: String = "",
    val gamesList: ArrayList<Game> = arrayListOf()
)