package com.example.petcare.data.database

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.petcare.data.models.FeedingSchedule

@Dao
interface FeedingDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFeeding(feeding: FeedingSchedule): Long

    @Update
    suspend fun updateFeeding(feeding: FeedingSchedule)

    @Delete
    suspend fun deleteFeeding(feeding: FeedingSchedule)

    @Query("SELECT * FROM feeding_schedules WHERE petId = :petId ORDER BY feedingTime ASC")
    fun getFeedingsForPet(petId: Int): LiveData<List<FeedingSchedule>>

    @Query("SELECT * FROM feeding_schedules WHERE isRecurring = 1")
    fun getAllRecurringFeedings(): LiveData<List<FeedingSchedule>>

    @Query("SELECT * FROM feeding_schedules")
    suspend fun getAllFeedingsSync(): List<FeedingSchedule>
}