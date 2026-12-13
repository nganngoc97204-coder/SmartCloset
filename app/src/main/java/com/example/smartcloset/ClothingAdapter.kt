package com.example.smartcloset

import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ClothingAdapter(
    private var items: List<ClothingItem>,
    private val onItemClick: (ClothingItem) -> Unit
) : RecyclerView.Adapter<ClothingAdapter.ClothingViewHolder>() {

    class ClothingViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val image: ImageView = itemView.findViewById(R.id.imgItemPhotoCard)
        val tvPreview: TextView = itemView.findViewById(R.id.tvItemPreviewText)
        val tvName: TextView = itemView.findViewById(R.id.tvItemName)
        val tvMeta: TextView = itemView.findViewById(R.id.tvItemMeta)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ClothingViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_clothing_card, parent, false)
        return ClothingViewHolder(view)
    }

    override fun onBindViewHolder(holder: ClothingViewHolder, position: Int) {
        val item = items[position]
        holder.tvPreview.text = item.category.uppercase()
        holder.tvName.text = item.name
        holder.tvMeta.text = "${item.color}  •  ${item.style}"
        if (!item.imageUri.isNullOrBlank()) {
            try { holder.image.setImageURI(Uri.parse(item.imageUri)); holder.image.scaleType = ImageView.ScaleType.CENTER_CROP }
            catch (_: Exception) { holder.image.setImageResource(R.drawable.ic_clothing_placeholder) }
        } else {
            holder.image.setImageResource(R.drawable.ic_clothing_placeholder)
            holder.image.scaleType = ImageView.ScaleType.CENTER_INSIDE
        }
        holder.itemView.setOnClickListener { onItemClick(item) }
    }

    override fun getItemCount(): Int = items.size
    fun updateList(newList: List<ClothingItem>) { items = newList; notifyDataSetChanged() }
}
