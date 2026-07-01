package com.example.ordering_system.data

import com.example.ordering_system.model.CartItem
import com.example.ordering_system.model.Dish
import com.example.ordering_system.model.Store

/**
 * 购物车管理器（单例）
 * 管理购物车的增删改查操作
 */
object CartManager {
    private val cartItems = mutableListOf<CartItem>()
    var currentStoreId: Int = -1

    fun getItems(): List<CartItem> = cartItems.toList()

    fun addItem(storeId: Int, dish: Dish) {
        // 如果切换了店铺，清空购物车
        if (currentStoreId != storeId) {
            cartItems.clear()
            currentStoreId = storeId
        }
        val existing = cartItems.find { it.dish.id == dish.id }
        if (existing != null) {
            existing.quantity++
        } else {
            cartItems.add(CartItem(storeId, dish, 1))
        }
    }

    fun removeItem(dish: Dish) {
        cartItems.removeAll { it.dish.id == dish.id }
    }

    fun increaseQuantity(dishId: Int) {
        cartItems.find { it.dish.id == dishId }?.let { it.quantity++ }
    }

    fun decreaseQuantity(dishId: Int) {
        val item = cartItems.find { it.dish.id == dishId }
        if (item != null) {
            if (item.quantity > 1) {
                item.quantity--
            } else {
                cartItems.remove(item)
            }
        }
    }

    fun getTotalCount(): Int = cartItems.sumOf { it.quantity }

    fun getTotalPrice(): Double = cartItems.sumOf { it.dish.price * it.quantity }

    fun clear() {
        cartItems.clear()
        currentStoreId = -1
    }

    fun getQuantity(dishId: Int): Int {
        return cartItems.find { it.dish.id == dishId }?.quantity ?: 0
    }
}
