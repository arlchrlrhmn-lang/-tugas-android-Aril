package com.example.eatik.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "menu")
data class MenuEntity(
    @PrimaryKey
    val id: Int,
    val nama: String?,
    val deskripsi: String?,
    val harga: Double?,
    val foto: String?,
    val status: String?,
    val kategori: String?
)
