package com.sm.financeapp.dominio.model

data class Category(
    val idCategory: Long,
    val nombre: String,
    val tipo: CategoryType,
    val icono: String
)

