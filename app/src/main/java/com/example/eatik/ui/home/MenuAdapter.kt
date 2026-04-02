package com.example.eatik.ui.home

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.eatik.R
import com.example.eatik.data.local.MenuEntity
import com.example.eatik.databinding.ItemMenuBinding

class MenuAdapter(private val onItemDelete: (MenuEntity) -> Unit) : ListAdapter<MenuEntity, MenuAdapter.ViewHolder>(DIFF_CALLBACK) {

    companion object {
        private const val IMAGE_URL = "http://192.168.0.238:8080/uploads/"

        private val DIFF_CALLBACK = object : DiffUtil.ItemCallback<MenuEntity>() {
            override fun areItemsTheSame(oldItem: MenuEntity, newItem: MenuEntity): Boolean {
                return oldItem.id == newItem.id
            }

            override fun areContentsTheSame(oldItem: MenuEntity, newItem: MenuEntity): Boolean {
                return oldItem == newItem
            }
        }
    }

    class ViewHolder(val binding: ItemMenuBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemMenuBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val menu = getItem(position)
        val context = holder.itemView.context
        
        holder.binding.tvMenuId.text = "#${menu.id}"
        holder.binding.tvMenuName.text = menu.nama
        holder.binding.tvMenuPrice.text = "Rp ${menu.harga}"
        holder.binding.tvMenuDescription.text = menu.deskripsi

        if (menu.status.equals("HABIS", ignoreCase = true)) {
            holder.binding.tvStatus.text = "Habis"
            holder.binding.tvStatus.background = ContextCompat.getDrawable(context, R.drawable.bg_status_habis)
        } else {
            holder.binding.tvStatus.text = "Tersedia"
            holder.binding.tvStatus.background = ContextCompat.getDrawable(context, R.drawable.bg_status_available)
        }

        val fullImageUrl = IMAGE_URL + menu.foto
        
        Glide.with(context)
            .load(fullImageUrl)
            .placeholder(R.drawable.ic_placeholder)
            .error(R.drawable.no_food)
            .into(holder.binding.ivMenu)

        holder.binding.btnDelete.setOnClickListener {
            onItemDelete(menu)
        }
    }
}
