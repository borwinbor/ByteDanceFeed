package com.example.feed

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    // 使用 lateinit var 可以在 onCreate 中初始化，方便 loadMore 等方法使用
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: FeedAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById<RecyclerView>(R.id.recycler_view)

        // 1. 获取数据并创建 Adapter：必须是可变列表
        val data = MockData.getMockData().toMutableList()
        adapter = FeedAdapter(data)

        // 2. 【核心：混排基础】创建 GridLayoutManager，总列数为 2
        val spanCount = 2
        val layoutManager = GridLayoutManager(this, spanCount)

        // 3. 【核心：混排逻辑】设置 SpanSizeLookup
        layoutManager.spanSizeLookup = object : GridLayoutManager.SpanSizeLookup() {
            override fun getSpanSize(position: Int): Int {
                val item = adapter.getItem(position)

                // 根据数据项的排版样式，返回跨越的列数
                return when (item.layoutStyle) {
                    FeedItem.STYLE_SINGLE ->
                        spanCount // 单列样式：占满 2 列
                    FeedItem.STYLE_DOUBLE ->
                        1         // 双列样式：占 1 列
                    else ->
                        spanCount
                }
            }
        }

        // 4. 应用 LayoutManager 和 Adapter
        recyclerView.layoutManager = layoutManager
        recyclerView.adapter = adapter

        // 5. 【核心：无限加载】滚动监听
        recyclerView.addOnScrollListener(object : RecyclerView.OnScrollListener() {

            override fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int) {
                super.onScrolled(recyclerView, dx, dy)

                if (dy <= 0) return // 只处理向下滑动

                // 使用我们设置的 layoutManager
                val layoutManager = recyclerView.layoutManager as? GridLayoutManager ?: return

                val totalItemCount = layoutManager.itemCount
                val lastVisibleItemPosition = layoutManager.findLastVisibleItemPosition()

                // 倒数第 5 个 Item 时就开始加载
                val loadingThreshold = 5

                // 如果最后一个可见 Item 位置，已经到达或超过了倒数第5个 Item
                if (lastVisibleItemPosition >= totalItemCount - loadingThreshold) {

                    // 实际项目这里需要加锁，防止重复加载，但我们先用模拟函数
                    loadMore()
                }
            }
        })
    }

    // 【无限加载：模拟网络请求】
    private fun loadMore() {
        // 为了演示，我们只在 Adapter 的 itemCount 小于 50 时才加载，避免无限内存占用
        if (adapter.itemCount > 50) return

        // 延时 1 秒模拟网络请求耗时
        recyclerView.postDelayed({
            val newItems = MockData.getMockData() // 再次使用 MockData 模拟新数据
            adapter.addData(newItems)
        }, 1000)
    }
}