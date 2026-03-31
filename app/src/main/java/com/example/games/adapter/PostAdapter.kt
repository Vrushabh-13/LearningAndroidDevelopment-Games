package com.example.games.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import androidx.viewbinding.ViewBinding
import com.example.games.databinding.ItemPostBinding
import com.example.games.model.Post

class PostAdapter(var list: ArrayList<Post>): RecyclerView.Adapter<PostAdapter.MyViewHolder>(){
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): MyViewHolder {
        val ItemPostBinding = ItemPostBinding.inflate(LayoutInflater.from(parent.context),
        parent, false)
        return MyViewHolder(ItemPostBinding)
    }

    override fun onBindViewHolder(
        holder: MyViewHolder,
        position: Int
    ) {
        val item = list[position]
        holder.itemPostBinding.apply {
            tvTitle.text = item.title
            tvBody.text = item.body
            tvId.text = (position + 1).toString()
        }    }

    override fun getItemCount(): Int {
      return list.size
    }

    class MyViewHolder(val itemPostBinding: ItemPostBinding): RecyclerView.ViewHolder(itemPostBinding.root)



}
