package com.sm.financeapp.ui.expense

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.Color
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

class ExpenseViewModel(
    private val transactionRepo: RoomTransactionRepository,
    private val categoryRepo: RoomCategoryRepository,
    private val userId: Long = 1L
) : ViewModel() {

    private val _transactions = MutableStateFlow<List<ExpenseTransaction>>(emptyList())
    val transactions: StateFlow<List<ExpenseTransaction>> = _transactions

    private val _totalExpense = MutableStateFlow(0.0)
    val totalExpense: StateFlow<Double> = _totalExpense

    init {
        loadTransactions()
    }

    private fun loadTransactions() {
        viewModelScope.launch {
            try {
                val period = getCurrentPeriod()
                val allTransactions = transactionRepo.getTransactionsByPeriod(userId, period)
                val categories = categoryRepo.getAllCategories(userId).associateBy { it.idCategory }
                val expenseTransactions = allTransactions
                    .filter { categories[it.categoryId]?.tipo == CategoryType.EGRESO }
                    .map { it.toExpenseTransaction(categories) }
                _transactions.value = expenseTransactions
                _totalExpense.value = expenseTransactions.sumOf { it.amount }
            } catch (e: Exception) {
                // Manejar error
            }
        }
    }

    private fun getCurrentPeriod(): String {
        val formatter = DateTimeFormatter.ofPattern("yyyy-MM")
        return LocalDate.now().format(formatter)
    }

    private fun Transaction.toExpenseTransaction(categories: Map<Long, com.sm.financeapp.dominio.model.Category>): ExpenseTransaction {
        val formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy", Locale("es", "ES"))
        val formattedDate = date.format(formatter)
        val category = categories[categoryId]

        // Mapear categorías a iconos y colores (simplificado)
        val pair: Pair<ImageVector, Color> = when (categoryId) {
            1L -> Pair(Icons.Filled.Home, Color(0xFF60A5FA))
            2L -> Pair(Icons.Filled.FlashOn, Color(0xFFFFD700))
            3L -> Pair(Icons.Filled.Computer, Color(0xFF3B82F6))
            4L -> Pair(Icons.Filled.DirectionsCar, Color(0xFFA855F7))
            5L -> Pair(Icons.Filled.Fastfood, Color(0xFFFF6B35))
            6L -> Pair(Icons.Filled.ShoppingCart, Color(0xFFFF69B4))
            else -> Pair(Icons.Filled.ShoppingCart, Color(0xFF9AA3AE))
        }
        val icon = pair.first
        val color = pair.second

        return ExpenseTransaction(
            id = idTransaction,
            category = category?.nombre ?: "Egreso",
            description = description ?: "Sin descripción",
            date = formattedDate,
            amount = amount, // asumir montos positivos en BD
            icon = icon,
            iconColor = color
        )
    }
}

