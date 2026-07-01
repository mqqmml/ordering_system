package com.example.ordering_system

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.ordering_system.adapter.CartAdapter
import com.example.ordering_system.data.CartManager

class OrderActivity : AppCompatActivity() {

    private lateinit var rvOrderItems: RecyclerView
    private lateinit var tvTotalPrice: TextView
    private lateinit var btnPay: Button
    private lateinit var adapter: CartAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_order)

        val storeName = intent.getStringExtra("store_name") ?: "订单"
        supportActionBar?.title = "订单确认 - $storeName"

        rvOrderItems = findViewById(R.id.rv_order_items)
        tvTotalPrice = findViewById(R.id.tv_order_total_price)
        btnPay = findViewById(R.id.btn_pay)

        rvOrderItems.layoutManager = LinearLayoutManager(this)

        updateOrderUI()

        btnPay.setOnClickListener {
            val totalPrice = CartManager.getTotalPrice()
            AlertDialog.Builder(this)
                .setTitle("确认支付")
                .setMessage("订单金额：¥${String.format("%.2f", totalPrice)}\n\n确认支付？")
                .setPositiveButton("确认支付") { _, _ ->
                    CartManager.clear()
                    Toast.makeText(this, "支付成功！感谢您的订购", Toast.LENGTH_LONG).show()
                    setResult(RESULT_OK) // 通知前一个页面刷新
                    finish()
                }
                .setNegativeButton("取消", null)
                .show()
        }
    }

    override fun onResume() {
        super.onResume()
        updateOrderUI()
    }

    private fun updateOrderUI() {
        val totalPrice = CartManager.getTotalPrice()
        tvTotalPrice.text = "合计：¥${String.format("%.2f", totalPrice)}"
        btnPay.text = "去支付 (¥${String.format("%.2f", totalPrice)})"

        if (CartManager.getItems().isEmpty()) {
            btnPay.isEnabled = false
        }

        adapter = CartAdapter {
            updateOrderUI()
            rvOrderItems.adapter?.notifyDataSetChanged()
        }
        rvOrderItems.adapter = adapter
    }
}
