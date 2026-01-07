package com.myapp.coffeeshop.ui.navigation

import android.provider.CalendarContract
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import com.myapp.coffeeshop.ui.screens.HomePage
import com.myapp.coffeeshop.ui.screens.components.ProductPreviewScreen
import com.myapp.coffeeshop.ui.theme.AppTheme


@Composable
fun Navigation(navController: NavHostController, modifier: Modifier = Modifier) {

    NavHost(
        navController = navController,
            startDestination = Screens.Home.route
    ) {
        composable(Screens.Home.route) {
            HomePage(modifier = Modifier,navController= navController)
        }


        composable(Screens.Profile.route) {

           Box (modifier= Modifier.padding(16.dp)){
               Text("Profile Screen")
           }
        }
        composable(Screens.Details.route) {
            ProductPreviewScreen(modifier = Modifier)
        }

    }

}
object navitems{
   var navItems= listOf(
        BottomNavItem("Home","home", Icons.Default.Home,0),
        BottomNavItem("Profile","profile",Icons.Default.AccountBox,1),

    )
}
@Composable
fun BottomNavBar(items: List<BottomNavItem>,
                 navController: NavController
                 ,modifier: Modifier= Modifier,
                 onItemSelected: (BottomNavItem)->Unit){
    Surface( modifier = modifier
        .padding(horizontal = 16.dp, vertical = 8.dp)
        .shadow(
            elevation = 10.dp,
            ambientColor = AppTheme.colors.shadow,
            shape = RoundedCornerShape(26.dp)
        ),
        color = AppTheme.colors.onBackground,
        shape = RoundedCornerShape(26.dp)) {
        BottomAppBar(modifier=Modifier.background(color = Color.Transparent))
        {
            val backStackEntry = navController.currentBackStackEntryAsState()
            items.forEach { item ->   Box(modifier=modifier.padding(end = 32.dp)){
                val selected = item.route == backStackEntry.value?.destination?.route
                Column {
                    Icon(
                        imageVector = item.icon,
                        contentDescription = item.name,
                        tint = if (selected) AppTheme.colors.secondarySurface else AppTheme.colors.onBackground.copy(
                            alpha = 0.4f
                        ),
                        modifier = Modifier
                            .width(34.dp)

                            .clickable {
                                onItemSelected(item)
                                navController.navigate(item.route) {
                                    popUpTo(navController.graph.startDestinationId)
                                    launchSingleTop = true
                                }
                            }
                    )
                    Text(item.name, style = AppTheme.typo.bodySmall, color = if (selected) AppTheme.colors.secondarySurface else AppTheme.colors.onBackground.copy(
                        alpha = 0.4f
                    ) )
                }
            } }
        }
    }

}