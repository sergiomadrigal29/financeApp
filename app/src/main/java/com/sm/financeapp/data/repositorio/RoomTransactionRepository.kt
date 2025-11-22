package com.sm.financeapp.data.repositorio

import com.sm.financeapp.data.local.DAO.TransaccionDao
import com.sm.financeapp.data.local.TransaccionesEntity
import com.sm.financeapp.data.local.mapper.toDomain
import com.sm.financeapp.dominio.model.Transaction
import com.sm.financeapp.dominio.repositorio.transactionRepository


class RoomTransactionRepository(private val txDao: TransaccionDao) : transactionRepository {

    override suspend fun insertTransaction(tx: Transaction): Long {
        val entity = TransaccionesEntity(
            userId = tx.userId,
            categoryId = tx.categoryId,
            amount = tx.amount,
            date = tx.date,
            description = tx.description,
            recurring = tx.recurring,
            period = tx.period
        )
        return txDao.insert(entity)
    }

    override suspend fun getTransactionsByPeriod(userId: Long, period: String): List<Transaction> =
        txDao.getByPeriod(userId, period).map { it.toDomain() }

    override suspend fun getTransactionById(id: Long): Transaction? =
        txDao.getById(id)?.toDomain()

    override suspend fun getTotalsByPeriod(userId: Long, period: String): Pair<Double, Double> {
        val totals = txDao.getTotalsByPeriod(userId, period)
        return Pair(totals?.INGRESO ?: 0.0, totals?.EGRESO ?: 0.0)
    }
}