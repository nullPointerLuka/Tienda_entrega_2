package com.example.tienda.ui.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.tienda.R
import com.example.tienda.data.local.HistoryEntity

class HistoryAdapter(private var items: List<HistoryEntity>) :
    RecyclerView.Adapter<HistoryAdapter.HistoryViewHolder>() {

    inner class HistoryViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imgProduct: ImageView = view.findViewById(R.id.imgProduct)
        val tvDate: TextView = view.findViewById(R.id.tvDate)
        val tvPrice: TextView = view.findViewById(R.id.tvPrice)
        val tvStatus: TextView = view.findViewById(R.id.tvStatus)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HistoryViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_history, parent, false)
        return HistoryViewHolder(view)
    }

    override fun onBindViewHolder(holder: HistoryViewHolder, position: Int) {
        val item = items[position]

        // Cargar imagen con Glide
        Glide.with(holder.itemView.context)
            .load(item.imageUrl)
            .placeholder(R.drawable.user_avatar)
            .into(holder.imgProduct)

        holder.tvDate.text = item.date
        holder.tvPrice.text = "$${item.price}"
        holder.tvStatus.text = item.status

        holder.tvStatus.setTextColor(
            holder.itemView.context.getColor(
                when (item.status.lowercase()) {
                    "entregado" -> R.color.primary
                    "en camino" -> R.color.secondary
                    else -> R.color.background_dark
                }
            )
        )
    }

    override fun getItemCount() = items.size

    fun updateData(newItems: List<HistoryEntity>) {
        items = newItems
        notifyDataSetChanged()
    }
}
