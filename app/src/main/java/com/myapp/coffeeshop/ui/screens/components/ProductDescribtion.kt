package com.myapp.coffeeshop.ui.screens.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.myapp.coffeeshop.ui.theme.AppTheme

@Composable
fun DescriptionProduct(modifier: Modifier){
    Column(modifier = modifier){
        Text("Description", style = AppTheme.typo.titleLarge, color = AppTheme.colors.onRegularSurface)
        Spacer(Modifier.height(11.dp))
        Text("Each Mr.Cheezy® with Cheese Bacon burger features thick-cut applewood smoked bacon atop a ¼ lb.", style = AppTheme.typo.body)
    }
}