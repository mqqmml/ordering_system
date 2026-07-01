package com.example.ordering_system.model

/**
 * 购物车条目数据模型
 */
data class CartItem(
    val storeId: Int,
    val dish: Dish,
    var quantity: Int = 1
)
