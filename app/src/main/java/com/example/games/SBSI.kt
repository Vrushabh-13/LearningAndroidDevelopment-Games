package com.example.games

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.games.adapter.PostAdapter
import com.example.games.api.RetrofitInstance
import com.example.games.api.RetrofitInstance.api
import com.example.games.databinding.ActivitySbsiBinding
import com.example.games.model.Post
import retrofit2.Call
import retrofit2.Response


class SBSI : AppCompatActivity(){
        private lateinit var binding: ActivitySbsiBinding
        override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)
            binding = ActivitySbsiBinding.inflate(layoutInflater)
            setContentView(binding.root)
            api()
        }
        fun api(){
            RetrofitInstance.api.getPosts().enqueue(object : retrofit2.Callback<ArrayList<Post>>{
                override fun onResponse(
                    call: Call<ArrayList<Post>>,
                    response: Response<ArrayList<Post>>
                )

                {
                    if(response.isSuccessful){
                        val data = response.body()
                        if(!data.isNullOrEmpty()){
                            val adapter = PostAdapter(data)
                            binding.recyclerView.adapter = adapter
                        }
                    }
                }

                override fun onFailure(
                    call: Call<ArrayList<Post>>,
                    t: Throwable)
                {Log.e("API_ERROR", t.message.toString())}

            })
        }
    }

