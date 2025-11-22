package com.sm.financeapp.ui.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sm.financeapp.data.repositorio.RoomTransactionRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.*

class DashboardViewModel(
    private val transactionRepo: RoomTransactionRepository,
    private val userId: Long = 1L, // Se recibe desde la navegación
    initialUserName: String = "Usuario"
) : ViewModel() {

    private val _balance = MutableStateFlow(0.0)
    val balance: StateFlow<Double> = _balance

    private val _income = MutableStateFlow(0.0)
    val income: StateFlow<Double> = _income

    private val _expense = MutableStateFlow(0.0)
    val expense: StateFlow<Double> = _expense

    private val _selectedMonth = MutableStateFlow(getCurrentMonth())
    val selectedMonth: StateFlow<String> = _selectedMonth

    private val _userName = MutableStateFlow(initialUserName)
    val userName: StateFlow<String> = _userName

    init {
        loadDashboardData()
    }

    private fun getCurrentMonth(): String {
        val formatter = DateTimeFormatter.ofPattern("MMMM yyyy", Locale("es", "ES"))
        return LocalDate.now().format(formatter).replaceFirstChar { 
            if (it.isLowerCase()) it.titlecase(Locale.getDefault()) else it.toString() 
        }
    }

    private fun getCurrentPeriod(): String {
        val formatter = DateTimeFormatter.ofPattern("yyyy-MM")
        return LocalDate.now().format(formatter)
    }

    fun loadDashboardData() {
        viewModelScope.launch {
            try {
                val period = getCurrentPeriod()
                val (incomeTotal, expenseTotal) = transactionRepo.getTotalsByPeriod(userId, period)
                _income.value = incomeTotal
                _expense.value = expenseTotal
                _balance.value = incomeTotal - expenseTotal
            } catch (e: Exception) {
                // Manejar error
            }
        }
    }

    fun setSelectedMonth(month: String) {
        _selectedMonth.value = month
        loadDashboardData()
    }
}

