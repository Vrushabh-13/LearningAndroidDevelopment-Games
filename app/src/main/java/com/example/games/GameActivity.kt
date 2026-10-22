package com.example.games

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.games.adapter.CategoryAdapter
import com.example.games.data.GameData
import com.example.games.databinding.ActivityGameBinding
import androidx.core.widget.addTextChangedListener
import androidx.core.widget.doAfterTextChanged
import androidx.recyclerview.widget.RecyclerView
import com.example.games.adapter.GameAdapter
import com.example.games.adapter.GameAdapter.GameClickListener
import com.example.games.databinding.DialogDeleteBinding
import com.google.android.material.snackbar.Snackbar
import com.example.games.databinding.BottomSheetEditBinding
import com.bumptech.glide.Glide
import com.example.games.model.Category
import android.view.ViewGroup
import android.widget.ArrayAdapter
import com.example.games.databinding.BottomSheetGameDetailBinding
import com.example.games.model.Game
import android.util.Log
import androidx.core.content.ContextCompat
import com.example.games.utils.GlideUtils.loadImageWithValidation
import com.example.games.utils.ToastUtils
import kotlin.toString
import com.google.firebase.messaging.FirebaseMessaging





class GameActivity : AppCompatActivity() {
    private lateinit var binding: ActivityGameBinding
    var categoryList: ArrayList<Category> = arrayListOf()
    var categoryListOG: ArrayList<Category> = arrayListOf()
    lateinit var categoryAdapter: CategoryAdapter


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityGameBinding.inflate(layoutInflater)
        setContentView(binding.root)
        categoryList = GameData.getCategories()
        categoryListOG.addAll(categoryList)
        setUpRecycle()
        listener()

        FirebaseMessaging.getInstance().token
            .addOnCompleteListener { task ->
                if (!task.isSuccessful) {
                    Log.e("FCM", "Fetching FCM token failed", task.exception)
                    return@addOnCompleteListener
                }

                val token = task.result
                Log.d("FCM_TOKEN", token)
            }
    }

    private fun setUpRecycle() {
        binding.apply {
            categoryAdapter = CategoryAdapter(categoryList, object : GameClickListener {
                override fun onMoreClick(categoryPosition: Int) {

                    val category = categoryListOG.getOrNull(categoryPosition)

                    if (category == null) {
                        Log.d("DEBUG_GAME", "Category not found")
                        return
                    }

                    val intent = Intent(this@GameActivity, GameListActivity::class.java)
                    intent.putExtra("categoryName", category.title)
                    intent.putExtra("gameList", ArrayList(category.gamesList))
                    startActivity(intent)
                }

                override fun onDeleteClick(categoryPosition: Int, gamePosition: Int) {
                    val dialogBinding = DialogDeleteBinding.inflate(layoutInflater)
                    val dialog = android.app.AlertDialog.Builder(this@GameActivity)
                        .setView(dialogBinding.root)
                        .create()
                    dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)

                    dialog.show()
                    dialog.window?.setLayout(
                        (resources.displayMetrics.widthPixels * 0.85).toInt(),
                        ViewGroup.LayoutParams.WRAP_CONTENT
                    )

                    dialogBinding.btnCancel.setOnClickListener {
                        dialog.dismiss()
                    }
                    dialogBinding.btnDelete.setOnClickListener {
                        val viewHolder =
                            binding.recyclerCategory.findViewHolderForAdapterPosition(
                                categoryPosition
                            )
                        val recyclerView =
                            viewHolder?.itemView?.findViewById<RecyclerView>(R.id.recyclerGames)
                        val adapter = recyclerView?.adapter as? GameAdapter
                        val deletedGame = categoryList[categoryPosition].gamesList[gamePosition]
                        adapter?.removeItem(gamePosition)

                        Snackbar.make(binding.root, "Game deleted", Snackbar.LENGTH_LONG)
                            .setAction("UNDO") {
                                val gameList = categoryList[categoryPosition].gamesList
                                gameList.add(gamePosition, deletedGame)
                                adapter?.notifyItemInserted(gamePosition)
                            }
                            .show()
                        dialog.dismiss()
                    }

                }

                override fun onEditClick(CategoryPosition: Int, gamePosition: Int) {
                    showEditBottomSheet(CategoryPosition, gamePosition)
                }

                override fun onGameClick(categoryPosition: Int, gamePosition: Int) {
                    val game = categoryList[categoryPosition].gamesList[gamePosition]
                    val categoryName = categoryList[categoryPosition].title
                    showGameDetailBottomSheet(game, categoryName)
                }
            })
            recyclerCategory.adapter = categoryAdapter
        }

    }

    fun listener() {
        binding.apply {
            btnClear.setOnClickListener {
                etSearch.text?.clear()
            }
            etSearch.addTextChangedListener {
                if (it.isNullOrEmpty()) {
                    btnClear.visibility = View.GONE
                } else {
                    btnClear.visibility = View.VISIBLE
                }
            }
            etSearch.doAfterTextChanged {
                if (it?.isEmpty() == true) {
                    // set original list set to adapter
                    categoryList.clear()
                    categoryList.addAll(categoryListOG)
                    categoryAdapter.notifyDataSetChanged()
                    tvNoData.visibility = View.GONE
                    recyclerCategory.visibility = View.VISIBLE
                } else {
                    searchGame(it.toString())
                }
            }
        }
    }


//        binding.etSearch.setOnEditorActionListener { v, actionId, event ->
//            if (actionId == android.view.inputmethod.EditorInfo.IME_ACTION_DONE) {
//                val searchText = binding.etSearch.text.toString().trim()
//                val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
//                imm.hideSoftInputFromWindow(binding.etSearch.windowToken, 0)
//
//                true
//            } else {
//                false
//            }
//        }

    private fun searchGame(userInput: String) {

        val filteredCategoryList = ArrayList<Category>()
        val query = userInput.lowercase().trim()
        for (category in categoryListOG) {
            val filteredGames = category.gamesList.filter { game ->
                val nameMatch = game.name.lowercase().contains(query)
                val freeMatch = when {
                    query.contains("free") -> game.isFree
                    query.contains("paid") -> !game.isFree
                    else -> true
                }
                val ratingMatch = try {
                    val ratingInput = query.toFloat()
                    game.rating >= ratingInput
                } catch (e: Exception) {
                    true
                }
                if (query.toFloatOrNull() != null) {
                    ratingMatch
                } else if (query.contains("free") || query.contains("paid")) {
                    freeMatch
                } else {
                    nameMatch
                }
            }
            if (filteredGames.isNotEmpty()) {
                filteredCategoryList.add(
                    Category(
                        category.title,
                        ArrayList(filteredGames)
                    )
                )
            }

            //        val filterList = categoryList.filter {
            //            it.title.lowercase().contains(userInput.lowercase())
            //        }
            //        if (filterList.isNotEmpty()){
            //            categoryList.clear()
            //            categoryList.addAll(filterList as MutableList<Category>)
            //            categoryAdapter.notifyDataSetChanged()
            //
            //        }else{
            //            // clear screen -- no data
            //            categoryList.clear()
            //            categoryAdapter.notifyDataSetChanged()
            //        }
        }

        categoryList.clear()
        categoryList.addAll(filteredCategoryList)
        categoryAdapter.notifyDataSetChanged()
        binding.apply {
            if (filteredCategoryList.isEmpty()) {
                tvNoData.visibility = View.VISIBLE
                recyclerCategory.visibility = View.GONE
            } else {
                tvNoData.visibility = View.GONE
                recyclerCategory.visibility = View.VISIBLE
            }
        }

    }

    //-------------------------------------------------------------------------------------

    fun showEditBottomSheet(categoryPosition: Int, gamePosition: Int) {

        val game = categoryList[categoryPosition].gamesList[gamePosition]
        var isImageValidate = false

        val dialog = com.google.android.material.bottomsheet.BottomSheetDialog(this)
        val editBottomSheetEditBinding = BottomSheetEditBinding.inflate(layoutInflater)

        editBottomSheetEditBinding.apply {
            etGameName.setText(game.name)
            etImageUrl.setText(game.imageUrl)
            etImageUrl.movementMethod = android.text.method.ScrollingMovementMethod()
            ratingBar.rating = game.rating
            tvRatingValue.text = String.format("%.1f", game.rating)

            loadImageWithValidation(
                context = this@GameActivity,
                url = game.imageUrl,
                imageView = imgGame,
            ) {
                if (it == true) {
                    game.imageUrl = etImageUrl.text.toString()
                }
                isImageValidate = it

            }
//            Glide.with(this@GameActivity)
//                .load(game.imageUrl)
//                .into(imgGame)

            val options = arrayListOf("Free", "Paid")
            val adapter = ArrayAdapter(
                this@GameActivity,
                android.R.layout.simple_list_item_1,
                options
            )
            actvType.setAdapter(adapter)

            actvType.setText(
                if (game.isFree) "Free" else "Paid",
                false
            )
            btnClose.setOnClickListener {
                dialog.dismiss()
            }

            ratingBar.setOnRatingBarChangeListener { _, rating, _ ->
                tvRatingValue.text = String.format("%.1f", rating)
            }
            btnCheck.setOnClickListener {
                val url = etImageUrl.text.toString().trim()

                if (url.isEmpty()) {
                    etImageUrl.error = "Enter URL"
                }else{
                    loadImageWithValidation(
                        context = this@GameActivity, url = url, imageView = imgGame,
                        isCheck = {
                                ischeck ->
                            if (ischeck) {
                                isImageValidate = true
                            } else {
                                isImageValidate = false
                                ToastUtils.showToast(
                                    context = this@GameActivity,
                                    message = "Invalid Image URL"
                                )
                            }
                        })
                }
            }
//            Glide.with(this)
//                .load(url)
//                .placeholder(R.drawable.ic_placeholder)
//                .error(R.drawable.ic_error)
//                .diskCacheStrategy(com.bumptech.glide.load.engine.DiskCacheStrategy.NONE)
//                .skipMemoryCache(true)
//                .into((binding.imgGame))
            btnSave.setOnClickListener {
                val updatedName = etGameName.text.toString().trim()
                val updatedUrl = etImageUrl.text.toString()
                val updatedRating = ratingBar.rating
                val type = actvType.text.toString()
                if (!isImageValidate){
                    ToastUtils.showToast(context = this@GameActivity, message = "Please validate image first")
                    return@setOnClickListener
                }
                if (etImageUrl.text.toString().trim() != game.imageUrl.trim()){
                    isImageValidate = false
                    ToastUtils.showToast(context = this@GameActivity, message = "Please validate image first")
                    return@setOnClickListener
                }
                if (updatedName.isEmpty()) {
                    etGameName.error = "Enter game name"
                    return@setOnClickListener
                }
                if (type.isEmpty()) {
                    Toast.makeText(this@GameActivity, "Select game type", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }
                game.name = updatedName
                game.imageUrl = updatedUrl
                game.rating = updatedRating
                game.isFree = actvType.text.toString() == "Free"

                if (updatedUrl.isEmpty()) {
                    imgGame.setImageResource(R.drawable.ic_placeholder)
                } else {
                    Glide.with(this@GameActivity)
                        .load(updatedUrl)
                        .diskCacheStrategy(com.bumptech.glide.load.engine.DiskCacheStrategy.NONE)
                        .skipMemoryCache(true)
                        .into(imgGame)
                }


                val viewHolder =
                    this@GameActivity.binding.recyclerCategory
                        .findViewHolderForAdapterPosition(categoryPosition)

                val recyclerView =
                    viewHolder?.itemView?.findViewById<RecyclerView>(R.id.recyclerGames)

                val gameAdapter = recyclerView?.adapter as? GameAdapter
                gameAdapter?.notifyDataSetChanged()
                dialog.dismiss()
            }
        }

        dialog.setCancelable(false)
        dialog.setContentView(editBottomSheetEditBinding.root)
        dialog.show()
    }

    @SuppressLint("ResourceAsColor")
    fun showGameDetailBottomSheet(game: Game, categoryName: String) {
        val dialog = com.google.android.material.bottomsheet.BottomSheetDialog(this)
        val binding = BottomSheetGameDetailBinding.inflate(layoutInflater)
        binding.apply {
            tvGameName.text = game.name
            tvRating.text = "Rating: ${game.rating}⭐"
            actvType.apply {
                text = if (game.isFree) "Free" else "Paid"
                setTextColor(
                    if (game.isFree) ContextCompat.getColor(
                        context,
                        R.color.green
                    ) else R.color.blue
                )
            }
            tvCategory.text = "Category: $categoryName"
            tvDescription.text =
                "${game.name} is a popular game with rating ${game.rating}. It is a ${if (game.isFree) "Free" else "paid"} game loved by players."
            btnClose.setOnClickListener {
                dialog.dismiss()
            }
            dialog.setCancelable(true)

            loadImageWithValidation(
                context = this@GameActivity,
                url = game.imageUrl,
                imageView = imgGame
            ) {

            }
//        Glide.with(this)
//            .load(game.imageUrl)
//            .into(binding.imgGame)
            dialog.setContentView(binding.root)
            dialog.show()
        }

    }
}
