package com.myapp.coffeeshop

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.myapp.coffeeshop.ui.navigation.BottomNavBar
import com.myapp.coffeeshop.ui.navigation.Navigation
import com.myapp.coffeeshop.ui.navigation.Screens
import com.myapp.coffeeshop.ui.navigation.navitems
import com.myapp.coffeeshop.ui.screens.HomePage
import com.myapp.coffeeshop.ui.screens.components.ProductPreviewScreen
import com.myapp.coffeeshop.ui.theme.AppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            AppTheme {
                val bottomBarRoutes = listOf(
                    Screens.Home.route,
                    Screens.Profile.route
                )
                val navController = rememberNavController()
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = navBackStackEntry?.destination?.route
                Scaffold(
                    bottomBar = {
                        // Show BottomNavBar ONLY for routes in bottomBarRoutes
                        if (currentRoute in bottomBarRoutes) {
                            BottomNavBar(
                                items = navitems.navItems,
                                navController = navController,
                                modifier = Modifier.navigationBarsPadding().padding(vertical = 20.dp, horizontal = 16.dp)
                            ) { item ->
                                navController.navigate(item.route) {
                                    popUpTo(navController.graph.startDestinationId) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        }
                    },
                    modifier = Modifier.fillMaxSize()

                ) { innerPadding ->
Navigation(navController, Modifier.padding(innerPadding))

                }
            }
        }
    }
}

