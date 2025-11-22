package com.sm.financeapp.dominio.model
import java.time.LocalDate


data class Transaction(
    val idTransaction: Long,
    val userId: Long,
    val categoryId: Long,
    val amount: Double,
    val date: LocalDate,
    val description: String?,
    val recurring: Boolean,
    val period: String // "YYYY-MM"
)
