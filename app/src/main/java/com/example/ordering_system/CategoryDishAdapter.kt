package com.example.ordering_system

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.ordering_system.adapter.DishAdapter
import com.example.ordering_system.model.Dish

/**
 * 带分类标题的菜品适配器
 */
class CategoryDishAdapter(
    private val categoryMap: Map<String, List<Dish>>,
    private val storeId: Int,
    private val onCartChanged: () -> Unit
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    companion object {
        private const val TYPE_CATEGORY = 0
        private const val TYPE_DISH = 1
    }

    private val items = mutableListOf<Any>()

    init {
        categoryMap.forEach { (category, dishes) ->
            items.add(category)
            items.addAll(dishes)
        }
    }

    override fun getItemViewType(position: Int): Int {
        return if (items[position] is String) TYPE_CATEGORY else TYPE_DISH
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return if (viewType == TYPE_CATEGORY) {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_category_header, parent, false)
            CategoryViewHolder(view)
        } else {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_dish, parent, false)
            DishViewHolder(view)
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when (holder) {
            is CategoryViewHolder -> {
                val category = items[position] as String
                holder.tvCategory.text = category
            }
            is DishViewHolder -> {
                val dish = items[position] as Dish
                holder.bind(dish, storeId, onCartChanged)
            }
        }
    }

    override fun getItemCount() = items.size

    class CategoryViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvCategory: TextView = view.findViewById(R.id.tv_category)
    }
}
