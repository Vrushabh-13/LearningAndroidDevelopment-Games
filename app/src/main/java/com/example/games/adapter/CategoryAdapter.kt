package com.example.games.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.games.databinding.ItemCategoryBinding
import com.example.games.model.Category
import com.example.games.model.Game

class CategoryAdapter(
    private var categoryList: ArrayList<Category>,
    private val listener: GameAdapter.GameClickListener
) : RecyclerView.Adapter<CategoryAdapter.CategoryViewHolder>() {

    class CategoryViewHolder(val binding: ItemCategoryBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryViewHolder {
        val binding = ItemCategoryBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return CategoryViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CategoryViewHolder, position: Int) {

        val category = categoryList[position]
        holder.binding.apply {
            tvCategoryTitle.text = category.title
            var displayList: ArrayList<Game>?= arrayListOf()
            if(category.gamesList.size >= 6){
                displayList = category.gamesList.slice(0..6) as ArrayList<Game>?
//                recyclerGames.adapter = GameAdapter(gameList = displayList,listener = listener, categoryPosition = position)
                btnMore.setOnClickListener {
                    listener.onMoreClick(categoryPosition = position)
                }

            }else{
                displayList = category.gamesList
                btnMore.visibility = View.GONE
//                recyclerGames.adapter = GameAdapter(gameList = category.gamesList,listener = listener, categoryPosition = position)

            }
            recyclerGames.adapter = GameAdapter(gameList =displayList,listener = listener, categoryPosition = position)

        }
    }

    override fun getItemCount(): Int {
        return categoryList.size
    }


}