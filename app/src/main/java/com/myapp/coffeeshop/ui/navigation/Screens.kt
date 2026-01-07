package com.myapp.coffeeshop.ui.navigation

sealed class Screens (val route: String) {
    object Home : Screens("home") {

    }

    object Details : Screens("details") {

    }
    object Profile : Screens("profile") {

    }
}