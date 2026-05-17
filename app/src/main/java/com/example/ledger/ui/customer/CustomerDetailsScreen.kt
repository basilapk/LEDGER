package com.example.ledger.ui.customer

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Message
import androidx.compose.material3.*
import androidx.compose.runtime.*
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
import com.example.ledger.data.local.entities.TransactionType
import com.example.ledger.ui.LedgerViewModelFactory
import com.example.ledger.ui.dashboard.TransactionItem
import com.example.ledger.ui.transaction.TransactionViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomerDetailsScreen(navController: NavController, customerId: Long) {
    val context = LocalContext.current
    val repository = (context.applicationContext as LedgerApplication).repository
    val customerViewModel: CustomerViewModel = viewModel(factory = LedgerViewModelFactory(repository))
    val transactionViewModel: TransactionViewModel = viewModel(factory = LedgerViewModelFactory(repository))

    val customer by customerViewModel.getCustomerById(customerId).collectAsState(initial = null)
    val transactions by transactionViewModel.getTransactionsForCustomer(customerId).collectAsState()
    val totalCredit by transactionViewModel.getCustomerTotalCredit(customerId).collectAsState()
    val totalCollection by transactionViewModel.getCustomerTotalCollection(customerId).collectAsState()

    var showAddTransactionDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text(customer?.name ?: "Loading...") })
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { showAddTransactionDialog = true }) {
                Icon(Icons.Default.Add, contentDescription = "Add Transaction")
            }
        }
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding).fillMaxSize()) {
            customer?.let { c ->
                Card(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Total Due", fontSize = 14.sp)
                        Text("₹ ${totalCredit - totalCollection}", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color.Red)
                        Spacer(modifier = Modifier.height(16.dp))
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Button(
                                onClick = {
                                    val intent = android.content.Intent(android.content.Intent.ACTION_DIAL).apply {
                                        data = android.net.Uri.parse("tel:${customer?.phoneNumber}")
                                    }
                                    context.startActivity(intent)
                                },
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(Icons.Default.Call, contentDescription = null)
                                Text("Call")
                            }
                            Button(
                                onClick = {
                                    val message = "Hello ${customer?.name}, Kindly pay your pending due amount of ₹ ${totalCredit - totalCollection}. Thank you."
                                    val intent = android.content.Intent(android.content.Intent.ACTION_VIEW).apply {
                                        data = android.net.Uri.parse("https://api.whatsapp.com/send?phone=${customer?.phoneNumber}&text=${android.net.Uri.encode(message)}")
                                    }
                                    context.startActivity(intent)
                                },
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(Icons.Default.Message, contentDescription = null)
                                Text("WhatsApp")
                            }
                        }
                    }
                }
            }

            Text("Transaction History", modifier = Modifier.padding(16.dp), fontWeight = FontWeight.Bold)

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(transactions) { transaction ->
                    TransactionItem(transaction)
                }
            }
        }
    }

    if (showAddTransactionDialog) {
        AddTransactionDialog(
            onDismiss = { showAddTransactionDialog = false },
            onSave = { amount, type, notes ->
                transactionViewModel.addTransaction(customerId, amount, type, notes)
                showAddTransactionDialog = false
            }
        )
    }
}

@Composable
fun AddTransactionDialog(onDismiss: () -> Unit, onSave: (Double, String, String?) -> Unit) {
    var amount by remember { mutableStateOf("") }
    var notes by remember { mutableStateOf("") }
    var type by remember { mutableStateOf(TransactionType.CREDIT_GIVEN) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Add Transaction") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = amount,
                    onValueChange = { amount = it },
                    label = { Text("Amount") },
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = notes,
                    onValueChange = { notes = it },
                    label = { Text("Notes") },
                    modifier = Modifier.fillMaxWidth()
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(selected = type == TransactionType.CREDIT_GIVEN, onClick = { type = TransactionType.CREDIT_GIVEN })
                    Text("Credit Given")
                    Spacer(modifier = Modifier.width(16.dp))
                    RadioButton(selected = type == TransactionType.PAYMENT_RECEIVED, onClick = { type = TransactionType.PAYMENT_RECEIVED })
                    Text("Payment Received")
                }
            }
        },
        confirmButton = {
            Button(onClick = { amount.toDoubleOrNull()?.let { onSave(it, type, notes) } }) {
                Text("Save")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}
