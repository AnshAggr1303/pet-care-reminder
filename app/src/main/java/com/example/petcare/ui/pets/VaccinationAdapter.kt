package com.example.petcare.ui.pets

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.petcare.R
import com.example.petcare.data.models.Vaccination
import java.text.SimpleDateFormat
import java.util.*

class VaccinationAdapter : ListAdapter<Vaccination, VaccinationAdapter.ViewHolder>(DiffCallback()) {

    private val dateFormat = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_vaccination, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvVaccineName: TextView = itemView.findViewById(R.id.tv_vaccine_name)
        private val tvNextDue: TextView = itemView.findViewById(R.id.tv_next_due)
        private val tvNotes: TextView = itemView.findViewById(R.id.tv_notes)

        fun bind(vaccination: Vaccination) {
            tvVaccineName.text = vaccination.vaccineName
            tvNextDue.text = "Next Due: ${dateFormat.format(Date(vaccination.nextDueDate))}"

            if (vaccination.notes.isNullOrEmpty()) {
                tvNotes.visibility = View.GONE
            } else {
                tvNotes.visibility = View.VISIBLE
                tvNotes.text = vaccination.notes
            }
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<Vaccination>() {
        override fun areItemsTheSame(oldItem: Vaccination, newItem: Vaccination): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Vaccination, newItem: Vaccination): Boolean {
            return oldItem == newItem
        }
    }
}