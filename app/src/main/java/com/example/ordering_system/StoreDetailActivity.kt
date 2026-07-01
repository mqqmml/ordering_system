package com.example.ordering_system

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.ordering_system.adapter.DishAdapter
import com.example.ordering_system.data.CartManager
import com.example.ordering_system.data.DataProvider

class StoreDetailActivity : AppCompatActivity() {

    private lateinit var rvDishes: RecyclerView
    private lateinit var tvCartInfo: TextView
    private lateinit var btnCheckout: Button
    private var storeId: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_store_detail)

        storeId = intent.getIntExtra("store_id", -1)
        val storeName = intent.getStringExtra("store_name") ?: "店铺详情"
        supportActionBar?.title = storeName

        rvDishes = findViewById(R.id.rv_dishes)
        tvCartInfo = findViewById(R.id.tv_cart_info)
        btnCheckout = findViewById(R.id.btn_checkout)

        rvDishes.layoutManager = LinearLayoutManager(this)

        val store = DataProvider.getStores().find { it.id == storeId }
        if (store != null) {
            // 店铺信息展示
            val tvStoreInfo = findViewById<TextView>(R.id.tv_store_info)
            tvStoreInfo.text = "★${store.rating} | 月售${store.monthlySales}单 | ¥${store.minPrice.toInt()}起送 | 配送费¥${store.deliveryFee.toInt()} | ${store.deliveryTime}"

            // 按分类展示菜品
            val categories = store.dishes.groupBy { it.category }
            rvDishes.adapter = CategoryDishAdapter(categories, store.id) {
                updateCartInfo()
            }
        }

        updateCartInfo()

        btnCheckout.setOnClickListener {
            if (CartManager.getItems().isEmpty()) {
                Toast.makeText(this, "请先添加菜品到购物车", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val storeMinPrice = store?.minPrice ?: 0.0
            if (CartManager.getTotalPrice() < storeMinPrice) {
                Toast.makeText(this, "未达到起送价¥${storeMinPrice.toInt()}", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val intent = Intent(this, OrderActivity::class.java)
            intent.putExtra("store_name", storeName)
            startActivity(intent)
        }
    }

    private fun updateCartInfo() {
        val count = CartManager.getTotalCount()
        val totalPrice = CartManager.getTotalPrice()
        if (count > 0) {
            tvCartInfo.text = "已选${count}件 合计¥${String.format("%.2f", totalPrice)}"
            btnCheckout.isEnabled = true
            btnCheckout.text = "去结算"
        } else {
            tvCartInfo.text = "购物车为空"
            btnCheckout.isEnabled = true
        }
    }

    override fun onResume() {
        super.onResume()
        updateCartInfo()
    }
}
