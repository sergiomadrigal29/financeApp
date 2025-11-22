package com.sm.financeapp.ui.common

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Icon
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.systemBarsPadding

@Composable
fun AppBottomNavigationBar(
    currentRoute: String,
    onNavigateToDashboard: () -> Unit,
    onNavigateToIncome: () -> Unit,
    onNavigateToExpense: () -> Unit,
    onNavigateToSettings: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .systemBarsPadding() // evita solapamiento en la parte superior si se usa fuera de Scaffold
            .navigationBarsPadding() // añade padding para evitar los botones del sistema
            .height(72.dp),
        color = Color(0xFF1E293B),
        shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp)
                .padding(bottom = 8.dp), // pequeño espacio interno para separar iconos de la barra del sistema
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Dashboard
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.clickable { onNavigateToDashboard() }
            ) {
                Icon(
                    imageVector = Icons.Default.Dashboard,
                    contentDescription = "Dashboard",
                    tint = if (currentRoute == "dashboard") Color(0xFF3B82F6) else Color(0xFF9AA3AE),
                    modifier = Modifier.size(24.dp)
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = "Dashboard",
                    color = if (currentRoute == "dashboard") Color(0xFF3B82F6) else Color(0xFF9AA3AE),
                    fontSize = 12.sp
                )
            }

            // Ingresos
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.clickable { onNavigateToIncome() }
            ) {
                Icon(
                    imageVector = Icons.Default.TrendingUp,
                    contentDescription = "Ingresos",
                    tint = if (currentRoute == "income") Color(0xFF2EE48D) else Color(0xFF9AA3AE),
                    modifier = Modifier.size(24.dp)
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = "Ingresos",
                    color = if (currentRoute == "income") Color(0xFF2EE48D) else Color(0xFF9AA3AE),
                    fontSize = 12.sp
                )
            }

            // Egresos
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.clickable { onNavigateToExpense() }
            ) {
                Icon(
                    imageVector = Icons.Default.ArrowDownward,
                    contentDescription = "Egresos",
                    tint = if (currentRoute == "expense") Color(0xFFFF4444) else Color(0xFF9AA3AE),
                    modifier = Modifier.size(24.dp)
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = "Egresos",
                    color = if (currentRoute == "expense") Color(0xFFFF4444) else Color(0xFF9AA3AE),
                    fontSize = 12.sp
                )
            }

            // Ajustes
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.clickable { onNavigateToSettings() }
            ) {
                Icon(
                    imageVector = Icons.Default.Settings,
                    contentDescription = "Ajustes",
                    tint = if (currentRoute == "settings") Color(0xFF3B82F6) else Color(0xFF9AA3AE),
                    modifier = Modifier.size(24.dp)
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = "Ajustes",
                    color = if (currentRoute == "settings") Color(0xFF3B82F6) else Color(0xFF9AA3AE),
                    fontSize = 12.sp
                )
            }
        }
    }
}
