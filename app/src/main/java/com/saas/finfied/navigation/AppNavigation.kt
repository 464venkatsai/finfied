package com.saas.finfied.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.saas.finfied.ui.views.HomeView
import com.saas.finfied.ui.views.finance.ExpenseTracker.ExpenseTracker
import com.saas.finfied.ui.views.finance.FinanceView

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "expenseTracker+") {
        composable("home") {
            HomeView()
        }
        composable("finance"){
            FinanceView(navController)
        }
        composable("expenseTracker"){
            ExpenseTracker(navController)
        }
    }
}