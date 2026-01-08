package com.saas.finfied.ui.views.finance

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FinanceView(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Finance") })
        }
    ) { padding ->
        Column (
            modifier = Modifier
                .padding(padding)
                .padding(1.dp)
        ) {
            Row (){
                Box(
                    modifier = Modifier.size(10.dp)
                        .background(Color.Red).width(15.dp)
                        .clickable { navController.navigate("home") },
                    ) {
                    Text("Expance")
                }
            }
            Button(
                onClick = { navController.navigate("expenseTracker") }
            ) {
                Text("Expense")
            }
            Button(
                onClick = { navController.navigate("home") }
            ) {
                Text("Finance")
            }
        }
    }
}