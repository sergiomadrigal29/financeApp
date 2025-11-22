package com.sm.financeapp.ui.expense

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sm.financeapp.ui.common.AppBottomNavigationBar
import java.text.NumberFormat
import java.util.*
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.systemBarsPadding

@Composable
fun ExpenseScreen(
    viewModel: ExpenseViewModel,
    onNavigateBack: () -> Unit = {},
    onNavigateToAddExpense: () -> Unit = {},
    onNavigateToDashboard: () -> Unit = {},
    onNavigateToIncome: () -> Unit = {},
    onNavigateToSettings: () -> Unit = {}
) {
    val transactions by viewModel.transactions.collectAsState()
    val totalExpense by viewModel.totalExpense.collectAsState()
    val currencyFormat = remember { NumberFormat.getCurrencyInstance(Locale("es", "MX")) }

    Scaffold(
        modifier = Modifier.fillMaxSize().systemBarsPadding(),
        backgroundColor = Color(0xFF0F1A23),
        topBar = {
            TopAppBar(
                backgroundColor = Color(0xFF0F1A23),
                contentColor = Color.White,
                elevation = 0.dp
            ) {
                IconButton(onClick = onNavigateBack) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Atrás",
                        tint = Color.White
                    )
                }
                Text(
                    text = "Egresos",
                    color = Color.White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )
                IconButton(onClick = { /* Filtrar */ }) {
                    Icon(
                        imageVector = Icons.Default.FilterList,
                        contentDescription = "Filtrar",
                        tint = Color.White
                    )
                }
            }
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onNavigateToAddExpense,
                backgroundColor = Color(0xFFFF4444),
                modifier = Modifier.size(56.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Agregar egreso",
                    tint = Color.White,
                    modifier = Modifier.size(24.dp)
                )
            }
        },
        bottomBar = {
            AppBottomNavigationBar(
                currentRoute = "expense",
                onNavigateToDashboard = onNavigateToDashboard,
                onNavigateToIncome = onNavigateToIncome,
                onNavigateToExpense = { /* Ya estamos aquí */ },
                onNavigateToSettings = onNavigateToSettings
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .navigationBarsPadding()
                .padding(horizontal = 16.dp)
        ) {
            // Resumen del mes
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp)
            ) {
                Text(
                    text = "Total del mes:",
                    color = Color(0xFF9AA3AE),
                    fontSize = 14.sp
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = "-${currencyFormat.format(totalExpense)}",
                    color = Color(0xFFFF4444),
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 16.dp)
            ) {
                items(transactions) { transaction ->
                    ExpenseTransactionItem(
                        transaction = transaction,
                        currencyFormat = currencyFormat
                    )
                }
            }
        }
    }
}

@Composable
fun ExpenseTransactionItem(
    transaction: ExpenseTransaction,
    currencyFormat: NumberFormat
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = Color(0xFF1E293B)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Icono circular con color según categoría
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(transaction.iconColor.copy(alpha = 0.2f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = transaction.icon,
                    contentDescription = transaction.category,
                    tint = transaction.iconColor,
                    modifier = Modifier.size(24.dp)
                )
            }
            
            // Información de la transacción
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = transaction.category,
                    color = Color.White,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = transaction.description,
                    color = Color(0xFF9AA3AE),
                    fontSize = 14.sp
                )
            }
            
            // Monto y fecha
            Column(
                horizontalAlignment = Alignment.End
            ) {
                Text(
                    text = "-${currencyFormat.format(transaction.amount)}",
                    color = Color(0xFFFF4444),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = transaction.date,
                    color = Color(0xFF9AA3AE),
                    fontSize = 12.sp
                )
            }
        }
    }
}

data class ExpenseTransaction(
    val id: Long,
    val category: String,
    val description: String,
    val date: String,
    val amount: Double,
    val icon: androidx.compose.ui.graphics.vector.ImageVector,
    val iconColor: Color
)

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewExpenseScreen() {
    val sampleTransactions = listOf(
        ExpenseTransaction(
            id = 1,
            category = "Agua",
            description = "Factura mensual",
            date = "24/07/2024",
            amount = 15.50,
            icon = Icons.Default.Home,
            iconColor = Color(0xFF60A5FA)
        ),
        ExpenseTransaction(
            id = 2,
            category = "Luz",
            description = "Servicio eléctrico",
            date = "23/07/2024",
            amount = 45.0,
            icon = Icons.Default.FlashOn,
            iconColor = Color(0xFFFFD700)
        ),
        ExpenseTransaction(
            id = 3,
            category = "Internet + Cable",
            description = "Plan de hogar",
            date = "20/07/2024",
            amount = 60.0,
            icon = Icons.Default.Computer,
            iconColor = Color(0xFF3B82F6)
        ),
        ExpenseTransaction(
            id = 4,
            category = "Transporte",
            description = "Viaje en metro",
            date = "18/07/2024",
            amount = 5.50,
            icon = Icons.Default.DirectionsCar,
            iconColor = Color(0xFFA855F7)
        ),
        ExpenseTransaction(
            id = 5,
            category = "Comidas",
            description = "Almuerzo de trabajo",
            date = "17/07/2024",
            amount = 24.50,
            icon = Icons.Default.Fastfood,
            iconColor = Color(0xFFFF6B35)
        ),
        ExpenseTransaction(
            id = 6,
            category = "Compras",
            description = "Ropa nueva",
            date = "15/07/2024",
            amount = 120.0,
            icon = Icons.Default.ShoppingCart,
            iconColor = Color(0xFFFF69B4)
        )
    )
    
    Surface(modifier = Modifier.fillMaxSize().systemBarsPadding(), color = Color(0xFF0F1A23)) {
        Scaffold(
            backgroundColor = Color(0xFF0F1A23),
            topBar = {
                TopAppBar(
                    backgroundColor = Color(0xFF0F1A23),
                    contentColor = Color.White,
                    elevation = 0.dp
                ) {
                    IconButton(onClick = {}) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Atrás",
                            tint = Color.White
                        )
                    }
                    Text(
                        text = "Egresos",
                        color = Color.White,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.weight(1f)
                    )
                }
            },
            floatingActionButton = {
                FloatingActionButton(
                    onClick = {},
                    backgroundColor = Color(0xFFFF4444),
                    modifier = Modifier.size(56.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Agregar egreso",
                        tint = Color.White,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
        ) { paddingValues ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(horizontal = 16.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 16.dp)
                ) {
                    Text(
                        text = "Total del mes:",
                        color = Color(0xFF9AA3AE),
                        fontSize = 14.sp
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = "-$1,250.50",
                        color = Color(0xFFFF4444),
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(bottom = 16.dp)
                ) {
                    items(sampleTransactions) { transaction ->
                        ExpenseTransactionItem(
                            transaction = transaction,
                            currencyFormat = NumberFormat.getCurrencyInstance(Locale("es", "MX"))
                        )
                    }
                }
            }
        }
    }
}
