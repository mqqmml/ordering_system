package com.example.ordering_system

import android.view.View
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.ordering_system.adapter.DishAdapter
import com.example.ordering_system.data.CartManager
import com.example.ordering_system.model.Dish

/**
 * 菜品ViewHolder（用于带分类的列表）
 */
class DishViewHolder(view: View) : RecyclerView.ViewHolder(view) {
    val ivDishImg: ImageView = view.findViewById(R.id.iv_dish_img)
    val tvName: TextView = view.findViewById(R.id.tv_dish_name)
    val tvPrice: TextView = view.findViewById(R.id.tv_dish_price)
    val tvSales: TextView = view.findViewById(R.id.tv_dish_sales)
    val tvPraise: TextView = view.findViewById(R.id.tv_dish_praise)
    val tvDesc: TextView = view.findViewById(R.id.tv_dish_desc)
    val btnAdd: ImageButton = view.findViewById(R.id.btn_add)
    val btnMinus: ImageButton = view.findViewById(R.id.btn_minus)
    val tvQuantity: TextView = view.findViewById(R.id.tv_quantity)

    fun bind(dish: Dish, storeId: Int, onCartChanged: () -> Unit) {
        tvName.text = dish.name
        tvPrice.text = "¥${String.format("%.2f", dish.price)}"
        tvSales.text = "月售${dish.salesCount}份"
        tvPraise.text = "好评率${dish.praiseRate}%"
        tvDesc.text = dish.description

        // 根据菜品ID显示真实照片
        ivDishImg.setImageResource(DishAdapter.getDishImage(dish.id))

        updateQuantityUI(dish)

        btnAdd.setOnClickListener {
            CartManager.addItem(storeId, dish)
            updateQuantityUI(dish)
            onCartChanged()
        }

        btnMinus.setOnClickListener {
            CartManager.decreaseQuantity(dish.id)
            updateQuantityUI(dish)
            onCartChanged()
        }
    }

    private fun updateQuantityUI(dish: Dish) {
        val quantity = CartManager.getQuantity(dish.id)
        if (quantity > 0) {
            btnMinus.visibility = View.VISIBLE
            tvQuantity.visibility = View.VISIBLE
            tvQuantity.text = quantity.toString()
        } else {
            btnMinus.visibility = View.GONE
            tvQuantity.visibility = View.GONE
        }
    }
}
