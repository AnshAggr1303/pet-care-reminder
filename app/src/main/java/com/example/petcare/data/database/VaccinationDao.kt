package com.example.petcare.data.database

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.petcare.data.models.Vaccination

@Dao
interface VaccinationDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertVaccination(vaccination: Vaccination): Long

    @Update
    suspend fun updateVaccination(vaccination: Vaccination)

    @Delete
    suspend fun deleteVaccination(vaccination: Vaccination)

    @Query("SELECT * FROM vaccinations WHERE petId = :petId ORDER BY nextDueDate ASC")
    fun getVaccinationsForPet(petId: Int): LiveData<List<Vaccination>>

    @Query("SELECT * FROM vaccinations WHERE isCompleted = 0 ORDER BY nextDueDate ASC")
    fun getAllPendingVaccinations(): LiveData<List<Vaccination>>

    @Query("SELECT * FROM vaccinations WHERE nextDueDate <= :date AND isCompleted = 0")
    suspend fun getUpcomingVaccinations(date: Long): List<Vaccination>
}