package com.sm.financeapp.ui.income

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sm.financeapp.data.repositorio.RoomTransactionRepository
import com.sm.financeapp.data.repositorio.RoomCategoryRepository
import com.sm.financeapp.dominio.model.CategoryType
import com.sm.financeapp.dominio.model.Transaction
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.*

class IncomeViewModel(
    private val transactionRepo: RoomTransactionRepository,
    private val categoryRepo: RoomCategoryRepository,
    private val userId: Long = 1L
) : ViewModel() {

    private val _transactions = MutableStateFlow<List<IncomeTransaction>>(emptyList())
    val transactions: StateFlow<List<IncomeTransaction>> = _transactions

    init {
        loadTransactions()
    }

    private fun loadTransactions() {
        viewModelScope.launch {
            try {
                val period = getCurrentPeriod()
                val allTransactions = transactionRepo.getTransactionsByPeriod(userId, period)
                // Cargar categorías y filtrar por tipo INGRESO
                val categories = categoryRepo.getAllCategories(userId).associateBy { it.idCategory }
                val incomeTransactions = allTransactions
                    .filter { categories[it.categoryId]?.tipo == CategoryType.INGRESO }
                    .map { it.toIncomeTransaction(categories) }
                _transactions.value = incomeTransactions
            } catch (e: Exception) {
                // Manejar error
            }
        }
    }

    private fun getCurrentPeriod(): String {
        val formatter = DateTimeFormatter.ofPattern("yyyy-MM")
        return LocalDate.now().format(formatter)
    }

    private fun Transaction.toIncomeTransaction(categories: Map<Long, com.sm.financeapp.dominio.model.Category>): IncomeTransaction {
        val formatter = DateTimeFormatter.ofPattern("dd 'de' MMMM, yyyy", Locale("es", "ES"))
        val formattedDate = date.format(formatter)
        val category = categories[categoryId]

        // Mapear categorías a iconos (simplificado)
        val icon: ImageVector = when (categoryId) {
            1L -> Icons.Default.AccountBalanceWallet
            2L -> Icons.Default.ShoppingCart
            3L -> Icons.Default.AccountBalanceWallet
            4L -> Icons.Default.Description
            else -> Icons.Default.AccountBalanceWallet
        }

        return IncomeTransaction(
            id = idTransaction,
            category = category?.nombre ?: "Ingreso",
            description = description ?: "Sin descripción",
            date = formattedDate,
            amount = amount,
            icon = icon
        )
    }
}

