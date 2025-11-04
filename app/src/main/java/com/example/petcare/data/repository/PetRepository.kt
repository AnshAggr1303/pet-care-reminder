package com.example.petcare.data.repository

import androidx.lifecycle.LiveData
import com.example.petcare.data.database.*
import com.example.petcare.data.models.*

class PetRepository(
    private val petDao: PetDao,
    private val vaccinationDao: VaccinationDao,
    private val feedingDao: FeedingDao,
    private val walkingDao: WalkingDao
) {

    val allPets: LiveData<List<Pet>> = petDao.getAllPets()

    suspend fun insertPet(pet: Pet): Long = petDao.insertPet(pet)
    suspend fun updatePet(pet: Pet) = petDao.updatePet(pet)
    suspend fun deletePet(pet: Pet) = petDao.deletePet(pet)
    fun getPetById(petId: Int): LiveData<Pet> = petDao.getPetById(petId)

    suspend fun insertVaccination(vaccination: Vaccination): Long =
        vaccinationDao.insertVaccination(vaccination)
    suspend fun updateVaccination(vaccination: Vaccination) =
        vaccinationDao.updateVaccination(vaccination)
    suspend fun deleteVaccination(vaccination: Vaccination) =
        vaccinationDao.deleteVaccination(vaccination)
    fun getVaccinationsForPet(petId: Int): LiveData<List<Vaccination>> =
        vaccinationDao.getVaccinationsForPet(petId)
    val allPendingVaccinations: LiveData<List<Vaccination>> =
        vaccinationDao.getAllPendingVaccinations()

    suspend fun insertFeeding(feeding: FeedingSchedule): Long =
        feedingDao.insertFeeding(feeding)
    suspend fun updateFeeding(feeding: FeedingSchedule) =
        feedingDao.updateFeeding(feeding)
    suspend fun deleteFeeding(feeding: FeedingSchedule) =
        feedingDao.deleteFeeding(feeding)
    fun getFeedingsForPet(petId: Int): LiveData<List<FeedingSchedule>> =
        feedingDao.getFeedingsForPet(petId)
    val allRecurringFeedings: LiveData<List<FeedingSchedule>> =
        feedingDao.getAllRecurringFeedings()

    suspend fun insertWalking(walking: WalkingSchedule): Long =
        walkingDao.insertWalking(walking)
    suspend fun updateWalking(walking: WalkingSchedule) =
        walkingDao.updateWalking(walking)
    suspend fun deleteWalking(walking: WalkingSchedule) =
        walkingDao.deleteWalking(walking)
    fun getWalkingsForPet(petId: Int): LiveData<List<WalkingSchedule>> =
        walkingDao.getWalkingsForPet(petId)
    val allRecurringWalkings: LiveData<List<WalkingSchedule>> =
        walkingDao.getAllRecurringWalkings()
}