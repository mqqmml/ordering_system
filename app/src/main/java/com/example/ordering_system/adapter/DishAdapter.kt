package com.example.ordering_system.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.ordering_system.R
import com.example.ordering_system.data.CartManager
import com.example.ordering_system.model.Dish

class DishAdapter(
    private val dishes: List<Dish>,
    private val storeId: Int,
    private val onCartChanged: () -> Unit
) : RecyclerView.Adapter<DishAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val ivDishImg: ImageView = view.findViewById(R.id.iv_dish_img)
        val tvName: TextView = view.findViewById(R.id.tv_dish_name)
        val tvPrice: TextView = view.findViewById(R.id.tv_dish_price)
        val tvSales: TextView = view.findViewById(R.id.tv_dish_sales)
        val tvPraise: TextView = view.findViewById(R.id.tv_dish_praise)
        val tvDesc: TextView = view.findViewById(R.id.tv_dish_desc)
        val btnAdd: ImageButton = view.findViewById(R.id.btn_add)
        val btnMinus: ImageButton = view.findViewById(R.id.btn_minus)
        val tvQuantity: TextView = view.findViewById(R.id.tv_quantity)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_dish, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val dish = dishes[position]
        holder.tvName.text = dish.name
        holder.tvPrice.text = "¥${String.format("%.2f", dish.price)}"
        holder.tvSales.text = "月售${dish.salesCount}份"
        holder.tvPraise.text = "好评率${dish.praiseRate}%"
        holder.tvDesc.text = dish.description

        // 根据菜品ID显示真实照片（循环使用7张菜品照片）
        holder.ivDishImg.setImageResource(getDishImage(dish.id))

        updateQuantityUI(holder, dish)

        holder.btnAdd.setOnClickListener {
            CartManager.addItem(storeId, dish)
            updateQuantityUI(holder, dish)
            onCartChanged()
        }

        holder.btnMinus.setOnClickListener {
            CartManager.decreaseQuantity(dish.id)
            updateQuantityUI(holder, dish)
            onCartChanged()
        }
    }

    private fun updateQuantityUI(holder: ViewHolder, dish: Dish) {
        val quantity = CartManager.getQuantity(dish.id)
        if (quantity > 0) {
            holder.btnMinus.visibility = View.VISIBLE
            holder.tvQuantity.visibility = View.VISIBLE
            holder.tvQuantity.text = quantity.toString()
        } else {
            holder.btnMinus.visibility = View.GONE
            holder.tvQuantity.visibility = View.GONE
        }
    }

    override fun getItemCount() = dishes.size

    companion object {
        // 7张真实菜品照片，根据dish.id循环使用
        private val DISH_PHOTOS = intArrayOf(
            R.drawable.dish_photo_01,
            R.drawable.dish_photo_02,
            R.drawable.dish_photo_03,
            R.drawable.dish_photo_04,
            R.drawable.dish_photo_05,
            R.drawable.dish_photo_06,
            R.drawable.dish_photo_07
        )

        fun getDishImage(dishId: Int): Int {
            return DISH_PHOTOS[(dishId - 101) % DISH_PHOTOS.size]
        }
    }
}
