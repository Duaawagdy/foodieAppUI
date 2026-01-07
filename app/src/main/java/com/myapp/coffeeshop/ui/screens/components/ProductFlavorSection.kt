package com.myapp.coffeeshop.ui.screens.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.myapp.coffeeshop.ui.theme.AppTheme
@Composable
fun FlavorProductComponent(modifier: Modifier= Modifier,flavor:List<Flavors> ){
    Column(modifier= modifier){
        TitleProductFlavorDetails(Modifier,"Add More Flavor ")
        FlavorBox(modifier= Modifier, flavors = flavor)
       // Spacer(modifier= Modifier.height(100.dp))
    }
}

@Composable
fun  FlavorBox(modifier: Modifier,flavors: List<Flavors>){

    Row (modifier= modifier, horizontalArrangement = Arrangement.spacedBy(20.dp)){
        for (flavor in flavors){
            Box(
                modifier = modifier.shadow(elevation = 10.dp, shape = RoundedCornerShape(32.dp), spotColor = AppTheme.colors.shadow).background( color = AppTheme.colors.regularSurface,
                    shape = RoundedCornerShape(28.dp)),

            ) {
                Column(
                    modifier.padding(vertical = 20.dp, horizontal = 8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                        Image(

                            painter = painterResource(id = flavor.imageUrl),

                            contentDescription = null,
                            modifier .width(92.dp),
                        )
                    Spacer(modifier= Modifier.size(8.dp))
                        Text(flavor.name, style = AppTheme.typo.bodySmall)


                }
            }
        }

    }
}
@Composable
fun TitleProductFlavorDetails(modifier: Modifier= Modifier, title:String){
    Text(
        title,
        style = AppTheme.typo.titleLarge,
        modifier = modifier.padding(bottom = 16.dp)
    )
}

data class Flavors(
    val name: String,
    val imageUrl: Int
        )