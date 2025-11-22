package com.sm.financeapp.data.local.mapper

import com.sm.financeapp.data.local.TransaccionesEntity
import com.sm.financeapp.dominio.model.Transaction
import java.time.LocalDate
import java.time.format.DateTimeFormatter

private val DATE_FORMAT = DateTimeFormatter.ISO_LOCAL_DATE

fun TransaccionesEntity.toDomain(): Transaction = Transaction(
    idTransaction = idTransaction,
    userId = userId,
    categoryId = categoryId,
    amount =amount,
    date = date,
    description = description,
    recurring = recurring,
    period = period
)
