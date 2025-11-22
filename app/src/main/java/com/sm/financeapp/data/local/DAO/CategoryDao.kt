package com.sm.financeapp.data.local.DAO

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.sm.financeapp.data.local.CategoryEntity

@Dao
interface CategoryDao {
    @Query("SELECT * FROM categorias")
    suspend fun getAll(): List<CategoryEntity>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(cat: CategoryEntity): Long
}