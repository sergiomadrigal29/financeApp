package com.sm.financeapp.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "categorias")
data class CategoryEntity(
    @PrimaryKey(autoGenerate = true) val idCategory: Long = 0,
    val nombre: String,
    val tipo: String, // "INGRESO" o "EGRESO"
    val icono: String? = null
)
