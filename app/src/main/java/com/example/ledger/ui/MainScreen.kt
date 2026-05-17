package com.example.ledger.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.rememberNavController
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ledger.LedgerApplication
import com.example.ledger.ui.auth.LoginScreen
import com.example.ledger.ui.components.BottomNavigationBar
import com.example.ledger.ui.navigation.NavGraph
import com.example.ledger.ui.navigation.Screen
import com.google.firebase.auth.FirebaseAuth

@Composable
fun MainScreen() {
    val context = LocalContext.current
    val app = context.applicationContext as LedgerApplication
    val viewModel: MainViewModel = viewModel(
        factory = LedgerViewModelFactory(app.repository)
    )
    
    val navController = rememberNavController()
    var isAuthenticated by remember { mutableStateOf(FirebaseAuth.getInstance().currentUser != null) }

    LaunchedEffect(isAuthenticated) {
        if (isAuthenticated) {
            viewModel.syncData()
        }
    }

    DisposableEffect(Unit) {
        val listener = FirebaseAuth.AuthStateListener { auth ->
            isAuthenticated = auth.currentUser != null
        }
        FirebaseAuth.getInstance().addAuthStateListener(listener)
        onDispose {
            FirebaseAuth.getInstance().removeAuthStateListener(listener)
        }
    }

    if (!isAuthenticated) {
        LoginScreen(onLoginSuccess = { 
            isAuthenticated = true 
            viewModel.syncData()
        })
    } else {
        Scaffold(
            bottomBar = { BottomNavigationBar(navController) },
            floatingActionButton = {
                FloatingActionButton(
                    onClick = { navController.navigate(Screen.AddCustomer.route) },
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Add Customer")
                }
            },
            floatingActionButtonPosition = FabPosition.Center,
        ) { innerPadding ->
            NavGraph(navController = navController, modifier = Modifier.padding(innerPadding))
        }
    }
}
