package com.mojalu75.approomcotxesitractors.llistatCotxes

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.mojalu75.approomcotxesitractors.R
import com.mojalu75.approomcotxesitractors.databinding.FragmentLlistatCotxesBinding

class LlistatCotxesFragment : Fragment() {

    private lateinit var binding: FragmentLlistatCotxesBinding

    private lateinit var llistarViewModel: llistarCotxesViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = DataBindingUtil.inflate(
            inflater,
            R.layout.fragment_llistat_cotxes, container, false
        )

        llistarViewModel = ViewModelProvider(this).get(llistarCotxesViewModel::class.java)
        llistarViewModel.llistar_cotxes(requireContext())
        llistarViewModel.llistar_tractors(requireContext())
        binding.recyclerViewCotxes.layoutManager = LinearLayoutManager(requireContext())

        llistarViewModel.llistat_cotxes?.observe(viewLifecycleOwner, Observer { cotxesLlistat ->
            if (!binding.radioButtonTractors.isChecked) {
                binding.recyclerViewCotxes.adapter = CotxesAdapter(cotxesLlistat)
            }
        })

        llistarViewModel.llistat_tractors?.observe(viewLifecycleOwner, Observer { tractorsLlistat ->
            if (binding.radioButtonTractors.isChecked) {
                binding.recyclerViewCotxes.adapter = TractorsAdapter(tractorsLlistat)
            }
        })

        binding.radioGroupLlistat.setOnCheckedChangeListener { _, _ ->
            canviarLlistat()
        }

        binding.buttonTornar.setOnClickListener {
            findNavController().navigate(R.id.action_llistatCotxesFragment_to_afegirCotxeFragment)
        }
        return binding.root
    }

    private fun canviarLlistat() {
        if (binding.radioButtonTractors.isChecked) {
            llistarViewModel.llistat_tractors?.value?.let {
                binding.recyclerViewCotxes.adapter = TractorsAdapter(it)
            }
        } else {
            llistarViewModel.llistat_cotxes?.value?.let {
                binding.recyclerViewCotxes.adapter = CotxesAdapter(it)
            }
        }
    }
}
