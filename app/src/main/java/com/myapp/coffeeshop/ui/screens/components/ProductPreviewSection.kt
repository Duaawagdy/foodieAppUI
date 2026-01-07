package com.myapp.coffeeshop.ui.screens.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.layout.ContentScale
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.myapp.coffeeshop.R
import com.myapp.coffeeshop.ui.theme.AppTheme

@Composable
fun ProductPreviewScreen(modifier: Modifier= Modifier)
{

    var amount by remember { mutableIntStateOf(1) }

    Box (modifier= Modifier.fillMaxSize(),
        contentAlignment = Alignment.BottomCenter){
        Column (
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(bottom = 90.dp)
        ) {
            Box(modifier = Modifier.height(IntrinsicSize.Max)) {
                ProductBackground()
                Content(modifier = Modifier.statusBarsPadding())
            }
            Spacer(modifier = Modifier.height(13.dp))
            FlavorProductComponent(modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 19.dp), flavor = FlavorData.flavors)
            Spacer(modifier = Modifier.height(32.dp))
            ProductFacts(modifier = Modifier.padding( start = 18.dp, end = 18.dp), cal = "250 cal")
            Spacer(modifier = Modifier.height(32.dp))
            DescriptionProduct(modifier = Modifier.padding(horizontal = 19.dp))
            Spacer(modifier = Modifier.height(32.dp))
        }


AddToCartSection(modifier = Modifier
    .navigationBarsPadding()
    .padding(
        horizontal = 18.dp,
        vertical = 8.dp
    ), amount = amount, onAdd = {amount++}, onReduce = {if (amount>0) amount--} )
    }

}
object FlavorData{
    val flavors= listOf(
        Flavors(name = "Chedder", imageUrl = R.drawable.cheder),
        Flavors(name = "onion", imageUrl = R.drawable.onion),
        Flavors(name = "Bacon", imageUrl = R.drawable.picken) ,

        )
}
@Composable
private fun  Content(modifier: Modifier= Modifier){
    ConstraintLayout {
        val (actionBar,productImage,productDetails)=createRefs()
        ActionBar(modifier= Modifier
            .padding(horizontal = 16.dp, vertical = 68.dp)
            .constrainAs(actionBar) {
                top.linkTo(parent.top)
//            start.linkTo(parent.start)
//            end.linkTo(parent.end)
            },"Mr. Cheezy")
        Image(
            painter = painterResource(id = R.drawable.burger),
            contentDescription = null
            , contentScale = ContentScale.FillHeight,
            modifier = Modifier
                .height(256.dp)
                .constrainAs(ref = productImage) {
                    top.linkTo(actionBar.bottom)
                    end.linkTo(parent.end)
                }
        )
        ProductDetails(productHighlit = listOf("Classic Taste","Best Sealer"),modifier.constrainAs(productDetails){
            start.linkTo(parent.start, margin = 19.dp)
            top.linkTo(productImage.top)
        })
    }

}
@Composable
private fun ActionBar(modifier: Modifier= Modifier,headLine: String){
    Row (modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween){
        Text(
        headLine,
        style = AppTheme.typo.headline,
        color = AppTheme.colors.onSecondarySurface
        )
        CloseButton()
    }
}
@Composable
private fun ProductBackground(){
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = AppTheme.colors.secondarySurface,
                shape = RoundedCornerShape(
                    bottomStart = 32.dp,
                    bottomEnd = 32.dp
                )
            ).clickable(onClick = { })
            .size(420.dp),

    ) {
    }
}
@Composable
private fun ProductDetails(productHighlit: List<String>, modifier: Modifier= Modifier){
Column (modifier=modifier){
    for (item in productHighlit){
        Surface (modifier = Modifier.padding(vertical = 4.dp),
            shape = RoundedCornerShape(28.dp)){
            Box(modifier = Modifier.padding(
                vertical = 10.dp,
                horizontal = 12.dp)) { Text(item, style = AppTheme.typo.titleSmall,
                color = AppTheme.colors.secondarySurface) }
        }
    }

}
}
@Composable
private fun CloseButton(modifier: Modifier= Modifier){
    Surface(modifier = Modifier.size(44.dp),
        shape = RoundedCornerShape(16.dp), contentColor = AppTheme.colors.secondarySurface){
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center){
            Icon(painter = painterResource(R.drawable.back),
                contentDescription = null,
                modifier = Modifier.size(24.dp))
        }
    }
}