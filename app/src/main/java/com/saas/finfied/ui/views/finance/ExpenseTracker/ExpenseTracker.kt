package com.saas.finfied.ui.views.finance.ExpenseTracker

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.saas.finfied.ui.components.LineProgressBar
import com.saas.finfied.ui.components.Profile

@Composable
fun ExpenseTracker(navController: NavController) {
    // Profile()
    Scaffold {
        padding -> Column(modifier = Modifier.padding(padding).padding(top = 10.dp)) {
            Box(modifier = Modifier.background(color = Color.Blue)){
                SavingGoal()
            }
        }
    }
}

@Composable
fun SavingGoal(){
    Box(modifier = Modifier.background(color = Color.White)) {
        Column (modifier = Modifier.padding(horizontal = 30.dp)) {
            Text("Your Saving Goal", modifier = Modifier.padding(bottom = 30.dp))
            Row(modifier = Modifier.padding(top= 4.dp, bottom = 4.dp).fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("$140")
                Text("$123")
            }
            LineProgressBar(progress = 0.69f, modifier = Modifier.padding(top = 10.dp));
            Text("$40 USD remaing to achieve your goals", modifier = Modifier.padding(top = 15.dp))

        }
    }
}