package com.example.petcare.ui.pets

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.petcare.R
import com.example.petcare.data.models.Pet

class PetAdapter(
    private val onPetClick: (Pet) -> Unit
) : ListAdapter<Pet, PetAdapter.PetViewHolder>(PetDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PetViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_pet, parent, false)
        return PetViewHolder(view)
    }

    override fun onBindViewHolder(holder: PetViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class PetViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val imgPet: ImageView = itemView.findViewById(R.id.img_pet)
        private val tvName: TextView = itemView.findViewById(R.id.tv_pet_name)
        private val tvType: TextView = itemView.findViewById(R.id.tv_pet_type)
        private val tvBreed: TextView = itemView.findViewById(R.id.tv_pet_breed)
        private val tvAge: TextView = itemView.findViewById(R.id.tv_pet_age)

        fun bind(pet: Pet) {
            tvName.text = pet.name
            tvType.text = pet.type
            tvBreed.text = pet.breed
            tvAge.text = "${pet.age} years old"

            itemView.setOnClickListener {
                onPetClick(pet)
            }
        }
    }

    class PetDiffCallback : DiffUtil.ItemCallback<Pet>() {
        override fun areItemsTheSame(oldItem: Pet, newItem: Pet): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Pet, newItem: Pet): Boolean {
            return oldItem == newItem
        }
    }
}