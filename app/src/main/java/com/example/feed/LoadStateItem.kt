package com.example.feed

/**
 * 列表底部的加载状态模型
 */
data class LoadStateItem(
    val status: Int = STATUS_LOADING // 默认是加载中
) {
    companion object {
        const val STATUS_LOADING = 1      // 正在加载中
        const val STATUS_LOAD_END = 2     // 已经到底了
        const val STATUS_LOAD_FAILED = 3  // 加载失败
        const val STATUS_LOAD_SUCCESS = 4 // 加载成功（加载更多后隐藏）
    }
}