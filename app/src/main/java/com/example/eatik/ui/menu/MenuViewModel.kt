package com.example.eatik.ui.menu

import androidx.lifecycle.*
import com.example.eatik.data.local.MenuEntity
import com.example.eatik.data.model.MenuResponse
import com.example.eatik.data.repository.MenuRepository
import com.example.eatik.utils.SingleEventLiveData
import kotlinx.coroutines.launch
import okhttp3.MultipartBody

class MenuViewModel(private val repository: MenuRepository) : ViewModel() {

    // Mengambil data dari Room (Offline Support)
    val menuList: LiveData<List<MenuEntity>> = repository.allMenu.asLiveData()

    private val _createMenuResult = SingleEventLiveData<MenuResponse?>()
    val createMenuResult: LiveData<MenuResponse?> = _createMenuResult

    private val _deleteMenuResult = SingleEventLiveData<Boolean>()
    val deleteMenuResult: LiveData<Boolean?> = _deleteMenuResult

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    fun fetchAllMenu() {
        viewModelScope.launch {
            _isLoading.value = true
            repository.refreshMenu() // Mengambil dari API dan menyimpan ke Room
            _isLoading.value = false
        }
    }

    fun addMenu(
        nama: MultipartBody.Part,
        harga: MultipartBody.Part,
        deskripsi: MultipartBody.Part,
        kategori: MultipartBody.Part,
        status: MultipartBody.Part,
        foto: MultipartBody.Part
    ) {
        viewModelScope.launch {
            try {
                val response = repository.createMenu(nama, harga, deskripsi, kategori, status, foto)
                if (response.isSuccessful) {
                    _createMenuResult.value = response.body()
                    repository.refreshMenu() // Refresh local data
                } else {
                    _createMenuResult.value = null
                }
            } catch (e: Exception) {
                _createMenuResult.value = null
            }
        }
    }

    fun removeMenu(id: Int) {
        viewModelScope.launch {
            val response = repository.deleteMenu(id)
            if (response.isSuccessful) {
                _deleteMenuResult.value = true
                repository.refreshMenu() // Refresh local data
            } else {
                _deleteMenuResult.value = false
            }
        }
    }
}
