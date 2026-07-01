package com.example.ordering_system.model

/**
 * 菜品数据模型
 */
data class Dish(
    val id: Int,
    val name: String,       // 菜品名称
    val price: Double,      // 价格
    val description: String,// 描述
    val salesCount: Int,    // 月售数量
    val praiseRate: Int,    // 好评率
    val imageRes: String,   // 菜品图片资源名
    val category: String    // 菜品分类（如：热销、主食、小食、饮品）
)
