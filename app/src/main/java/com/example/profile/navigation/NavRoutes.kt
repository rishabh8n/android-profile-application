package com.example.profile.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class NavRoutes(val route: String) {
    @Serializable
    object Login : NavRoutes("login")
    @Serializable
    object Register : NavRoutes("register")
    @Serializable
    object Home : NavRoutes("home")
    @Serializable
    object DynamicResume : NavRoutes("dynamic_resume")
    @Serializable
    object UserList : NavRoutes("user_list")
    @Serializable
    object Counter : NavRoutes("counter")
}
