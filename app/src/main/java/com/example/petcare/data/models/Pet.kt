package com.example.petcare.data.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "pets")
data class Pet(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val type: String,
    val breed: String,
    val age: Int,
    val photoUri: String? = null,
    val dateAdded: Long = System.currentTimeMillis()
)