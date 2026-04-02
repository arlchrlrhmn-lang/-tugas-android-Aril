package com.example.eatik.data.model

import com.google.gson.annotations.SerializedName

data class MenuResponse(
    @SerializedName("id")
    val id: Int? = null,
    
    @SerializedName("nama")
    val nama: String? = null,
    
    @SerializedName("deskripsi")
    val deskripsi: String? = null,
    
    @SerializedName("harga")
    val harga: Double? = null,
    
    @SerializedName("foto")
    val foto: String? = null,

    @SerializedName("status")
    val status: String? = null,

    @SerializedName("kategori")
    val kategori: String? = null
)