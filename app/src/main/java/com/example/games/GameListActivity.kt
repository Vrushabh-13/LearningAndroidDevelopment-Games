package com.example.games

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.games.databinding.ActivityGameListBinding
import com.example.games.model.Game
import androidx.recyclerview.widget.GridLayoutManager
import com.bumptech.glide.Glide
import com.example.games.adapter.GameAdapter
import com.example.games.databinding.BottomSheetEditBinding
import com.example.games.databinding.BottomSheetGameDetailBinding

class GameListActivity : AppCompatActivity() {
    private lateinit var binding: ActivityGameListBinding
    lateinit var gameAdapter: GameAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityGameListBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val categoryName = intent.getStringExtra("categoryName")
        binding.toolbar.title = categoryName ?: "Games"

        val gameList = intent.getSerializableExtra("gameList") as ArrayList<Game>


        val gameAdapter = GameAdapter(
            gameList,
            object : GameAdapter.GameClickListener {
                override fun onDeleteClick(categoryPosition: Int, gamePosition: Int) {}
                override fun onEditClick(categoryPosition: Int, gamePosition: Int) {
                    val game = gameList[gamePosition]
                    showEditBottomSheet(game, gamePosition)

                }
                override fun onGameClick(categoryPosition: Int, gamePosition: Int) {
                    val game = gameList[gamePosition]
                    showGameDetailBottomSheet(game)
                }
                override fun onMoreClick(categoryPosition: Int) {}
            },
            isGrid = true, categoryPosition = 0
        )
        binding.recyclerGames.adapter = gameAdapter


    }
    fun showGameDetailBottomSheet(game: Game){
        val dialog = com.google.android.material.bottomsheet.BottomSheetDialog(this)
        val binding = BottomSheetGameDetailBinding.inflate(layoutInflater)
        binding.apply {
            tvGameName.text = game.name
            tvRating.text = "Rating: ${game.rating}⭐"
            actvType.text = if (game.isFree) "Free" else "Paid"
            tvDescription.text = "${game.name} is a popular game with rating ${game.rating}. It is a ${if (game.isFree) "Free" else "paid"} game loved by players."
            btnClose.setOnClickListener {
                dialog.dismiss()
            }
            dialog.setCancelable(true)
        }


        Glide.with(this)
            .load(game.imageUrl)
            .into(binding.imgGame)
        dialog.setContentView(binding.root)
        dialog.show()

    }
    fun showEditBottomSheet(game: Game, position: Int){
        val dialog = com.google.android.material.bottomsheet.BottomSheetDialog(this)
        val binding = BottomSheetEditBinding.inflate(layoutInflater)
        binding.etGameName.setText(game.name)
        binding.etImageUrl.setText(game.imageUrl)
        binding.ratingBar.rating = game.rating
        binding.tvRatingValue.text = String.format("%.1f", game.rating)

        Glide.with(this)
            .load(game.imageUrl)
            .into(binding.imgGame)
        binding.actvType.setText(
            if (game.isFree) "Free" else "Paid",
            false
        )
        binding.btnClose.setOnClickListener {
            dialog.dismiss()
        }
        binding.ratingBar.setOnRatingBarChangeListener { _, rating, _ ->
            binding.tvRatingValue.text = String.format("%.1f", rating)
        }
        binding.btnCheck.setOnClickListener {
            val url = binding.etImageUrl.text.toString().trim()
            if (url.isEmpty()) {
                Toast.makeText(this,"Enter image URL",Toast.LENGTH_SHORT).show()
                binding.imgGame.setImageResource(R.drawable.ic_placeholder)
                return@setOnClickListener
            }
            if(!url.startsWith("http://") && !url.startsWith("https://")){
                Toast.makeText(this,"Invalid URL", Toast.LENGTH_SHORT).show()
                binding.imgGame.setImageResource(R.drawable.ic_error)
                return@setOnClickListener
            }

            Glide.with(this)
                .load(url)
                .placeholder(R.drawable.ic_placeholder)
                .error(R.drawable.ic_error)
                .diskCacheStrategy(com.bumptech.glide.load.engine.DiskCacheStrategy.NONE)
                .skipMemoryCache(true)
                .into((binding.imgGame))
        }

        binding.btnSave.setOnClickListener {

            val updatedName = binding.etGameName.text.toString().trim()
            val updatedUrl = binding.etImageUrl.text.toString()
            val updatedRating = binding.ratingBar.rating
            val type = binding.actvType.text.toString()

            if (updatedName.isEmpty()) {
                binding.etGameName.error = "Enter game name"
                return@setOnClickListener
            }
            if (type.isEmpty()) {
                Toast.makeText(this, "Select game type", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            game.name = updatedName
            game.imageUrl = updatedUrl
            game.rating = updatedRating
            game.isFree = binding.actvType.text.toString() == "Free"
            gameAdapter.notifyItemChanged(position)

            dialog.dismiss()

        }
        dialog.setContentView(binding.root)
        dialog.show()
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
