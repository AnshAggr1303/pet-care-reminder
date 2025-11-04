package com.example.petcare.data.models

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "vaccinations",
    foreignKeys = [
        ForeignKey(
            entity = Pet::class,
            parentColumns = ["id"],
            childColumns = ["petId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class Vaccination(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val petId: Int,
    val vaccineName: String,
    val date: Long,
    val nextDueDate: Long,
    val notes: String? = null,
    val isCompleted: Boolean = false,
    val reminderEnabled: Boolean = true
)