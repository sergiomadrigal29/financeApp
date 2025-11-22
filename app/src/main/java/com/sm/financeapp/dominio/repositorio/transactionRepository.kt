package com.sm.financeapp.dominio.repositorio

import com.sm.financeapp.dominio.model.Transaction

interface transactionRepository {
    suspend fun insertTransaction(tx: Transaction): Long
    suspend fun getTransactionsByPeriod(userId: Long, period: String): List<Transaction>
    suspend fun getTransactionById(id: Long): Transaction?
    suspend fun getTotalsByPeriod(userId: Long, period: String): Pair<Double, Double> // ingresos, egresos
}