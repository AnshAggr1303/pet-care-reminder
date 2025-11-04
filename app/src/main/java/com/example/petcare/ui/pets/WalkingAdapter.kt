package com.example.petcare.ui.pets

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.petcare.R
import com.example.petcare.data.models.WalkingSchedule

class WalkingAdapter : ListAdapter<WalkingSchedule, WalkingAdapter.ViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_walking, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvWalkingTime: TextView = itemView.findViewById(R.id.tv_walking_time)
        private val tvDuration: TextView = itemView.findViewById(R.id.tv_duration)
        private val tvDays: TextView = itemView.findViewById(R.id.tv_days)

        fun bind(walking: WalkingSchedule) {
            tvWalkingTime.text = walking.walkingTime
            tvDuration.text = "${walking.duration} min"
            tvDays.text = walking.selectedDays
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<WalkingSchedule>() {
        override fun areItemsTheSame(oldItem: WalkingSchedule, newItem: WalkingSchedule): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: WalkingSchedule, newItem: WalkingSchedule): Boolean {
            return oldItem == newItem
        }
    }
}