package com.saas.finfied.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.saas.finfied.ui.theme.Surface

@Composable
fun Profile() {
    Row {
        Box(Modifier.padding(20.dp).background(color = Surface,shape = RoundedCornerShape(50.dp))){
            Text("VS")
        }
        Text("venkat sai", Modifier.padding(vertical = 10.dp))
    }
}