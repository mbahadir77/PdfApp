package com.yildirimtehnologies.pdfapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.yildirimtehnologies.pdfapp.databinding.FragmentProfileBinding

class ProfileFragment : Fragment() {

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // Zırhın ekranla buluştuğu an
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // İleride çıkış yapma veya ayarlara gitme kodlarını buraya yazacağız.
        binding.btnLogout.setOnClickListener {
            // Şimdilik sadece tıklama dinleyicisi ekledik, Firebase bağlayınca burası ateşlenecek!
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null // Hafıza sızıntısını önlemek için Kule'nin temizlik protokolü
    }
}