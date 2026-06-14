package com.tiyu.app.ui.home

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.tiyu.app.databinding.ItemRecentActivityBinding
import com.tiyu.app.domain.model.TrainingSession

class RecentActivityAdapter :
    ListAdapter<TrainingSession, RecentActivityAdapter.RecentActivityViewHolder>(DiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecentActivityViewHolder {
        val binding = ItemRecentActivityBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return RecentActivityViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RecentActivityViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class RecentActivityViewHolder(
        private val binding: ItemRecentActivityBinding
    ) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: TrainingSession) {
            binding.tvDate.text = item.dayLabel
            binding.tvTitle.text = item.title
            binding.tvDetail.text = item.detail
            binding.tvDuration.text = item.durationLabel
            binding.ivIcon.setImageResource(item.iconRes)
        }
    }

    private companion object {
        val DiffCallback = object : DiffUtil.ItemCallback<TrainingSession>() {
            override fun areItemsTheSame(oldItem: TrainingSession, newItem: TrainingSession): Boolean {
                return oldItem.id == newItem.id
            }

            override fun areContentsTheSame(oldItem: TrainingSession, newItem: TrainingSession): Boolean {
                return oldItem == newItem
            }
        }
    }
}
