package com.myapp.coffeeshop.ui.screens



import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.navigation.NavController
import com.myapp.coffeeshop.R
import com.myapp.coffeeshop.ui.navigation.Screens
import com.myapp.coffeeshop.ui.theme.AppTheme

@Composable
fun HomePage(modifier: Modifier,navController: NavController) {
    val scrollableState= rememberScrollState()
    Column (modifier = modifier.verticalScroll(state = scrollableState).padding(start = 19.dp))
    {
        Spacer(modifier = Modifier.padding(vertical = 50.dp))
        SearchBar(modifier = Modifier)
        TodayMenuSection(modifier = Modifier.padding(top=10.dp).clickable(onClick = {navController.navigate(Screens.Details.route)}))

    }


}
@Composable
fun TodayMenuSection(modifier: Modifier = Modifier) {
    Column(modifier = modifier) {

        Text(
            text = "Today’s Menu",
            style = AppTheme.typo.headline,
            color = AppTheme.colors.onBackground
        )

        Spacer(modifier = Modifier.height(19.dp))
Box (modifier = Modifier.height(IntrinsicSize.Max)){
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(128.dp)
            .background(
                color = Color(0xff84A59D),
                shape = RoundedCornerShape(28.dp)
            )
            .padding(start = 20.dp)
    ) {


    }
    ConstraintLayout(
        modifier = Modifier.height(145.dp).fillMaxWidth()
    ) {
        val (textSection, image) = createRefs()

        // 🔹 Text section
        Column(
            modifier = Modifier.constrainAs(textSection) {
                start.linkTo(parent.start, margin = 20.dp)
                top.linkTo(parent.top)
                bottom.linkTo(parent.bottom)
            }
        ) {
            Text(
                text = "Free Donut!",
                style = AppTheme.typo.titleLarge,
                color = Color.White
            )

            Text(
                text = "For orders over $20",
                style = AppTheme.typo.titleSmall,
                color = Color.White.copy(alpha = 0.9f)
            )
        }

        // 🔹 Donut image
        Image(
            painter = painterResource(id = R.drawable.dounat),
            contentDescription = null,
            modifier = Modifier

                .constrainAs(image) {
                    end.linkTo(parent.end, margin = 8.dp)
                    top.linkTo(parent.top)
                    bottom.linkTo(textSection.top)
                }
        )
    }
}

    }
}

@Composable
fun SearchBar(modifier: Modifier){
    Box(modifier= modifier.fillMaxWidth().padding(vertical = 10.dp, horizontal = 19.dp).background(color = Color(0xFFF5F5F5), shape = RoundedCornerShape(16.dp))){
        Row(modifier= Modifier.padding(vertical = 12.dp, horizontal = 16.dp), horizontalArrangement = Arrangement.Center) {
            Icon(
                Icons.Rounded.Search,
                contentDescription = "",
                modifier = Modifier.width(24.dp),
                tint = AppTheme.colors.onRegularSurface
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = "Search", style = AppTheme.typo.bodyLight)
        }
    }

}