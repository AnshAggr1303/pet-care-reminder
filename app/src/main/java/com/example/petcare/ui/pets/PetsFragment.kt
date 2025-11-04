package com.example.petcare.ui.pets

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.example.petcare.R

class PetsFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var emptyLayout: LinearLayout
    private lateinit var fabAddPet: FloatingActionButton
    private lateinit var petAdapter: PetAdapter
    private lateinit var viewModel: PetsViewModel

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_pets, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        recyclerView = view.findViewById(R.id.recycler_pets)
        emptyLayout = view.findViewById(R.id.layout_empty)
        fabAddPet = view.findViewById(R.id.fab_add_pet)

        setupRecyclerView()
        setupViewModel()

        fabAddPet.setOnClickListener {
            startActivity(Intent(requireContext(), AddPetActivity::class.java))
        }
    }

    private fun setupRecyclerView() {
        petAdapter = PetAdapter { pet ->
            // Open pet details
            val intent = Intent(requireContext(), PetDetailsActivity::class.java)
            intent.putExtra("PET_ID", pet.id)
            startActivity(intent)
        }
        recyclerView.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = petAdapter
        }
    }

    private fun setupViewModel() {
        viewModel = ViewModelProvider(this)[PetsViewModel::class.java]

        viewModel.allPets.observe(viewLifecycleOwner) { pets ->
            if (pets.isEmpty()) {
                recyclerView.visibility = View.GONE
                emptyLayout.visibility = View.VISIBLE
            } else {
                recyclerView.visibility = View.VISIBLE
                emptyLayout.visibility = View.GONE
                petAdapter.submitList(pets)
            }
        }
    }
}