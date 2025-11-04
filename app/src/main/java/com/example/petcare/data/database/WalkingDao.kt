package com.example.petcare.data.database

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.petcare.data.models.WalkingSchedule

@Dao
interface WalkingDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertWalking(walking: WalkingSchedule): Long

    @Update
    suspend fun updateWalking(walking: WalkingSchedule)

    @Delete
    suspend fun deleteWalking(walking: WalkingSchedule)

    @Query("SELECT * FROM walking_schedules WHERE petId = :petId ORDER BY walkingTime ASC")
    fun getWalkingsForPet(petId: Int): LiveData<List<WalkingSchedule>>

    @Query("SELECT * FROM walking_schedules WHERE isRecurring = 1")
    fun getAllRecurringWalkings(): LiveData<List<WalkingSchedule>>

    @Query("SELECT * FROM walking_schedules")
    suspend fun getAllWalkingsSync(): List<WalkingSchedule>
}