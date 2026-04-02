package com.example.eatik.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.eatik.databinding.FragmentMenuListBinding
import com.example.eatik.ui.ViewModelFactory
import com.example.eatik.ui.menu.MenuViewModel
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class MenuListFragment : Fragment() {
    private var _binding: FragmentMenuListBinding? = null
    private val binding get() = _binding!!

    private val viewModel: MenuViewModel by activityViewModels {
        ViewModelFactory.getInstance(requireContext())
    }
    private lateinit var adapter: MenuAdapter

    companion object {
        private const val ARG_STATUS = "STATUS"
        private const val NAV_ARG_CATEGORY = "CATEGORY"

        fun newInstance(status: String): MenuListFragment {
            val fragment = MenuListFragment()
            val bundle = Bundle()
            bundle.putString(ARG_STATUS, status)
            fragment.arguments = bundle
            return fragment
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMenuListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = MenuAdapter { menu ->
            showDeleteConfirmationDialog(menu.id, menu.nama ?: "Menu ini")
        }

        binding.rvMenu.layoutManager = LinearLayoutManager(requireContext())
        binding.rvMenu.adapter = adapter

        val statusFilter = arguments?.getString(ARG_STATUS)
        val categoryFilter = arguments?.getString(NAV_ARG_CATEGORY)

        // Observer untuk daftar menu
        viewModel.menuList.observe(viewLifecycleOwner) { list ->
            var filtered = list

            // Filter Kategori (MAKANAN/MINUMAN)
            if (categoryFilter != null) {
                filtered = filtered.filter { 
                    it.kategori?.trim()?.equals(categoryFilter, ignoreCase = true) == true
                }
            }

            // Filter Status (TERSEDIA/HABIS)
            if (statusFilter != null) {
                filtered = filtered.filter { 
                    it.status?.trim()?.equals(statusFilter, ignoreCase = true) == true
                }
            }

            adapter.submitList(filtered)
            binding.layoutEmpty.visibility = if (filtered.isEmpty()) View.VISIBLE else View.GONE
        }

        // Observer untuk hasil hapus menu
        viewModel.deleteMenuResult.observe(viewLifecycleOwner) { success ->
            if (success == true) {
                Toast.makeText(requireContext(), "Menu berhasil dihapus", Toast.LENGTH_SHORT).show()
            } else if (success == false) {
                Toast.makeText(requireContext(), "Gagal menghapus menu", Toast.LENGTH_SHORT).show()
            }
        }

        viewModel.fetchAllMenu()
    }

    private fun showDeleteConfirmationDialog(id: Int, name: String) {
        MaterialAlertDialogBuilder(requireContext())
            .setTitle("Hapus Menu")
            .setMessage("Apakah Anda yakin ingin menghapus '$name'?")
            .setNegativeButton("Batal") { dialog, _ ->
                dialog.dismiss()
            }
            .setPositiveButton("Hapus") { _, _ ->
                viewModel.removeMenu(id)
            }
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
