package com.example.eatik.ui.addmenu

import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.example.eatik.databinding.FragmentAddMenuBinding
import com.example.eatik.ui.ViewModelFactory
import com.example.eatik.ui.menu.MenuViewModel
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.File
import java.io.FileOutputStream

class AddMenuFragment : Fragment() {

    private var _binding: FragmentAddMenuBinding? = null
    private val binding get() = _binding!!

    private val viewModel: MenuViewModel by activityViewModels {
        ViewModelFactory.getInstance(requireContext())
    }
    private var imageUri: Uri? = null

    private val selectImage = registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        uri?.let {
            imageUri = it
            binding.ivMenu.setImageURI(it)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAddMenuBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnSelectImage.setOnClickListener {
            selectImage.launch("image/*")
        }

        binding.btnSave.setOnClickListener {
            saveMenu()
        }

        viewModel.createMenuResult.observe(viewLifecycleOwner) { menu ->
            if (menu != null) {
                Toast.makeText(requireContext(), "Menu ${menu.nama} berhasil ditambahkan", Toast.LENGTH_SHORT).show()
                requireActivity().onBackPressedDispatcher.onBackPressed()
            }
        }
    }

    private fun saveMenu() {
        val nama = binding.etNama.text.toString().trim()
        val hargaStr = binding.etHarga.text.toString().trim()
        val deskripsi = binding.etDeskripsi.text.toString().trim()
        val statusInput = binding.etStatus.text.toString().trim()
        val kategoriInput = binding.etKategori.text.toString().trim()

        if (nama.isEmpty() || hargaStr.isEmpty() || kategoriInput.isEmpty() || deskripsi.isEmpty() || statusInput.isEmpty()) {
            Toast.makeText(requireContext(), "Semua field harus diisi", Toast.LENGTH_SHORT).show()
            return
        }

        try {
            val status = statusInput.uppercase()
            val kategori = kategoriInput.uppercase()

            val namaPart = MultipartBody.Part.createFormData("nama", nama)
            val hargaPart = MultipartBody.Part.createFormData("harga", hargaStr)
            val deskripsiPart = MultipartBody.Part.createFormData("deskripsi", deskripsi)
            val kategoriPart = MultipartBody.Part.createFormData("kategori", kategori)
            val statusPart = MultipartBody.Part.createFormData("status", status)

            val fotoPart: MultipartBody.Part = if (imageUri != null) {
                val file = uriToFile(imageUri!!)
                val requestImageFile = file.asRequestBody("image/*".toMediaTypeOrNull())
                MultipartBody.Part.createFormData("foto", file.name, requestImageFile)
            } else {
                val emptyRequestBody = "".toRequestBody("image/*".toMediaTypeOrNull())
                MultipartBody.Part.createFormData("foto", "empty.jpg", emptyRequestBody)
            }

            Log.d("AddMenuFragment", "Mengirim data ke server...")
            viewModel.addMenu(namaPart, hargaPart, deskripsiPart, kategoriPart, statusPart, fotoPart)
            
        } catch (e: Exception) {
            Log.e("AddMenuFragment", "Error proses data: ${e.message}")
            Toast.makeText(requireContext(), "Gagal memproses data", Toast.LENGTH_SHORT).show()
        }
    }

    private fun uriToFile(uri: Uri): File {
        val contentResolver = requireContext().contentResolver
        val myFile = File.createTempFile("temp_image", ".jpg", requireContext().cacheDir)
        contentResolver.openInputStream(uri)?.use { input ->
            FileOutputStream(myFile).use { output ->
                input.copyTo(output)
            }
        }
        return myFile
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
