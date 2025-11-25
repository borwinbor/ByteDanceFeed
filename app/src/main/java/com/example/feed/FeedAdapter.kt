package com.example.feed

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class FeedAdapter(private val dataList: List<FeedItem>) : RecyclerView.Adapter<FeedAdapter.FeedViewHolder>() {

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

        // 处理图片 (使用 Glide)
        if (item.coverUrl != null) {
            holder.ivCover.visibility = View.VISIBLE
            Glide.with(holder.itemView.context)
                .load(item.coverUrl)
                .into(holder.ivCover)
        } else {
            holder.ivCover.visibility = View.GONE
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