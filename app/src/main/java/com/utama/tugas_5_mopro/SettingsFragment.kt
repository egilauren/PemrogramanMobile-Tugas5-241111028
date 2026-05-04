package com.utama.tugas_5_mopro

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.utama.tugas_5_mopro.databinding.FragmentSettingsBinding

class SettingsFragment : Fragment() {

    private var _binding: FragmentSettingsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSettingsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnLanguage.setOnClickListener {
            // Handle language change
        }

        binding.btnChangePassword.setOnClickListener {
            // Handle change password
        }

        binding.btnCache.setOnClickListener {
            // Handle clear cache
        }

        binding.switchBiometric.setOnCheckedChangeListener { _, _ ->
            // Handle biometric toggle
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}