package com.example.feed

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

// 构造函数接收可变的 MutableList<FeedItem>
class FeedAdapter(private val dataList: MutableList<FeedItem>) : RecyclerView.Adapter<FeedAdapter.FeedViewHolder>() {

    // 【新增方法】让外部可以根据位置获取到数据项 (用于 GridLayoutManager.SpanSizeLookup)
    fun getItem(position: Int): FeedItem {
        return dataList[position]
    }

    // 【新增方法】用于删除 Item
    fun removeItem(position: Int) {
        // 1. 从数据源中移除
        dataList.removeAt(position)
        // 2. 通知 RecyclerView 刷新 UI
        notifyItemRemoved(position)
        // 3. 重新绑定后面的所有 Item，防止位置错乱
        notifyItemRangeChanged(position, itemCount)
    }

    // 【新增方法】用于追加数据 (Load More)
    fun addData(newItems: List<FeedItem>) {
        val startPosition = dataList.size
        dataList.addAll(newItems)
        // 通知 RecyclerView，从 startPosition 开始插入了多少条数据
        notifyItemRangeInserted(startPosition, newItems.size)
    }

    // 1. 创建 ViewHolder：加载 XML 布局
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FeedViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_feed, parent, false)
        return FeedViewHolder(view)
    }

    // 2. 绑定数据：把数据填入 View
    override fun onBindViewHolder(holder: FeedViewHolder, position: Int) {
        val item = dataList[position]

        // 设置文字
        holder.tvTitle.text = item.title
        holder.tvAuthor.text = item.authorName
        holder.tvLikes.text = "${item.likeCount} 赞"

        // 【图片加载逻辑】
        val imageUrl = item.coverUrl
        if (!imageUrl.isNullOrEmpty()) {
            holder.ivCover.visibility = View.VISIBLE
            Glide.with(holder.itemView.context)
                .load(imageUrl)
                // 增加占位图和错误图，方便调试图片加载问题
                .placeholder(R.drawable.ic_launcher_foreground)
                .error(R.drawable.ic_launcher_background)
                .into(holder.ivCover)
        } else {
            holder.ivCover.visibility = View.GONE
            // 重要：清除图片，避免复用时显示错乱
            Glide.with(holder.itemView.context).clear(holder.ivCover)
        }

        // 【新增代码：长按监听器】
        holder.itemView.setOnLongClickListener {
            val context = holder.itemView.context

            // 弹出确认对话框
            android.app.AlertDialog.Builder(context)
                .setTitle("删除确认")
                .setMessage("确定要删除这条 Feed 吗？")
                .setPositiveButton("确定") { dialog, which ->
                    removeItem(position) // 调用删除方法
                }
                .setNegativeButton("取消", null)
                .show()

            true // 返回 true 表示事件被消耗
        }
    }

    // 3. 告诉列表有多少条数据
    override fun getItemCount(): Int = dataList.size

    // 内部类 ViewHolder，持有 View 的引用
    class FeedViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvTitle: TextView = itemView.findViewById(R.id.tv_title)
        val ivCover: ImageView = itemView.findViewById(R.id.iv_cover)
        val tvAuthor: TextView = itemView.findViewById(R.id.tv_author)
        val tvLikes: TextView = itemView.findViewById(R.id.tv_likes)
    }
}