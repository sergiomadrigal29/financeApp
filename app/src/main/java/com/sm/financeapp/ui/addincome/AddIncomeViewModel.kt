package com.sm.financeapp.ui.addincome

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sm.financeapp.data.repositorio.RoomCategoryRepository
import com.sm.financeapp.data.repositorio.RoomTransactionRepository
import com.sm.financeapp.dominio.model.Category
import com.sm.financeapp.dominio.model.CategoryType
import com.sm.financeapp.dominio.model.Transaction
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.*

class AddIncomeViewModel(
    private val transactionRepo: RoomTransactionRepository,
    private val categoryRepo: RoomCategoryRepository,
    private val userId: Long = 1L
) : ViewModel() {

    private val _category = MutableStateFlow("Salario")
    val category: StateFlow<String> = _category

    // Icono simple representado como texto (puede ser un emoji o nombre simbólico)
    private val _categoryIcon = MutableStateFlow("💼")
    val categoryIcon: StateFlow<String> = _categoryIcon

    private val _amount = MutableStateFlow("")
    val amount: StateFlow<String> = _amount

    private val _date = MutableStateFlow(getCurrentDate())
    val date: StateFlow<String> = _date

    private val _description = MutableStateFlow("")
    val description: StateFlow<String> = _description

    private val _isRecurring = MutableStateFlow(false)
    val isRecurring: StateFlow<Boolean> = _isRecurring

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow("")
    val error: StateFlow<String> = _error

    private fun getCurrentDate(): String {
        val formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy")
        return LocalDate.now().format(formatter)
    }

    fun onCategoryChanged(value: String) {
        _category.value = value
        _error.value = ""
    }

    fun onCategoryIconChanged(value: String) {
        _categoryIcon.value = value
        _error.value = ""
    }

    fun onAmountChanged(value: String) {
        _amount.value = value
        _error.value = ""
    }

    fun onDateChanged(value: String) {
        _date.value = value
        _error.value = ""
    }

    fun onDescriptionChanged(value: String) {
        _description.value = value
        _error.value = ""
    }

    fun onRecurringChanged(value: Boolean) {
        _isRecurring.value = value
    }

    fun onSave(callback: (Boolean) -> Unit) {
        val amountValue = try {
            _amount.value.toDouble()
        } catch (e: Exception) {
            _error.value = "Ingresa un monto válido"
            callback(false)
            return
        }

        if (amountValue <= 0) {
            _error.value = "El monto debe ser mayor a cero"
            callback(false)
            return
        }

        if (_description.value.isBlank()) {
            _error.value = "Ingresa una descripción"
            callback(false)
            return
        }

        _isLoading.value = true
        _error.value = ""

        viewModelScope.launch {
            try {
                val dateValue = try {
                    val formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy")
                    LocalDate.parse(_date.value, formatter)
                } catch (e: Exception) {
                    LocalDate.now()
                }

                val period = dateValue.format(DateTimeFormatter.ofPattern("yyyy-MM"))

                // Buscar o crear la categoría seleccionada para evitar errores de FOREIGN KEY
                val categoryType = CategoryType.INGRESO
                val existingCategories = categoryRepo.getAllCategories(userId)
                val existing = existingCategories.firstOrNull {
                    it.nombre == _category.value && it.tipo == categoryType
                }

                val categoryId = existing?.idCategory ?: run {
                    val newCategory = Category(
                        idCategory = 0,
                        nombre = _category.value,
                        tipo = categoryType,
                        icono = _categoryIcon.value
                    )
                    categoryRepo.createCategory(newCategory)
                }

                val transaction = Transaction(
                    idTransaction = 0,
                    userId = userId,
                    categoryId = categoryId,
                    amount = amountValue,
                    date = dateValue,
                    description = _description.value,
                    recurring = _isRecurring.value,
                    period = period
                )

                val id = transactionRepo.insertTransaction(transaction)
                _isLoading.value = false

                if (id > 0) {
                    callback(true)
                } else {
                    _error.value = "Error al guardar el ingreso"
                    callback(false)
                }
            } catch (e: Exception) {
                _isLoading.value = false
                _error.value = "Error: ${e.message}"
                callback(false)
            }
        }
    }
}

