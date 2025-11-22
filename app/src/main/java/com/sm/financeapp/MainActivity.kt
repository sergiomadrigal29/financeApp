package com.sm.financeapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.room.Room
import com.sm.financeapp.data.local.DataBase.Databases
import com.sm.financeapp.data.repositorio.RoomCategoryRepository
import com.sm.financeapp.data.repositorio.RoomTransactionRepository
import com.sm.financeapp.data.repositorio.RoomUserRepository
import com.sm.financeapp.dominio.model.User
import com.sm.financeapp.ui.addexpense.AddExpenseScreen
import com.sm.financeapp.ui.addexpense.AddExpenseViewModel
import com.sm.financeapp.ui.addincome.AddIncomeScreen
import com.sm.financeapp.ui.addincome.AddIncomeViewModel
import com.sm.financeapp.ui.dashboard.DashboardScreen
import com.sm.financeapp.ui.dashboard.DashboardViewModel
import com.sm.financeapp.ui.expense.ExpenseScreen
import com.sm.financeapp.ui.expense.ExpenseViewModel
import com.sm.financeapp.ui.income.IncomeScreen
import com.sm.financeapp.ui.income.IncomeViewModel
import com.sm.financeapp.ui.login.LoginScreen
import com.sm.financeapp.ui.login.LoginViewModel
import com.sm.financeapp.ui.register.RegisterScreen
import com.sm.financeapp.ui.register.RegisterViewModel
import com.sm.financeapp.ui.settings.SettingsScreen
import com.sm.financeapp.ui.theme.FinanceAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        // Inicializar la base de datos Room
        val database = Room.databaseBuilder(
            applicationContext,
            Databases::class.java,
            "finance_app_database"
        ).build()
        
        // Crear los repositorios
        val userRepository = RoomUserRepository(database.userDao())
        val transactionRepository = RoomTransactionRepository(database.transaccionesDao())
        val categoryRepository = RoomCategoryRepository(database.categoryDao())
        
        setContent {
            FinanceAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    FinanceAppNavigation(
                        userRepository = userRepository,
                        transactionRepository = transactionRepository,
                        categoryRepository = categoryRepository
                    )
                }
            }
        }
    }
}

@Composable
fun FinanceAppNavigation(
    userRepository: RoomUserRepository,
    transactionRepository: RoomTransactionRepository,
    categoryRepository: RoomCategoryRepository
) {
    val navController = rememberNavController()
    var currentUser by remember { mutableStateOf<User?>(null) }
    
    NavHost(
        navController = navController,
        startDestination = "login"
    ) {
        composable("login") {
            val loginViewModel = LoginViewModel(userRepository)
            LoginScreen(
                viewModel = loginViewModel,
                onNavigateToRegister = {
                    navController.navigate("register")
                },
                onLoginSuccess = { user ->
                    if (user != null) {
                        currentUser = user
                        navController.navigate("dashboard") {
                            popUpTo("login") { inclusive = true }
                        }
                    }
                }
            )
        }
        
        composable("register") {
            val registerViewModel = RegisterViewModel(userRepository)
            RegisterScreen(
                viewModel = registerViewModel,
                onNavigateToLogin = {
                    navController.popBackStack()
                },
                onRegisterSuccess = {
                    navController.popBackStack()
                }
            )
        }
        
        composable("dashboard") {
            val userId = currentUser?.idUser?.toLongOrNull() ?: 0L
            val userName = currentUser?.fullName ?: "Usuario"
            val dashboardViewModel = DashboardViewModel(transactionRepository, userId, userName)
            DashboardScreen(
                viewModel = dashboardViewModel,
                onNavigateToIncome = {
                    navController.navigate("income")
                },
                onNavigateToExpense = {
                    navController.navigate("expense")
                },
                onNavigateToSettings = {
                    navController.navigate("settings")
                }
            )
        }
        
        composable("income") {
            val userId = currentUser?.idUser?.toLongOrNull() ?: 0L
            val incomeViewModel = IncomeViewModel(transactionRepository, categoryRepository, userId)
            IncomeScreen(
                viewModel = incomeViewModel,
                onNavigateBack = {
                    navController.popBackStack()
                },
                onNavigateToAddIncome = {
                    navController.navigate("add_income")
                },
                onNavigateToDashboard = {
                    navController.navigate("dashboard") {
                        popUpTo("dashboard") { inclusive = true }
                    }
                },
                onNavigateToExpense = {
                    navController.navigate("expense")
                },
                onNavigateToSettings = {
                    navController.navigate("settings")
                }
            )
        }
        
        composable("expense") {
            val userId = currentUser?.idUser?.toLongOrNull() ?: 0L
            val expenseViewModel = ExpenseViewModel(transactionRepository, categoryRepository, userId)
            ExpenseScreen(
                viewModel = expenseViewModel,
                onNavigateBack = {
                    navController.popBackStack()
                },
                onNavigateToAddExpense = {
                    navController.navigate("add_expense")
                },
                onNavigateToDashboard = {
                    navController.navigate("dashboard") {
                        popUpTo("dashboard") { inclusive = true }
                    }
                },
                onNavigateToIncome = {
                    navController.navigate("income")
                },
                onNavigateToSettings = {
                    navController.navigate("settings")
                }
            )
        }
        
        composable("add_income") {
            val userId = currentUser?.idUser?.toLongOrNull() ?: 0L
            val addIncomeViewModel = AddIncomeViewModel(transactionRepository, categoryRepository, userId)
            AddIncomeScreen(
                viewModel = addIncomeViewModel,
                onNavigateBack = {
                    navController.popBackStack()
                },
                onSaveSuccess = {
                    navController.popBackStack()
                }
            )
        }
        
        composable("add_expense") {
            val userId = currentUser?.idUser?.toLongOrNull() ?: 0L
            val addExpenseViewModel = AddExpenseViewModel(transactionRepository, categoryRepository, userId)
            AddExpenseScreen(
                viewModel = addExpenseViewModel,
                onNavigateBack = {
                    navController.popBackStack()
                },
                onSaveSuccess = {
                    navController.popBackStack()
                }
            )
        }

        composable("settings") {
            val userName = currentUser?.fullName ?: "Usuario"
            SettingsScreen(
                userName = userName,
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}