package com.example.feed

import kotlin.random.Random

object MockData {

    // 稳定的图片链接，用于测试
    private const val STABLE_IMAGE_URL = "https://th.bing.com/th/id/R.8bbf769b39bb26eefb9b6de51c23851d?rik=crTnc5i8A%2b8p7A&riu=http%3a%2f%2fpicview.iituku.com%2fcontentm%2fzhuanji%2fimg%2f202207%2f09%2fe7196ac159f7cf2b.jpg%2fnu&ehk=DYPLVpoNAXLj5qzwgR5vHf9DladFh%2b34s4UcuP3Kn6E%3d&risl=&pid=ImgRaw&r=0"
    private const val STABLE_AVATAR_URL = "https://picsum.photos/id/1005/50/50"

    /**
     * 生成一份模拟的列表数据，包含 20 条随机卡片
     * @param startId 开始的 ID 编号，用于模拟分页
     */
    fun getMockData(startId: Int = 1): List<FeedItem> {
        val list = ArrayList<FeedItem>()
        val pageSize = 20

        for (i in 0 until pageSize) {
            val currentId = startId + i

            // 随机选择卡片类型：50% 纯文本，50% 图文
            val isTextOnly = Random.nextBoolean()
            val cardType = if (isTextOnly) FeedItem.TYPE_TEXT else FeedItem.TYPE_IMAGE

            // 随机选择布局样式：30% 单列，70% 双列
            val layoutStyle = if (Random.nextInt(10) < 3) FeedItem.STYLE_SINGLE else FeedItem.STYLE_DOUBLE

            // 构造数据
            val item = FeedItem(
                id = currentId.toString(),
                type = cardType,
                title = "【第 $currentId 条数据】${if (layoutStyle == FeedItem.STYLE_SINGLE) "单列" else "双列"}：${if (cardType == FeedItem.TYPE_TEXT) "纯文字资讯" else "图文资讯"}",
                coverUrl = if (cardType == FeedItem.TYPE_IMAGE) STABLE_IMAGE_URL else null,
                avatarUrl = STABLE_AVATAR_URL,
                authorName = "字节训练营学员 No.$currentId",
                likeCount = Random.nextInt(100, 1000),
                layoutStyle = layoutStyle
            )
            list.add(item)
        }

        return list
    }
}