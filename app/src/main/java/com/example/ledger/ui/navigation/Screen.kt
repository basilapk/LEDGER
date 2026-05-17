package com.example.ledger.ui.navigation

sealed class Screen(val route: String) {
    object Dashboard : Screen("dashboard")
    object Customers : Screen("customers")
    object AddCustomer : Screen("add_customer")
    object AddTransaction : Screen("add_transaction/{customerId}") {
        fun createRoute(customerId: Long) = "add_transaction/$customerId"
    }
    object CustomerDetails : Screen("customer_details/{customerId}") {
        fun createRoute(customerId: Long) = "customer_details/$customerId"
    }
    object Summary : Screen("summary")
    object Analytics : Screen("analytics")
    object Settings : Screen("settings")
    object Login : Screen("login")
}
