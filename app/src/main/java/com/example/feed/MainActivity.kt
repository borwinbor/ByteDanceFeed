package com.example.feed

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. 找到 RecyclerView 控件
        val recyclerView = findViewById<RecyclerView>(R.id.recycler_view)

        // 2. 获取假数据 (这时候 MockData 就被用到了！)
        val data = MockData.getMockData()

        // 3. 设置布局管理器 (线性布局，像微信朋友圈一样垂直排列)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // 4. 设置适配器
        recyclerView.adapter = FeedAdapter(data)
    }
}