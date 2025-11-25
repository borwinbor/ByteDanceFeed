package com.example.feed

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
// 【新增或确认】导入 SwipeRefreshLayout
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import android.util.Log

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: FeedAdapter
    private lateinit var swipeRefreshLayout: SwipeRefreshLayout

    private var currentPage = 1
    private var isLoading = false
    private val MAX_PAGE = 4 // 假设最多加载 4 页

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // 确保 R.layout.activity_main.xml 根元素是 SwipeRefreshLayout
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recycler_view)
        swipeRefreshLayout = findViewById<SwipeRefreshLayout>(R.id.swipe_refresh_layout)

        // 1. 初始化 Adapter 和数据
        val data = MockData.getMockData(startId = 1).toMutableList()
        adapter = FeedAdapter(data)

        // 2. 混排 LayoutManager
        val spanCount = 2
        val layoutManager = GridLayoutManager(this, spanCount)
        layoutManager.spanSizeLookup = object : GridLayoutManager.SpanSizeLookup() {
            override fun getSpanSize(position: Int): Int {
                // 【核心改造】Loading Item 永远占满全行 (spanCount)
                return if (adapter.getItemViewType(position) == FeedItem.TYPE_LOADING) {
                    spanCount // Loading Footer 占 2 列
                } else {
                    val item = adapter.getItem(position)
                    if (item.layoutStyle == FeedItem.STYLE_SINGLE) spanCount else 1 // Feed Item 根据样式分配
                }
            }
        }

        recyclerView.layoutManager = layoutManager
        recyclerView.adapter = adapter

        // 3. 下拉刷新监听
        swipeRefreshLayout.setOnRefreshListener {
            loadDataForRefresh()
        }

        // 4. 无限加载滚动监听
        recyclerView.addOnScrollListener(object : RecyclerView.OnScrollListener() {

            override fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int) {
                super.onScrolled(recyclerView, dx, dy)

                // 排除向上滚动或正在加载的情况
                if (dy <= 0 || isLoading) return

                val layoutManager = recyclerView.layoutManager as? GridLayoutManager ?: return

                val totalItemCount = layoutManager.itemCount
                val lastVisibleItemPosition = layoutManager.findLastVisibleItemPosition()

                // 倒数第 5 个 Item 时就开始加载
                val loadingThreshold = 5

                // 确保不是在显示 Load End 状态时重复触发加载
                val isLoadEnd = adapter.loadState.status == LoadStateItem.STATUS_LOAD_END

                if (lastVisibleItemPosition >= totalItemCount - loadingThreshold && !isLoadEnd) {
                    loadMore()
                }
            }
        })
    }

    // 【实现】模拟刷新逻辑
    private fun loadDataForRefresh() {
        if (isLoading) return
        isLoading = true

        recyclerView.postDelayed({
            // 1. 清空现有数据
            adapter.dataList.clear()
            // 2. 重新加载第一页数据
            val newData = MockData.getMockData(startId = 1).toMutableList()
            adapter.dataList.addAll(newData)
            adapter.notifyDataSetChanged()

            // 3. 重置状态
            swipeRefreshLayout.isRefreshing = false
            currentPage = 1
            isLoading = false
            adapter.setLoadState(LoadStateItem.STATUS_LOAD_SUCCESS) // 重置底部状态
            Log.d("MainActivity", "刷新完成，当前页码: $currentPage")
        }, 1500)
    }

    // 【实现】无限加载逻辑 (包含加载状态设置)
    private fun loadMore() {
        if (isLoading) return

        if (currentPage >= MAX_PAGE) {
            adapter.setLoadState(LoadStateItem.STATUS_LOAD_END)
            return
        }

        isLoading = true
        adapter.setLoadState(LoadStateItem.STATUS_LOADING) // 设置底部为加载中

        recyclerView.postDelayed({
            // 模拟加载成功或失败 (可以用来测试失败提示)
            // if (currentPage == 2) {
            //     adapter.setLoadState(LoadStateItem.STATUS_LOAD_FAILED)
            //     isLoading = false
            //     return@postDelayed
            // }

            val nextPageIdStart = currentPage * 20 + 1
            val newItems = MockData.getMockData(startId = nextPageIdStart)

            if (newItems.isNotEmpty()) {
                adapter.addData(newItems)
                currentPage++
                isLoading = false
                adapter.setLoadState(LoadStateItem.STATUS_LOAD_SUCCESS) // 成功后隐藏 Loading
                Log.d("MainActivity", "加载成功，当前页码: $currentPage")
            } else {
                isLoading = false
                adapter.setLoadState(LoadStateItem.STATUS_LOAD_END)
            }
        }, 1000)
    }
}