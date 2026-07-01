package com.example.ordering_system.data

import com.example.ordering_system.model.Dish
import com.example.ordering_system.model.Store

/**
 * 模拟服务器数据
 */
object DataProvider {

    fun getStores(): List<Store> {
        return listOf(
            Store(
                id = 1,
                name = "老王家常菜",
                rating = 4.8f,
                monthlySales = 2856,
                minPrice = 20.0,
                deliveryFee = 3.0,
                deliveryTime = "约30分钟",
                benefits = listOf("满30减5", "新用户立减8元"),
                imageRes = "store_wang",
                dishes = getWangDishes()
            ),
            Store(
                id = 2,
                name = "川味香餐厅",
                rating = 4.6f,
                monthlySales = 1932,
                minPrice = 25.0,
                deliveryFee = 4.0,
                deliveryTime = "约35分钟",
                benefits = listOf("满40减8", "满60减15"),
                imageRes = "store_chuan",
                dishes = getChuanDishes()
            ),
            Store(
                id = 3,
                name = "鲜味饺子馆",
                rating = 4.9f,
                monthlySales = 3641,
                minPrice = 15.0,
                deliveryFee = 2.0,
                deliveryTime = "约25分钟",
                benefits = listOf("满20减3", "首单免配送费"),
                imageRes = "store_jiaozi",
                dishes = getJiaoziDishes()
            ),
            Store(
                id = 4,
                name = "港式茶餐厅",
                rating = 4.7f,
                monthlySales = 2188,
                minPrice = 30.0,
                deliveryFee = 5.0,
                deliveryTime = "约40分钟",
                benefits = listOf("满50减10", "会员9折"),
                imageRes = "store_gang",
                dishes = getGangDishes()
            ),
            Store(
                id = 5,
                name = "快乐汉堡店",
                rating = 4.5f,
                monthlySales = 4521,
                minPrice = 18.0,
                deliveryFee = 3.0,
                deliveryTime = "约20分钟",
                benefits = listOf("满25减5", "第二件半价"),
                imageRes = "store_burger",
                dishes = getBurgerDishes()
            )
        )
    }

    private fun getWangDishes(): List<Dish> = listOf(
        Dish(101, "红烧肉套餐", 28.0, "经典红烧肉配米饭，肥而不腻", 856, 98, "dish_1", "热销"),
        Dish(102, "番茄炒蛋", 16.0, "家常番茄炒蛋，营养美味", 523, 97, "dish_2", "热销"),
        Dish(103, "宫保鸡丁", 32.0, "正宗川味宫保鸡丁", 412, 95, "dish_3", "热销"),
        Dish(104, "白米饭", 3.0, "香喷喷的白米饭", 1023, 99, "dish_4", "主食"),
        Dish(105, "葱油拌面", 12.0, "上海特色葱油拌面", 389, 96, "dish_5", "主食"),
        Dish(106, "酸辣土豆丝", 18.0, "开胃下饭酸辣土豆丝", 298, 94, "dish_6", "小食"),
        Dish(107, "紫菜蛋花汤", 8.0, "清淡鲜美紫菜蛋花汤", 267, 98, "dish_7", "饮品"),
        Dish(108, "冰镇酸梅汤", 6.0, "清凉解暑酸梅汤", 189, 97, "dish_8", "饮品")
    )

    private fun getChuanDishes(): List<Dish> = listOf(
        Dish(201, "水煮鱼", 48.0, "鲜嫩鱼片，麻辣鲜香", 523, 96, "dish_1", "热销"),
        Dish(202, "麻婆豆腐", 22.0, "正宗四川麻婆豆腐", 412, 98, "dish_2", "热销"),
        Dish(203, "回锅肉", 35.0, "经典川菜回锅肉", 389, 95, "dish_3", "热销"),
        Dish(204, "担担面", 18.0, "地道四川担担面", 298, 97, "dish_4", "主食"),
        Dish(205, "蛋炒饭", 15.0, "粒粒分明的蛋炒饭", 256, 96, "dish_5", "主食"),
        Dish(206, "口水鸡", 30.0, "麻辣鲜香口水鸡", 198, 94, "dish_6", "小食"),
        Dish(207, "凉粉", 12.0, "爽滑可口川北凉粉", 167, 97, "dish_7", "小食"),
        Dish(208, "冰粉", 10.0, "清凉解辣冰粉", 145, 99, "dish_8", "饮品")
    )

    private fun getJiaoziDishes(): List<Dish> = listOf(
        Dish(301, "白菜猪肉饺", 18.0, "经典白菜猪肉馅", 1289, 99, "dish_1", "热销"),
        Dish(302, "韭菜鸡蛋饺", 16.0, "鲜美韭菜鸡蛋馅", 1023, 98, "dish_2", "热销"),
        Dish(303, "三鲜饺子", 22.0, "虾仁猪肉三鲜馅", 856, 97, "dish_3", "热销"),
        Dish(304, "芹菜牛肉饺", 25.0, "芹菜牛肉馅料十足", 689, 96, "dish_4", "主食"),
        Dish(305, "酸汤水饺", 20.0, "酸辣开胃酸汤水饺", 523, 95, "dish_5", "主食"),
        Dish(306, "煎饺", 15.0, "金黄酥脆煎饺", 456, 98, "dish_6", "小食"),
        Dish(307, "小笼包", 12.0, "鲜肉小笼包一笼", 398, 97, "dish_7", "小食"),
        Dish(308, "豆浆", 5.0, "鲜榨豆浆", 289, 99, "dish_8", "饮品")
    )

    private fun getGangDishes(): List<Dish> = listOf(
        Dish(401, "叉烧饭", 35.0, "港式蜜汁叉烧饭", 698, 97, "dish_1", "热销"),
        Dish(402, "干炒牛河", 30.0, "经典干炒牛河", 523, 96, "dish_2", "热销"),
        Dish(403, "烧鹅饭", 42.0, "港式烧鹅腿饭", 456, 98, "dish_3", "热销"),
        Dish(404, "云吞面", 22.0, "鲜虾云吞面", 387, 97, "dish_4", "主食"),
        Dish(405, "煲仔饭", 38.0, "腊味煲仔饭", 298, 95, "dish_5", "主食"),
        Dish(406, "肠粉", 15.0, "鲜虾肠粉", 256, 98, "dish_6", "小食"),
        Dish(407, "虾饺", 20.0, "水晶虾饺皇", 223, 99, "dish_7", "小食"),
        Dish(408, "鸳鸯奶茶", 16.0, "港式鸳鸯奶茶", 189, 96, "dish_8", "饮品")
    )

    private fun getBurgerDishes(): List<Dish> = listOf(
        Dish(501, "经典牛肉堡", 25.0, "招牌经典牛肉汉堡", 1523, 98, "dish_1", "热销"),
        Dish(502, "香辣鸡腿堡", 22.0, "香辣酥脆鸡腿堡", 1256, 97, "dish_2", "热销"),
        Dish(503, "双层芝士堡", 32.0, "双层牛肉芝士汉堡", 987, 96, "dish_3", "热销"),
        Dish(504, "薯条（大）", 12.0, "金黄香脆大薯条", 1023, 98, "dish_4", "小食"),
        Dish(505, "鸡米花", 15.0, "香脆可口鸡米花", 856, 97, "dish_5", "小食"),
        Dish(506, "鸡翅（4块）", 18.0, "新奥尔良烤翅", 789, 96, "dish_6", "小食"),
        Dish(507, "可乐（大）", 10.0, "冰镇可口可乐", 1356, 99, "dish_7", "饮品"),
        Dish(508, "草莓圣代", 8.0, "甜蜜草莓圣代", 623, 98, "dish_8", "饮品")
    )
}
