package com.example.games.model

import java.io.Serializable

data class Game(
    var name: String,
    var imageUrl: String,
    var rating: Float,
    var isFree: Boolean
): Serializable