package com.myapp.coffeeshop.ui.screens.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.myapp.coffeeshop.ui.theme.AppTheme

@Composable
fun ProductFacts(modifier: Modifier,cal: String) {
    Column  (modifier = modifier,){
        Row(   modifier = Modifier.fillMaxWidth(),horizontalArrangement = Arrangement.SpaceBetween,) {
            Text("Nutrition facts", style = AppTheme.typo.titleLarge)
            Text(cal, style = AppTheme.typo.titleMedium)

        }
        Spacer(modifier = Modifier.height(16.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween,){
            dataFact.facts.forEach { factData ->
                NutritionFactItem(modifier = Modifier, name = factData.name, value = factData.value)
            }

        }

       }
    }
data class FactData(val name: String, val value: String)
object dataFact{
    val facts= listOf(
        FactData("Total Fat (45% DV)","35 g"),
        FactData("Saturated Fat (30% DV)","20 g"),
        FactData("Protein","5 g"),
    )
}
@Composable
fun NutritionFactItem(modifier: Modifier, name: String, value: String) {
    Column (modifier = modifier, verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, style = AppTheme.typo.titleLight)
        Text(name, style = AppTheme.typo.bodySmall)
    }
}