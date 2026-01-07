package com.myapp.coffeeshop.ui.screens.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.myapp.coffeeshop.R
import com.myapp.coffeeshop.ui.theme.AppTheme


@Composable
fun AddToCartSection(modifier: Modifier,amount:Int,onAdd:()->Unit={},onReduce:()->Unit={}) {
    Surface (modifier = Modifier.fillMaxWidth(),shadowElevation = 16.dp,color = AppTheme.colors.surface, shape = RoundedCornerShape(28.dp)) {
        Row {
            Surface(
                modifier = modifier,
                shape = RoundedCornerShape(32.dp),
                color = AppTheme.colors.secondarySurface
            ) {
                Box(
                    modifier = Modifier.padding(top=15.dp,bottom=15.dp,start=18.dp,end=8.dp)

                ) {
                    Text(
                        text = "Add to Cart \n $8.99",
                        style = AppTheme.typo.titleMedium,
                        color = AppTheme.colors.onSecondarySurface
                    )
                }
            }
            Surface(
                modifier = modifier.border(

                    color = AppTheme.colors.secondarySurface,
                    shape = RoundedCornerShape(32.dp),
                    width = 1.dp
                ),


                ) {
                Row ( modifier = Modifier.padding(vertical = 26.dp, horizontal = 38.dp)){

                    Image(
                        painterResource(R.drawable.plus_bu),
                        contentDescription = "",
                        modifier = Modifier.width(24.dp).clickable(onClick = onAdd),

                        )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = "$amount",
                        style = AppTheme.typo.titleMedium,
                        color = AppTheme.colors.onSurface
                    )
                    Spacer(Modifier.width(8.dp))
                    Image(
                        painterResource(R.drawable.minus),
                        contentDescription = "",
                        modifier = Modifier.width(24.dp).clickable(onClick = onReduce),

                        )
                }

            }
        }
    }
}