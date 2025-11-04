package com.example.petcare.data.models

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "walking_schedules",
    foreignKeys = [
        ForeignKey(
            entity = Pet::class,
            parentColumns = ["id"],
            childColumns = ["petId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class WalkingSchedule(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val petId: Int,
    val walkingTime: String,
    val duration: Int,
    val selectedDays: String,
    val isRecurring: Boolean = true,
    val reminderEnabled: Boolean = true
)