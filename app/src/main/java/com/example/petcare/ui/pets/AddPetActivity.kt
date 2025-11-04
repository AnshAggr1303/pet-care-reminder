package com.example.petcare.ui.pets

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.lifecycle.ViewModelProvider
import com.google.android.material.textfield.TextInputEditText
import com.example.petcare.R
import com.example.petcare.data.models.Pet

class AddPetActivity : AppCompatActivity() {

    private lateinit var toolbar: Toolbar
    private lateinit var etName: TextInputEditText
    private lateinit var spinnerType: AutoCompleteTextView
    private lateinit var etBreed: TextInputEditText
    private lateinit var etAge: TextInputEditText
    private lateinit var btnSave: Button
    private lateinit var btnCancel: Button

    private lateinit var viewModel: PetsViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_pet)

        initViews()
        setupToolbar()
        setupTypeSpinner()
        setupViewModel()
        setupClickListeners()
    }

    private fun initViews() {
        toolbar = findViewById(R.id.toolbar)
        etName = findViewById(R.id.et_pet_name)
        spinnerType = findViewById(R.id.spinner_pet_type)
        etBreed = findViewById(R.id.et_pet_breed)
        etAge = findViewById(R.id.et_pet_age)
        btnSave = findViewById(R.id.btn_save)
        btnCancel = findViewById(R.id.btn_cancel)
    }

    private fun setupToolbar() {
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener { finish() }
    }

    private fun setupTypeSpinner() {
        val petTypes = arrayOf("Dog", "Cat", "Bird", "Rabbit", "Other")
        val adapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, petTypes)
        spinnerType.setAdapter(adapter)
    }

    private fun setupViewModel() {
        viewModel = ViewModelProvider(this)[PetsViewModel::class.java]
    }

    private fun setupClickListeners() {
        btnSave.setOnClickListener {
            savePet()
        }

        btnCancel.setOnClickListener {
            finish()
        }
    }

    private fun savePet() {
        val name = etName.text.toString().trim()
        val type = spinnerType.text.toString().trim()
        val breed = etBreed.text.toString().trim()
        val ageStr = etAge.text.toString().trim()

        if (name.isEmpty() || type.isEmpty() || breed.isEmpty() || ageStr.isEmpty()) {
            Toast.makeText(this, R.string.fill_all_fields, Toast.LENGTH_SHORT).show()
            return
        }

        val age = ageStr.toIntOrNull() ?: 0

        val pet = Pet(
            name = name,
            type = type,
            breed = breed,
            age = age
        )

        viewModel.insertPet(pet)
        Toast.makeText(this, R.string.pet_added, Toast.LENGTH_SHORT).show()
        finish()
    }
}