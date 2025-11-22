package com.sm.financeapp.data.local.DAO

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.sm.financeapp.data.local.TransaccionesEntity

@Dao
interface TransaccionDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(tx: TransaccionesEntity): Long

    @Query("SELECT * FROM transacciones WHERE user_id = :userId AND period = :periodo ORDER BY date DESC")
    suspend fun getByPeriod(userId: Long, periodo: String): List<TransaccionesEntity>

    @Query("SELECT * FROM transacciones WHERE idTransaction = :id LIMIT 1")
    suspend fun getById(id: Long): TransaccionesEntity?
    @Query("""
      SELECT 
        SUM(CASE WHEN c.tipo = 'INGRESO' THEN t.amount ELSE 0 END) as INGRESO,
        SUM(CASE WHEN c.tipo = 'EGRESO' THEN t.amount ELSE 0 END) as EGRESO
      FROM transacciones t
      LEFT JOIN categorias c ON c.idCategory = t.category_id
      WHERE t.user_id = :userId AND t.period = :periodo
    """)
    suspend fun getTotalsByPeriod(userId: Long, periodo: String): Totals?

    data class Totals(val INGRESO: Double?, val EGRESO: Double?)
}