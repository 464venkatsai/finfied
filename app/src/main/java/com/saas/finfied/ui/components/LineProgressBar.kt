package com.saas.finfied.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.saas.finfied.ui.theme.Primary
import com.saas.finfied.ui.theme.SurfaceVariant

@Composable
fun LineProgressBar(progress: Float, modifier: Modifier) {
    Box(modifier = Modifier.height(10.dp).fillMaxWidth().background(color = SurfaceVariant, shape = RoundedCornerShape(50))){
        Box(modifier = Modifier.height(9.dp).fillMaxWidth(progress).background(color = Primary, shape = RoundedCornerShape(50)))
    }
}