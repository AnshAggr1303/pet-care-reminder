package com.example.petcare.ui.pets

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.petcare.R
import com.example.petcare.data.models.FeedingSchedule

class FeedingAdapter : ListAdapter<FeedingSchedule, FeedingAdapter.ViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_feeding, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvFeedingTime: TextView = itemView.findViewById(R.id.tv_feeding_time)
        private val tvFoodType: TextView = itemView.findViewById(R.id.tv_food_type)
        private val tvQuantity: TextView = itemView.findViewById(R.id.tv_quantity)

        fun bind(feeding: FeedingSchedule) {
            tvFeedingTime.text = feeding.feedingTime
            tvFoodType.text = feeding.foodType
            tvQuantity.text = feeding.quantity
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<FeedingSchedule>() {
        override fun areItemsTheSame(oldItem: FeedingSchedule, newItem: FeedingSchedule): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: FeedingSchedule, newItem: FeedingSchedule): Boolean {
            return oldItem == newItem
        }
    }
}