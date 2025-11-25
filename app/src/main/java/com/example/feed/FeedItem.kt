package com.example.feed

/**
 * Feed流的数据模型
 */
data class FeedItem(
    val id: String,             // 唯一ID
    val type: Int,              // 卡片类型：比如 1是纯文，2是图文
    val title: String,          // 标题/内容
    val coverUrl: String?,      // 图片链接
    val avatarUrl: String?,     // 作者头像
    val authorName: String,     // 作者名字
    val likeCount: Int,         // 点赞数
    val layoutStyle: Int        // 排版样式：1是单列(Single)，2是双列(Double)
) {
    // 定义一些常量，方便后续判断类型
    companion object {
        const val TYPE_TEXT = 1
        const val TYPE_IMAGE = 2

        // 【新增】底部加载状态类型，必须是独特的数字
        const val TYPE_LOADING = 99

        const val STYLE_SINGLE = 1
        const val STYLE_DOUBLE = 2
    }
}