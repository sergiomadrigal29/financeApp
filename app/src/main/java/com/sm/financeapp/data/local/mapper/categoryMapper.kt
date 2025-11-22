package com.sm.financeapp.data.local.mapper

import com.sm.financeapp.data.local.CategoryEntity
import com.sm.financeapp.dominio.model.Category
import com.sm.financeapp.dominio.model.CategoryType

fun CategoryEntity.toDomain() = Category(
    idCategory = idCategory,
    nombre = nombre,
    tipo = if (tipo=="INGRESO") CategoryType.INGRESO else CategoryType.EGRESO,
    icono = icono.toString()
)