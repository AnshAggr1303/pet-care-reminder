package com.example.petcare.ui.reminders

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.petcare.R
import com.example.petcare.ui.pets.PetsViewModel
import com.example.petcare.ui.pets.VaccinationAdapter

class RemindersFragment : Fragment() {

    private lateinit var viewModel: PetsViewModel
    private lateinit var vaccinationAdapter: VaccinationAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_reminders, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView(view)
        setupViewModel()
    }

    private fun setupRecyclerView(view: View) {
        vaccinationAdapter = VaccinationAdapter()
        view.findViewById<RecyclerView>(R.id.recycler_reminders).apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = vaccinationAdapter
        }
    }

    private fun setupViewModel() {
        viewModel = ViewModelProvider(this)[PetsViewModel::class.java]

        // Observe all pending vaccinations
        viewModel.getAllPendingVaccinations().observe(viewLifecycleOwner) { vaccinations ->
            vaccinationAdapter.submitList(vaccinations)
        }
    }
}