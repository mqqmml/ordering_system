package com.example.ordering_system

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.ordering_system.adapter.StoreAdapter
import com.example.ordering_system.data.DataProvider

class MainActivity : AppCompatActivity() {

    private lateinit var rvStores: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 设置标题
        supportActionBar?.title = "网上订餐"

        rvStores = findViewById(R.id.rv_stores)
        rvStores.layoutManager = LinearLayoutManager(this)

        val stores = DataProvider.getStores()
        val adapter = StoreAdapter(stores) { store ->
            val intent = Intent(this, StoreDetailActivity::class.java).apply {
                putExtra("store_id", store.id)
                putExtra("store_name", store.name)
            }
            startActivity(intent)
        }
        rvStores.adapter = adapter
    }
}
