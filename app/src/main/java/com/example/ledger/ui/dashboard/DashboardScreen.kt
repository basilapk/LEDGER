package com.example.ledger.ui.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.ledger.LedgerApplication
import com.example.ledger.data.local.entities.Transaction
import com.example.ledger.data.local.entities.TransactionType
import com.example.ledger.ui.LedgerViewModelFactory
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun DashboardScreen(navController: NavController) {
    val context = LocalContext.current
    val repository = (context.applicationContext as LedgerApplication).repository
    val viewModel: DashboardViewModel = viewModel(factory = LedgerViewModelFactory(repository))

    val totalCredit by viewModel.totalCredit.collectAsState()
    val totalCollection by viewModel.totalCollection.collectAsState()
    val totalCustomers by viewModel.totalCustomers.collectAsState()
    val recentTransactions by viewModel.recentTransactions.collectAsState()

    Column(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        // Top Header
        DashboardHeader()

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                SummaryCards(totalCredit, totalCollection, totalCustomers)
            }
            item {
                NetProfitLossBar(totalCollection - totalCredit)
            }
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Recent Transactions", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    TextButton(onClick = { /* TODO: View All */ }) {
                        Text("View All")
                    }
                }
            }
            items(recentTransactions) { transaction ->
                TransactionItem(transaction)
            }
        }
    }
}

@Composable
fun DashboardHeader() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.primary)
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text("Good Morning,", color = Color.White.copy(alpha = 0.8f))
            Text("Ramesh 👋", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        }
        Row {
            IconButton(onClick = { }) {
                Icon(Icons.Default.Notifications, contentDescription = "Notifications", tint = Color.White)
            }
            IconButton(onClick = { }) {
                Icon(Icons.Default.Person, contentDescription = "Profile", tint = Color.White)
            }
        }
    }
}

@Composable
fun SummaryCards(totalCredit: Double, totalCollection: Double, totalCustomers: Int) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            SummaryCard("Total Outstanding", "₹ $totalCredit", Modifier.weight(1f), MaterialTheme.colorScheme.errorContainer)
            SummaryCard("Total Customers", "$totalCustomers", Modifier.weight(1f), MaterialTheme.colorScheme.primaryContainer)
        }
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            SummaryCard("Today's Credit", "₹ 0", Modifier.weight(1f), MaterialTheme.colorScheme.secondaryContainer)
            SummaryCard("Today's Collection", "₹ $totalCollection", Modifier.weight(1f), MaterialTheme.colorScheme.tertiaryContainer)
        }
    }
}

@Composable
fun SummaryCard(title: String, value: String, modifier: Modifier = Modifier, color: Color = MaterialTheme.colorScheme.surface) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = color)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(title, fontSize = 12.sp)
            Text(value, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun NetProfitLossBar(amount: Double) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = if (amount >= 0) Color(0xFF1B5E20) else Color(0xFFB71C1C)
        )
    ) {
        Row(
            modifier = Modifier.padding(16.dp).fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Net Profit / Loss", color = Color.White)
            Text("₹ $amount", color = Color.White, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun TransactionItem(transaction: Transaction) {
    val dateFormat = SimpleDateFormat("dd MMM, hh:mm a", Locale.getDefault())
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Row(
            modifier = Modifier.padding(16.dp).fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text("Customer ID: ${transaction.customerId}", fontWeight = FontWeight.Bold)
                Text(dateFormat.format(Date(transaction.timestamp)), fontSize = 12.sp, color = Color.Gray)
            }
            Text(
                "${if (transaction.type == TransactionType.CREDIT_GIVEN) "-" else "+"} ₹ ${transaction.amount}",
                color = if (transaction.type == TransactionType.CREDIT_GIVEN) Color.Red else Color.Green,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
