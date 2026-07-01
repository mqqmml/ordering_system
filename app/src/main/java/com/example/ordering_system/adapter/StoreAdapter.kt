package com.example.ordering_system.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.ordering_system.R
import com.example.ordering_system.model.Store

class StoreAdapter(
    private val stores: List<Store>,
    private val onItemClick: (Store) -> Unit
) : RecyclerView.Adapter<StoreAdapter.ViewHolder>() {

    companion object {
        private val logoMap = mapOf(
            1 to R.drawable.store_logo_1,
            2 to R.drawable.store_logo_2,
            3 to R.drawable.store_logo_3,
            4 to R.drawable.store_logo_4,
            5 to R.drawable.store_logo_5
        )
    }

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val cardView: CardView = view.findViewById(R.id.card_store)
        val ivLogo: ImageView = view.findViewById(R.id.iv_store_logo)
        val tvName: TextView = view.findViewById(R.id.tv_store_name)
        val tvRating: TextView = view.findViewById(R.id.tv_rating)
        val tvSales: TextView = view.findViewById(R.id.tv_monthly_sales)
        val tvMinPrice: TextView = view.findViewById(R.id.tv_min_price)
        val tvDeliveryFee: TextView = view.findViewById(R.id.tv_delivery_fee)
        val tvDeliveryTime: TextView = view.findViewById(R.id.tv_delivery_time)
        val tvBenefits: TextView = view.findViewById(R.id.tv_benefits)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_store, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val store = stores[position]
        holder.tvName.text = store.name
        holder.tvRating.text = "★ ${store.rating}"
        holder.tvSales.text = "月售${store.monthlySales}单"
        holder.tvMinPrice.text = "¥${store.minPrice.toInt()}起送"
        holder.tvDeliveryFee.text = "配送费¥${store.deliveryFee.toInt()}"
        holder.tvDeliveryTime.text = store.deliveryTime
        holder.tvBenefits.text = store.benefits.joinToString(" | ")

        // 设置店铺Logo
        val logoRes = logoMap[store.id] ?: R.drawable.store_logo_1
        holder.ivLogo.setImageResource(logoRes)

        holder.cardView.setOnClickListener {
            onItemClick(store)
        }
    }

    override fun getItemCount() = stores.size
}
