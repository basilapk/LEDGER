package com.example.ledger.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.ledger.ui.dashboard.DashboardScreen
import com.example.ledger.ui.customer.CustomerListScreen
import com.example.ledger.ui.customer.AddCustomerScreen
import com.example.ledger.ui.customer.CustomerDetailsScreen
import com.example.ledger.ui.summary.SummaryScreen
import com.example.ledger.ui.settings.SettingsScreen

@Composable
fun NavGraph(navController: NavHostController, modifier: Modifier = Modifier) {
    NavHost(
        navController = navController,
        startDestination = Screen.Dashboard.route,
        modifier = modifier
    ) {
        composable(Screen.Dashboard.route) {
            DashboardScreen(navController)
        }
        composable(Screen.Customers.route) {
            CustomerListScreen(navController)
        }
        composable(Screen.AddCustomer.route) {
            AddCustomerScreen(navController)
        }
        composable(Screen.CustomerDetails.route) { backStackEntry ->
            val customerId = backStackEntry.arguments?.getString("customerId")?.toLongOrNull()
            if (customerId != null) {
                CustomerDetailsScreen(navController, customerId)
            }
        }
        composable(Screen.Summary.route) {
            SummaryScreen()
        }
        composable(Screen.Settings.route) {
            SettingsScreen()
        }
    }
}
