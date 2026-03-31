package com.example.games.api
import com.example.games.model.Post
import retrofit2.Call
import retrofit2.http.GET

interface ApiService{
    @GET("posts")
    fun getPosts(): Call<ArrayList<Post>>
}