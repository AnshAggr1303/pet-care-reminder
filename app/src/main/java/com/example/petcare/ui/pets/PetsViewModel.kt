package com.example.petcare.ui.pets

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.petcare.data.database.AppDatabase
import com.example.petcare.data.models.*
import com.example.petcare.data.repository.PetRepository
import kotlinx.coroutines.launch

class PetsViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: PetRepository
    val allPets: LiveData<List<Pet>>

    init {
        val database = AppDatabase.getDatabase(application)
        repository = PetRepository(
            database.petDao(),
            database.vaccinationDao(),
            database.feedingDao(),
            database.walkingDao()
        )
        allPets = repository.allPets
    }

    fun insertPet(pet: Pet) = viewModelScope.launch {
        repository.insertPet(pet)
    }

    fun updatePet(pet: Pet) = viewModelScope.launch {
        repository.updatePet(pet)
    }

    fun deletePet(pet: Pet) = viewModelScope.launch {
        repository.deletePet(pet)
    }

    fun getPetById(petId: Int): LiveData<Pet> = repository.getPetById(petId)

    // Vaccination methods
    fun insertVaccination(vaccination: Vaccination) = viewModelScope.launch {
        repository.insertVaccination(vaccination)
    }

    fun getVaccinationsForPet(petId: Int): LiveData<List<Vaccination>> =
        repository.getVaccinationsForPet(petId)

    fun getAllPendingVaccinations(): LiveData<List<Vaccination>> =
        repository.allPendingVaccinations

    // Feeding methods
    fun insertFeeding(feeding: FeedingSchedule) = viewModelScope.launch {
        repository.insertFeeding(feeding)
    }

    fun getFeedingsForPet(petId: Int): LiveData<List<FeedingSchedule>> =
        repository.getFeedingsForPet(petId)

    fun getAllRecurringFeedings(): LiveData<List<FeedingSchedule>> =
        repository.allRecurringFeedings

    // Walking methods
    fun insertWalking(walking: WalkingSchedule) = viewModelScope.launch {
        repository.insertWalking(walking)
    }

    fun getWalkingsForPet(petId: Int): LiveData<List<WalkingSchedule>> =
        repository.getWalkingsForPet(petId)

    fun getAllRecurringWalkings(): LiveData<List<WalkingSchedule>> =
        repository.allRecurringWalkings
}