package com.example.ordering_system.model

/**
 * 店铺数据模型
 */
data class Store(
    val id: Int,
    val name: String,           // 店铺名称
    val rating: Float,          // 评分
    val monthlySales: Int,      // 月销售量
    val minPrice: Double,       // 起送价格
    val deliveryFee: Double,    // 配送费用
    val deliveryTime: String,   // 配送时间
    val benefits: List<String>, // 福利列表（如满减、折扣）
    val imageRes: String,       // 店铺图片资源名
    val dishes: List<Dish>      // 菜品列表
)
