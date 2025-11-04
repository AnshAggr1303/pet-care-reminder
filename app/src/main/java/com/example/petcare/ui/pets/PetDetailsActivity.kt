package com.example.petcare.ui.pets

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.petcare.R
import com.example.petcare.data.models.FeedingSchedule
import com.example.petcare.data.models.Vaccination
import com.example.petcare.data.models.WalkingSchedule
import com.google.android.material.chip.Chip
import com.google.android.material.chip.ChipGroup
import com.google.android.material.textfield.TextInputEditText
import java.text.SimpleDateFormat
import java.util.*

class PetDetailsActivity : AppCompatActivity() {

    private lateinit var toolbar: Toolbar
    private lateinit var tvPetName: TextView
    private lateinit var tvPetInfo: TextView
    private lateinit var imgPetHeader: ImageView

    private lateinit var btnAddVaccination: Button
    private lateinit var btnAddFeeding: Button
    private lateinit var btnAddWalking: Button

    private lateinit var recyclerVaccinations: RecyclerView
    private lateinit var recyclerFeeding: RecyclerView
    private lateinit var recyclerWalking: RecyclerView

    private lateinit var tvNoVaccinations: TextView
    private lateinit var tvNoFeeding: TextView
    private lateinit var tvNoWalking: TextView

    private lateinit var vaccinationAdapter: VaccinationAdapter
    private lateinit var feedingAdapter: FeedingAdapter
    private lateinit var walkingAdapter: WalkingAdapter

    private lateinit var viewModel: PetsViewModel
    private var petId: Int = -1

    private val dateFormat = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pet_details)

        petId = intent.getIntExtra("PET_ID", -1)
        if (petId == -1) {
            finish()
            return
        }

        initViews()
        setupToolbar()
        setupRecyclerViews()
        setupViewModel()
        setupClickListeners()
    }

    private fun initViews() {
        toolbar = findViewById(R.id.toolbar)
        tvPetName = findViewById(R.id.tv_pet_name)
        tvPetInfo = findViewById(R.id.tv_pet_info)
        imgPetHeader = findViewById(R.id.img_pet_header)

        btnAddVaccination = findViewById(R.id.btn_add_vaccination)
        btnAddFeeding = findViewById(R.id.btn_add_feeding)
        btnAddWalking = findViewById(R.id.btn_add_walking)

        recyclerVaccinations = findViewById(R.id.recycler_vaccinations)
        recyclerFeeding = findViewById(R.id.recycler_feeding)
        recyclerWalking = findViewById(R.id.recycler_walking)

        tvNoVaccinations = findViewById(R.id.tv_no_vaccinations)
        tvNoFeeding = findViewById(R.id.tv_no_feeding)
        tvNoWalking = findViewById(R.id.tv_no_walking)
    }

    private fun setupToolbar() {
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener { finish() }
    }

    private fun setupRecyclerViews() {
        // Vaccinations
        vaccinationAdapter = VaccinationAdapter()
        recyclerVaccinations.apply {
            layoutManager = LinearLayoutManager(this@PetDetailsActivity)
            adapter = vaccinationAdapter
        }

        // Feeding
        feedingAdapter = FeedingAdapter()
        recyclerFeeding.apply {
            layoutManager = LinearLayoutManager(this@PetDetailsActivity)
            adapter = feedingAdapter
        }

        // Walking
        walkingAdapter = WalkingAdapter()
        recyclerWalking.apply {
            layoutManager = LinearLayoutManager(this@PetDetailsActivity)
            adapter = walkingAdapter
        }
    }

    private fun setupViewModel() {
        viewModel = ViewModelProvider(this)[PetsViewModel::class.java]

        viewModel.getPetById(petId).observe(this) { pet ->
            pet?.let {
                tvPetName.text = it.name
                tvPetInfo.text = "${it.type} • ${it.breed} • ${it.age} years"
                toolbar.title = it.name
            }
        }

        viewModel.getVaccinationsForPet(petId).observe(this) { vaccinations ->
            if (vaccinations.isEmpty()) {
                recyclerVaccinations.visibility = View.GONE
                tvNoVaccinations.visibility = View.VISIBLE
            } else {
                recyclerVaccinations.visibility = View.VISIBLE
                tvNoVaccinations.visibility = View.GONE
                vaccinationAdapter.submitList(vaccinations)
            }
        }

        viewModel.getFeedingsForPet(petId).observe(this) { feedings ->
            if (feedings.isEmpty()) {
                recyclerFeeding.visibility = View.GONE
                tvNoFeeding.visibility = View.VISIBLE
            } else {
                recyclerFeeding.visibility = View.VISIBLE
                tvNoFeeding.visibility = View.GONE
                feedingAdapter.submitList(feedings)
            }
        }

        viewModel.getWalkingsForPet(petId).observe(this) { walkings ->
            if (walkings.isEmpty()) {
                recyclerWalking.visibility = View.GONE
                tvNoWalking.visibility = View.VISIBLE
            } else {
                recyclerWalking.visibility = View.VISIBLE
                tvNoWalking.visibility = View.GONE
                walkingAdapter.submitList(walkings)
            }
        }
    }

    private fun setupClickListeners() {
        btnAddVaccination.setOnClickListener { showAddVaccinationDialog() }
        btnAddFeeding.setOnClickListener { showAddFeedingDialog() }
        btnAddWalking.setOnClickListener { showAddWalkingDialog() }
    }

    private fun showAddVaccinationDialog() {
        val dialogView = layoutInflater.inflate(R.layout.dialog_add_vaccination, null)
        val etVaccineName = dialogView.findViewById<TextInputEditText>(R.id.et_vaccine_name)
        val etVaccinationDate = dialogView.findViewById<TextInputEditText>(R.id.et_vaccination_date)
        val etNextDueDate = dialogView.findViewById<TextInputEditText>(R.id.et_next_due_date)
        val etNotes = dialogView.findViewById<TextInputEditText>(R.id.et_notes)

        var vaccinationDateMillis: Long = 0
        var nextDueDateMillis: Long = 0

        etVaccinationDate.setOnClickListener {
            val calendar = Calendar.getInstance()
            DatePickerDialog(this, { _, year, month, day ->
                calendar.set(year, month, day)
                vaccinationDateMillis = calendar.timeInMillis
                etVaccinationDate.setText(dateFormat.format(calendar.time))
            }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)).show()
        }

        etNextDueDate.setOnClickListener {
            val calendar = Calendar.getInstance()
            DatePickerDialog(this, { _, year, month, day ->
                calendar.set(year, month, day)
                nextDueDateMillis = calendar.timeInMillis
                etNextDueDate.setText(dateFormat.format(calendar.time))
            }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)).show()
        }

        val dialog = AlertDialog.Builder(this).setView(dialogView).create()

        dialogView.findViewById<Button>(R.id.btn_cancel).setOnClickListener { dialog.dismiss() }

        dialogView.findViewById<Button>(R.id.btn_save).setOnClickListener {
            val name = etVaccineName.text.toString().trim()

            if (name.isEmpty() || vaccinationDateMillis == 0L || nextDueDateMillis == 0L) {
                Toast.makeText(this, "Please fill all required fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val vaccination = Vaccination(
                petId = petId,
                vaccineName = name,
                date = vaccinationDateMillis,
                nextDueDate = nextDueDateMillis,
                notes = etNotes.text.toString().trim()
            )

            viewModel.insertVaccination(vaccination)
            Toast.makeText(this, "Vaccination added", Toast.LENGTH_SHORT).show()
            dialog.dismiss()
        }

        dialog.show()
    }

    private fun showAddFeedingDialog() {
        val dialogView = layoutInflater.inflate(R.layout.dialog_add_feeding, null)
        val etFeedingTime = dialogView.findViewById<TextInputEditText>(R.id.et_feeding_time)
        val etFoodType = dialogView.findViewById<TextInputEditText>(R.id.et_food_type)
        val etQuantity = dialogView.findViewById<TextInputEditText>(R.id.et_quantity)

        var selectedTime = ""

        etFeedingTime.setOnClickListener {
            val calendar = Calendar.getInstance()
            TimePickerDialog(this, { _, hour, minute ->
                selectedTime = String.format("%02d:%02d", hour, minute)
                etFeedingTime.setText(selectedTime)
            }, calendar.get(Calendar.HOUR_OF_DAY), calendar.get(Calendar.MINUTE), true).show()
        }

        val dialog = AlertDialog.Builder(this).setView(dialogView).create()

        dialogView.findViewById<Button>(R.id.btn_cancel).setOnClickListener { dialog.dismiss() }

        dialogView.findViewById<Button>(R.id.btn_save).setOnClickListener {
            val foodType = etFoodType.text.toString().trim()
            val quantity = etQuantity.text.toString().trim()

            if (selectedTime.isEmpty() || foodType.isEmpty() || quantity.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val feeding = FeedingSchedule(
                petId = petId,
                feedingTime = selectedTime,
                foodType = foodType,
                quantity = quantity
            )

            viewModel.insertFeeding(feeding)
            Toast.makeText(this, "Feeding schedule added", Toast.LENGTH_SHORT).show()
            dialog.dismiss()
        }

        dialog.show()
    }

    private fun showAddWalkingDialog() {
        val dialogView = layoutInflater.inflate(R.layout.dialog_add_walking, null)
        val etWalkingTime = dialogView.findViewById<TextInputEditText>(R.id.et_walking_time)
        val etDuration = dialogView.findViewById<TextInputEditText>(R.id.et_duration)
        val chipGroup = dialogView.findViewById<ChipGroup>(R.id.chip_group_days)

        var selectedTime = ""

        etWalkingTime.setOnClickListener {
            val calendar = Calendar.getInstance()
            TimePickerDialog(this, { _, hour, minute ->
                selectedTime = String.format("%02d:%02d", hour, minute)
                etWalkingTime.setText(selectedTime)
            }, calendar.get(Calendar.HOUR_OF_DAY), calendar.get(Calendar.MINUTE), true).show()
        }

        val dialog = AlertDialog.Builder(this).setView(dialogView).create()

        dialogView.findViewById<Button>(R.id.btn_cancel).setOnClickListener { dialog.dismiss() }

        dialogView.findViewById<Button>(R.id.btn_save).setOnClickListener {
            val duration = etDuration.text.toString().trim()

            if (selectedTime.isEmpty() || duration.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val selectedDays = mutableListOf<String>()
            for (i in 0 until chipGroup.childCount) {
                val chip = chipGroup.getChildAt(i) as Chip
                if (chip.isChecked) {
                    selectedDays.add(chip.text.toString().substring(0, 3))
                }
            }

            if (selectedDays.isEmpty()) {
                Toast.makeText(this, "Please select at least one day", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val walking = WalkingSchedule(
                petId = petId,
                walkingTime = selectedTime,
                duration = duration.toIntOrNull() ?: 0,
                selectedDays = selectedDays.joinToString(",")
            )

            viewModel.insertWalking(walking)
            Toast.makeText(this, "Walking schedule added", Toast.LENGTH_SHORT).show()
            dialog.dismiss()
        }

        dialog.show()
    }
}