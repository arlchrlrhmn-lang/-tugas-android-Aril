package com.example.eatik.data.repository

import com.example.eatik.data.local.MenuDao
import com.example.eatik.data.local.MenuEntity
import com.example.eatik.data.model.MenuResponse
import com.example.eatik.data.remote.ApiService
import kotlinx.coroutines.flow.Flow
import okhttp3.MultipartBody

class MenuRepository(
    private val apiService: ApiService,
    private val menuDao: MenuDao
) {

    val allMenu: Flow<List<MenuEntity>> = menuDao.getAllMenu()

    suspend fun refreshMenu() {
        try {
            val response = apiService.getAllMenu()
            if (response.isSuccessful) {
                val menuList = response.body()
                if (menuList != null) {
                    val entities = menuList.map { 
                        MenuEntity(
                            id = it.id ?: 0,
                            nama = it.nama,
                            deskripsi = it.deskripsi,
                            harga = it.harga,
                            foto = it.foto,
                            status = it.status,
                            kategori = it.kategori
                        )
                    }
                    menuDao.deleteAll()
                    menuDao.insertAll(entities)
                }
            }
        } catch (e: Exception) {
            // Handle error (e.g., logging)
        }
    }

    suspend fun createMenu(
        nama: MultipartBody.Part,
        harga: MultipartBody.Part,
        deskripsi: MultipartBody.Part,
        kategori: MultipartBody.Part,
        status: MultipartBody.Part,
        foto: MultipartBody.Part
    ): retrofit2.Response<MenuResponse> {
        return apiService.createMenu(nama, harga, deskripsi, kategori, status, foto)
    }

    suspend fun deleteMenu(id: Int): retrofit2.Response<Unit> {
        val response = apiService.deleteMenu(id)
        if (response.isSuccessful) {
            // Optionally delete from local if successful
            // Or just refresh
        }
        return response
    }
}
