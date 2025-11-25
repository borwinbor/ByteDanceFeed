package com.example.feed

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import android.util.Log // 引入 Logcat

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: FeedAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById<RecyclerView>(R.id.recycler_view)

        // 1. 获取数据并创建 Adapter
        // 关键修改：调用 .toMutableList() 将不可变的 List 转换为可变的 MutableList
        val data = MockData.getMockData().toMutableList()
        adapter = FeedAdapter(data)

        // 2. 【核心步骤】创建 GridLayoutManager，总列数为 2
        val spanCount = 2
        val layoutManager = GridLayoutManager(this, spanCount)

        // 3. 【核心步骤】设置 SpanSizeLookup 实现混排逻辑
        layoutManager.spanSizeLookup = object : GridLayoutManager.SpanSizeLookup() {
            override fun getSpanSize(position: Int): Int {
                val item = adapter.getItem(position)

                return when (item.layoutStyle) {
                    FeedItem.STYLE_SINGLE ->
                        spanCount // 单列样式：跨越 2 列
                    FeedItem.STYLE_DOUBLE ->
                        1         // 双列样式：跨越 1 列
                    else ->
                        spanCount
                }
            }
        }

        // 4. 应用 LayoutManager 和 Adapter
        recyclerView.layoutManager = layoutManager
        recyclerView.adapter = adapter

        // 5. 【新增代码】无限加载滚动监听
        recyclerView.addOnScrollListener(object : RecyclerView.OnScrollListener() {

            override fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int) {
                super.onScrolled(recyclerView, dx, dy)

                if (dy <= 0) return // 只处理向下滑动

                val layoutManager = recyclerView.layoutManager as? GridLayoutManager ?: return

                val totalItemCount = layoutManager.itemCount
                val lastVisibleItemPosition = layoutManager.findLastVisibleItemPosition()

                // 倒数第 5 个 Item 时开始加载
                val loadingThreshold = 5

                if (lastVisibleItemPosition >= totalItemCount - loadingThreshold) {
                    // 触发加载更多
                    loadMore()
                }
            }
        })
    } // onCreate 方法结束

    // 【新增方法】模拟加载更多数据
    private fun loadMore() {
        // Log.d("LoadMore", "触发加载更多")

        // 实际项目中这里要加一个 isLoading 锁，避免重复请求。
        // 为了简化，我们只使用 postDelayed 模拟异步请求。

        // 延时 1 秒模拟网络请求耗时
        recyclerView.postDelayed({
            val newItems = MockData.getMockData() // 再次使用 MockData 模拟新数据
            adapter.addData(newItems)
        }, 1000)
    }
}