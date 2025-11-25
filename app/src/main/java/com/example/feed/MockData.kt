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
                avatarUrl = "https://p3-passport.byteacctimg.com/img/user-avatar/12345~100x100.awebp",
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
                coverUrl = "https://gimg2.baidu.com/image_search/src=http%3A%2F%2Fsafe-img.xhscdn.com%2Fbw1%2F5d6b8e8d-8a9d-4c5d-9b6d-8e8d8a9d4c5d%3FimageView2%2F2%2Fw%2F1080%2Fformat%2Fjpg&refer=http%3A%2F%2Fsafe-img.xhscdn.com&app=2002&size=f9999,10000&q=a80&n=0&g=0n&fmt=auto?sec=1703400000&t=mock",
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
                coverUrl = "https://gimg2.baidu.com/image_search/src=http%3A%2F%2Fimg.zcool.cn%2Fcommunity%2F01d90d5765279f0000018c1b480709.jpg&refer=http%3A%2F%2Fimg.zcool.cn&app=2002&size=f9999,10000&q=a80&n=0&g=0n&fmt=auto?sec=1703400000&t=mock",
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