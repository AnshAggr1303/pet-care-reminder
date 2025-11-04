package com.example.petcare.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.petcare.R
import com.example.petcare.ui.pets.FeedingAdapter
import com.example.petcare.ui.pets.PetsViewModel
import com.example.petcare.ui.pets.VaccinationAdapter
import com.example.petcare.ui.pets.WalkingAdapter

class HomeFragment : Fragment() {

    private lateinit var viewModel: PetsViewModel
    private lateinit var feedingAdapter: FeedingAdapter
    private lateinit var walkingAdapter: WalkingAdapter
    private lateinit var vaccinationAdapter: VaccinationAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_home, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerViews(view)
        setupViewModel()
    }

    private fun setupRecyclerViews(view: View) {
        // Feeding RecyclerView
        feedingAdapter = FeedingAdapter()
        view.findViewById<RecyclerView>(R.id.recycler_feeding_today).apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = feedingAdapter
        }

        // Walking RecyclerView
        walkingAdapter = WalkingAdapter()
        view.findViewById<RecyclerView>(R.id.recycler_walking_today).apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = walkingAdapter
        }

        // Vaccinations RecyclerView
        vaccinationAdapter = VaccinationAdapter()
        view.findViewById<RecyclerView>(R.id.recycler_vaccinations_upcoming).apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = vaccinationAdapter
        }
    }

    private fun setupViewModel() {
        viewModel = ViewModelProvider(this)[PetsViewModel::class.java]

        // Observe all feeding schedules
        viewModel.getAllRecurringFeedings().observe(viewLifecycleOwner) { feedings ->
            feedingAdapter.submitList(feedings)
        }

        // Observe all walking schedules
        viewModel.getAllRecurringWalkings().observe(viewLifecycleOwner) { walkings ->
            walkingAdapter.submitList(walkings)
        }

        // Observe pending vaccinations
        viewModel.getAllPendingVaccinations().observe(viewLifecycleOwner) { vaccinations ->
            vaccinationAdapter.submitList(vaccinations)
        }
    }
}