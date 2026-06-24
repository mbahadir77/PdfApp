package com.yildirimtehnologies.pdfapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
// DİKKAT: Kendi XML dosyanın adını doğru çekiyoruz!
import com.yildirimtehnologies.pdfapp.databinding.FragmentPdfEkleBinding

class AddPdfFragment : Fragment() {

    private var _binding: FragmentPdfEkleBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // Doğru tasarımı şişiriyoruz!
        _binding = FragmentPdfEkleBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        // PDF Yükleme kodları buraya gelecek
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}