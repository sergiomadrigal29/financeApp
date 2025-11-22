package com.sm.financeapp.ui.income

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.*
import androidx.compose.material.icons.automirrored.filled.ArrowBack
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
import androidx.compose.foundation.layout.imePadding

@Composable
fun IncomeScreen(
    viewModel: IncomeViewModel,
    onNavigateBack: () -> Unit = {},
    onNavigateToAddIncome: () -> Unit = {},
    onNavigateToDashboard: () -> Unit = {},
    onNavigateToExpense: () -> Unit = {},
    onNavigateToSettings: () -> Unit = {}
) {
    val transactions by viewModel.transactions.collectAsState()
    val currencyFormat = remember { NumberFormat.getCurrencyInstance(Locale.forLanguageTag("es-MX")) }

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
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Atrás",
                        tint = Color.White
                    )
                }
                Text(
                    text = "Ingresos",
                    color = Color.White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )
            }
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onNavigateToAddIncome,
                backgroundColor = Color(0xFF2EE48D),
                modifier = Modifier.size(56.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Agregar ingreso",
                    tint = Color.Black,
                    modifier = Modifier.size(24.dp)
                )
            }
        },
        bottomBar = {
            AppBottomNavigationBar(
                currentRoute = "income",
                onNavigateToDashboard = onNavigateToDashboard,
                onNavigateToIncome = { /* Ya estamos aquí */ },
                onNavigateToExpense = onNavigateToExpense,
                onNavigateToSettings = onNavigateToSettings
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp)
                .navigationBarsPadding()
                .imePadding(),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(vertical = 16.dp)
        ) {
            items(transactions) { transaction ->
                IncomeTransactionItem(
                    transaction = transaction,
                    currencyFormat = currencyFormat
                )
            }
        }
    }
}

@Composable
fun IncomeTransactionItem(
    transaction: IncomeTransaction,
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
            // Icono circular verde
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF2EE48D).copy(alpha = 0.2f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = transaction.icon,
                    contentDescription = transaction.category,
                    tint = Color(0xFF2EE48D),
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
                Spacer(Modifier.height(4.dp))
                Text(
                    text = transaction.date,
                    color = Color(0xFF9AA3AE),
                    fontSize = 12.sp
                )
            }
            
            // Monto
            Text(
                text = "+ ${currencyFormat.format(transaction.amount)}",
                color = Color(0xFF2EE48D),
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

data class IncomeTransaction(
    val id: Long,
    val category: String,
    val description: String,
    val date: String,
    val amount: Double,
    val icon: androidx.compose.ui.graphics.vector.ImageVector
)

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewIncomeScreen() {
    val sampleTransactions = listOf(
        IncomeTransaction(
            id = 1,
            category = "Salario",
            description = "Quincena de Junio",
            date = "15 de Junio, 2024",
            amount = 1500.0,
            icon = Icons.Default.AccountBalanceWallet
        ),
        IncomeTransaction(
            id = 2,
            category = "Venta",
            description = "Pago de proyecto freelance",
            date = "12 de Junio, 2024",
            amount = 350.50,
            icon = Icons.Default.ShoppingCart
        ),
        IncomeTransaction(
            id = 3,
            category = "Regalo",
            description = "Cumpleaños",
            date = "10 de Junio, 2024",
            amount = 50.0,
            icon = Icons.Default.AccountBalanceWallet
        ),
        IncomeTransaction(
            id = 4,
            category = "Reembolso",
            description = "Devolución de compra online",
            date = "05 de Junio, 2024",
            amount = 85.75,
            icon = Icons.Default.Description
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
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Atrás",
                            tint = Color.White

                        )
                    }
                    Text(
                        text = "Ingresos",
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
                    backgroundColor = Color(0xFF2EE48D),
                    modifier = Modifier.size(56.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Agregar ingreso",
                        tint = Color.Black,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
        ) { paddingValues ->
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)        // evita choque con AppBar
                    .padding(horizontal = 16.dp)
                    .systemBarsPadding()
                    .navigationBarsPadding()       // evita choque abajo
                    .imePadding(),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(vertical = 16.dp)
            ) {
                items(sampleTransactions) { transaction ->
                    IncomeTransactionItem(
                        transaction = transaction,
                        currencyFormat = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("es-MX"))
                    )
                }
            }
        }
    }
}
