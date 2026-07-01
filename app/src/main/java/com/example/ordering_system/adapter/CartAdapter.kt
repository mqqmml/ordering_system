package com.example.ordering_system.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.ordering_system.R
import com.example.ordering_system.data.CartManager
import com.example.ordering_system.model.CartItem

class CartAdapter(
    private val onCartChanged: () -> Unit
) : RecyclerView.Adapter<CartAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvName: TextView = view.findViewById(R.id.tv_cart_dish_name)
        val tvPrice: TextView = view.findViewById(R.id.tv_cart_dish_price)
        val tvQuantity: TextView = view.findViewById(R.id.tv_cart_quantity)
        val tvSubtotal: TextView = view.findViewById(R.id.tv_cart_subtotal)
        val btnAdd: ImageButton = view.findViewById(R.id.btn_cart_add)
        val btnMinus: ImageButton = view.findViewById(R.id.btn_cart_minus)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cart, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = CartManager.getItems()[position]
        holder.tvName.text = item.dish.name
        holder.tvPrice.text = "¥${String.format("%.2f", item.dish.price)}"
        holder.tvQuantity.text = item.quantity.toString()
        holder.tvSubtotal.text = "¥${String.format("%.2f", item.dish.price * item.quantity)}"

        holder.btnAdd.setOnClickListener {
            CartManager.increaseQuantity(item.dish.id)
            notifyItemChanged(position)
            onCartChanged()
        }

        holder.btnMinus.setOnClickListener {
            if (item.quantity > 1) {
                CartManager.decreaseQuantity(item.dish.id)
                notifyItemChanged(position)
            } else {
                CartManager.removeItem(item.dish)
                notifyDataSetChanged()
            }
            onCartChanged()
        }
    }

    override fun getItemCount() = CartManager.getItems().size
}
