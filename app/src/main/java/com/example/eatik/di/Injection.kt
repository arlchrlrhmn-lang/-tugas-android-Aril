package com.example.eatik.di

import android.content.Context
import com.example.eatik.data.local.AppDatabase
import com.example.eatik.data.remote.RetrofitClient
import com.example.eatik.data.repository.MenuRepository

object Injection {
    fun provideRepository(context: Context): MenuRepository {
        val database = AppDatabase.getDatabase(context)
        val apiService = RetrofitClient.api
        return MenuRepository(apiService, database.menuDao())
    }
}
