package com.sm.financeapp.data.repositorio

import com.sm.financeapp.data.local.DAO.CategoryDao
import com.sm.financeapp.data.local.CategoryEntity
import com.sm.financeapp.data.local.mapper.toDomain
import com.sm.financeapp.dominio.model.Category
import com.sm.financeapp.dominio.model.CategoryType
import com.sm.financeapp.dominio.repositorio.categoryRepository

class RoomCategoryRepository(private val dao: CategoryDao) : categoryRepository {
    override suspend fun getAllCategories(UserId: Long?): List<Category> =
        dao.getAll().map { it.toDomain() }

    override suspend fun createCategory(category: Category): Long {
        val entity = CategoryEntity(
            idCategory = category.idCategory,
            nombre = category.nombre,
            tipo = if (category.tipo == CategoryType.INGRESO) "INGRESO" else "EGRESO",
            icono = category.icono
        )
        return dao.insert(entity)
    }
}

