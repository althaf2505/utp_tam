package com.example.utp_tam.model
import androidx.annotation.DrawableRes

data class Tugas(
    val nama: String,
    val deskripsi: String,
    @DrawableRes val imageRes: Int
)
