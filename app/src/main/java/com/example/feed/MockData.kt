package com.example.feed

object MockData {

    // 生成一份模拟的列表数据
    fun getMockData(): List<FeedItem> {
        val list = ArrayList<FeedItem>()

        // 模拟第1条：单列，纯文字
        list.add(
            FeedItem(
                id = "1001",
                type = FeedItem.TYPE_TEXT,
                title = "字节跳动训练营结营任务发布，同学们加油！",
                coverUrl = null,
                avatarUrl = null,
                authorName = "技术学院",
                likeCount = 88,
                layoutStyle = FeedItem.STYLE_SINGLE
            )
        )

        // 模拟第2条：双列，带图
        list.add(
            FeedItem(
                id = "1002",
                type = FeedItem.TYPE_IMAGE,
                title = "周末去爬山，风景真不错",
                coverUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/b/b6/Image_created_with_a_neural_network_%284%29.jpg/640px-Image_created_with_a_neural_network_%284%29.jpg",
                avatarUrl = null,
                authorName = "旅行达人",
                likeCount = 233,
                layoutStyle = FeedItem.STYLE_DOUBLE
            )
        )

        // 模拟第3条：双列，带图
        list.add(
            FeedItem(
                id = "1003",
                type = FeedItem.TYPE_IMAGE,
                title = "Android 学习笔记：RecyclerView的使用",
                coverUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/b/b6/Image_created_with_a_neural_network_%284%29.jpg/640px-Image_created_with_a_neural_network_%284%29.jpg",
                avatarUrl = null,
                authorName = "小白学代码",
                likeCount = 12,
                layoutStyle = FeedItem.STYLE_DOUBLE
            )
        )

        // 你可以按这个格式多复制几条，凑够10条左右方便看效果

        return list
    }
}