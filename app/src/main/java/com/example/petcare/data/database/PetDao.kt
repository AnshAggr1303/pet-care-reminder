package com.example.petcare.data.database

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.petcare.data.models.Pet

@Dao
interface PetDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPet(pet: Pet): Long

    @Update
    suspend fun updatePet(pet: Pet)

    @Delete
    suspend fun deletePet(pet: Pet)

    @Query("SELECT * FROM pets ORDER BY dateAdded DESC")
    fun getAllPets(): LiveData<List<Pet>>

    @Query("SELECT * FROM pets WHERE id = :petId")
    fun getPetById(petId: Int): LiveData<Pet>

    @Query("SELECT * FROM pets WHERE id = :petId")
    suspend fun getPetByIdSync(petId: Int): Pet?
}