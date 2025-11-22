package com.sm.financeapp.dominio.repositorio
import com.sm.financeapp.dominio.model.Category

interface categoryRepository {
    suspend fun getAllCategories(UserId: Long? = null): List<Category>
    suspend fun createCategory(category: Category): Long
}