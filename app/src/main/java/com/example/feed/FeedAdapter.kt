package com.example.feed

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

// 适配器继承自 RecyclerView.Adapter<RecyclerView.ViewHolder> 以支持多类型
class FeedAdapter(val dataList: MutableList<FeedItem>) :
    RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    // 【核心变量】列表底部的加载状态，初始为成功状态
    var loadState: LoadStateItem = LoadStateItem(LoadStateItem.STATUS_LOAD_SUCCESS)

    // 获取当前位置的数据项
    fun getItem(position: Int): FeedItem {
        return dataList[position]
    }

    // 【核心改造】获取总数：是数据数 + 1 (如果需要显示 Loading Footer)
    override fun getItemCount(): Int {
        // 如果列表为空，则不显示 footer。否则显示 数据数 + 1 (footer)
        return if (dataList.isEmpty()) 0 else dataList.size + 1
    }

    // 【核心改造】区分 View Type
    override fun getItemViewType(position: Int): Int {
        // 如果是列表的最后一个位置，返回加载类型
        return if (position == dataList.size) {
            FeedItem.TYPE_LOADING
        } else {
            // 否则，根据数据类型返回
            dataList[position].type
        }
    }

    // 【新增】设置加载状态并刷新底部 Item
    fun setLoadState(status: Int) {
        val oldStatus = loadState.status
        // 使用 copy 更新状态，保持数据不可变性（虽然 loadState 不是 val）
        loadState = loadState.copy(status = status)

        // 只有在状态改变时，才通知刷新 Loading Item (通常是最后一个 item)
        if (oldStatus != status) {
            notifyItemChanged(itemCount - 1)
        }
    }

    // 【功能一：长按删除】
    fun removeItem(position: Int) {
        dataList.removeAt(position)
        notifyItemRemoved(position)
        notifyItemRangeChanged(position, itemCount)
    }

    // 【功能二：无限加载】
    fun addData(newItems: List<FeedItem>) {
        val startPosition = dataList.size
        dataList.addAll(newItems)
        notifyItemRangeInserted(startPosition, newItems.size)
    }

    // 1. 创建 ViewHolder：根据 View Type 加载不同布局
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return if (viewType == FeedItem.TYPE_LOADING) {
            // 加载 Loading 布局
            val view = LayoutInflater.from(parent.context).inflate(R.layout.item_load_state, parent, false)
            LoadStateViewHolder(view)
        } else {
            // 加载普通 Item 布局
            val view = LayoutInflater.from(parent.context).inflate(R.layout.item_feed, parent, false)
            FeedViewHolder(view)
        }
    }

    // 2. 绑定数据：根据 ViewHolder 类型进行绑定
    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        if (holder is LoadStateViewHolder) {
            // 绑定 Loading Footer 的状态
            holder.bind(loadState)
        } else if (holder is FeedViewHolder) {
            val item = dataList[position]
            holder.bind(item) // 绑定卡片数据

            // 绑定长按删除事件
            holder.itemView.setOnLongClickListener {
                android.app.AlertDialog.Builder(holder.itemView.context)
                    .setTitle("删除确认")
                    .setMessage("确定要删除这条 Feed 吗？")
                    .setPositiveButton("确定") { _, _ ->
                        removeItem(position)
                    }
                    .setNegativeButton("取消", null)
                    .show()
                true
            }
        }
    }

    // 普通卡片 ViewHolder (FeedItem)
    inner class FeedViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvTitle: TextView = itemView.findViewById(R.id.tv_title)
        val ivCover: ImageView = itemView.findViewById(R.id.iv_cover)
        val tvAuthor: TextView = itemView.findViewById(R.id.tv_author)
        val tvLikes: TextView = itemView.findViewById(R.id.tv_likes)

        fun bind(item: FeedItem) {
            tvTitle.text = item.title
            tvAuthor.text = item.authorName
            tvLikes.text = "${item.likeCount} 赞"

            val imageUrl = item.coverUrl
            if (!imageUrl.isNullOrEmpty()) {
                ivCover.visibility = View.VISIBLE
                Glide.with(itemView.context).load(imageUrl)
                    .placeholder(R.drawable.ic_launcher_foreground)
                    .error(R.drawable.ic_launcher_background)
                    .into(ivCover)
            } else {
                ivCover.visibility = View.GONE
                Glide.with(itemView.context).clear(ivCover)
            }
        }
    }

    // Loading Footer ViewHolder (LoadStateItem)
    inner class LoadStateViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val progressBar: ProgressBar = itemView.findViewById(R.id.progress_bar)
        private val tvMessage: TextView = itemView.findViewById(R.id.tv_load_message)

        fun bind(loadState: LoadStateItem) {
            when (loadState.status) {
                LoadStateItem.STATUS_LOADING -> {
                    progressBar.visibility = View.VISIBLE
                    tvMessage.text = "正在加载中..."
                    itemView.setOnClickListener(null) // 加载中不可点击
                }
                LoadStateItem.STATUS_LOAD_END -> {
                    progressBar.visibility = View.GONE
                    tvMessage.text = "--- 已经到底啦 ---"
                    itemView.setOnClickListener(null)
                }
                LoadStateItem.STATUS_LOAD_FAILED -> {
                    progressBar.visibility = View.GONE
                    tvMessage.text = "加载失败，点击重试"
                    // 【关键】增加点击重试事件
                    itemView.setOnClickListener {
                        // TODO: 在 MVVM 架构中，这里应该通知 ViewModel 重新加载
                    }
                }
                else -> {
                    progressBar.visibility = View.GONE
                    tvMessage.text = ""
                }
            }
        }
    }
}