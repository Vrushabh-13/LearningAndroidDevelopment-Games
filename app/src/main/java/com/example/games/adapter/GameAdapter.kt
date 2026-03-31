package com.example.games.adapter
import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.PopupMenu
import androidx.recyclerview.widget.RecyclerView
import com.example.games.model.Game
import com.example.games.databinding.ItemGameBinding
import com.bumptech.glide.Glide
import com.example.games.R
import android.widget.Toast
import androidx.constraintlayout.helper.widget.Grid
import com.example.games.utils.GlideUtils


class GameAdapter(
    private val gameList: ArrayList<Game>? =arrayListOf(),
    private val listener: GameClickListener,
    private val categoryPosition: Int = 0,
    val isGrid: Boolean = false


): RecyclerView.Adapter<GameAdapter.GameViewHolder>() {
    class GameViewHolder(val binding: ItemGameBinding) : RecyclerView.ViewHolder(binding.root)
    interface GameClickListener {
        fun onDeleteClick(categoryPosition: Int, gamePosition: Int)
        fun onEditClick(categoryPosition: Int, gamePosition: Int)
        fun onGameClick(categoryPosition: Int, gamePosition: Int)
        fun onMoreClick(categoryPosition: Int)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GameViewHolder {
        val binding = ItemGameBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return GameViewHolder(binding)
    }

    override fun onBindViewHolder(holder: GameViewHolder, position: Int) {
        val game = gameList?.get(position)
        holder.binding.apply {
            // 1. Define your desired width in DP
            val widthInDp = 150

// 2. Convert DP to Pixels based on the device's screen density
            val density = root.context.resources.displayMetrics.density
            val widthInPx = (widthInDp * density).toInt()

            if (isGrid == true) {
                root.layoutParams = LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT
                )
            }else{
                root.layoutParams = LinearLayout.LayoutParams(
                    widthInPx, ViewGroup.LayoutParams.WRAP_CONTENT
                )
            }


        tvGameName.text = game?.name
        tvRating.text = game?.rating.toString()

        if (game?.isFree == true) {
            tvPrice.text = "Free"
            tvPrice.setTextColor(
                holder.itemView.context.getColor(R.color.green)
            )
        } else {
            tvPrice.text = "Paid"
            tvPrice.setTextColor(
                holder.itemView.context.getColor(R.color.blue)
            )
        }
            GlideUtils.loadImageWithValidation(context = holder.itemView.context, url = game?.imageUrl, imageView = imgGame, isCheck = { })
//        Glide.with(holder.itemView.context)
//            .load(game?.imageUrl)
//            .into(imgGame)

        imgMore.setOnClickListener{
            val popup = PopupMenu(
                holder.itemView.context,
                imgMore)
            popup.menuInflater.inflate(R.menu.game_menu, popup.menu)

            popup.setOnMenuItemClickListener{ item ->
                when(item.itemId){
                    R.id.menu_edit ->{
                       listener.onEditClick(categoryPosition = categoryPosition, gamePosition = position)
                        true
                    }
                    R.id.menu_delete ->{
                          val currentPosition = holder.adapterPosition
                          if(currentPosition != RecyclerView.NO_POSITION){
                              listener.onDeleteClick(categoryPosition, currentPosition)
                          }

                        true
                    }
                    else -> false

                }
                return@setOnMenuItemClickListener true

            }
            popup.show()

        }
        tvGameName.isSelected = true
        holder.itemView.setOnClickListener {
            val currentPosition = holder.adapterPosition
            if(currentPosition != RecyclerView.NO_POSITION) {
                listener.onGameClick(categoryPosition = categoryPosition, gamePosition = currentPosition)

            }
        }
        }
    }

    override fun getItemCount(): Int {
        return gameList?.size?:0
    }
    fun removeItem(position: Int){
        gameList?.removeAt(position)
        notifyItemRemoved(position)
    }
}