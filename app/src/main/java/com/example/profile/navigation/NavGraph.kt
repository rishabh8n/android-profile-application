package com.example.profile.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.profile.screens.CounterScreen
import com.example.profile.screens.DynamicResumeScreen
import com.example.profile.screens.HomeScreen
import com.example.profile.screens.LoginScreen
import com.example.profile.screens.RegisterScreen
import com.example.profile.screens.UserListScreen
import com.example.profile.user.UserViewModel

@Composable
fun AppNavGraph(
    navController: NavHostController,
    viewModel: UserViewModel
) {
    NavHost(
        navController = navController,
        startDestination = NavRoutes.Login
    ) {
        // Login Screen
        composable<NavRoutes.Login>{
            LoginScreen(
                viewModel = viewModel,
                onLoginSuccess = {
                    navController.navigate(NavRoutes.Home) {
                        popUpTo(NavRoutes.Login) { inclusive = true }
                    }
                },
                onGoToRegister = {
                    navController.navigate(NavRoutes.Register)
                }
            )
        }

        // Registration Screen
        composable<NavRoutes.Register> {
            RegisterScreen(
                viewModel = viewModel,
                onRegistered = {
                    navController.navigate(NavRoutes.Home) {
                        popUpTo(NavRoutes.Login) { inclusive = true }
                    }
                }
            )
        }

        // Home Screen (User lands here after logging in or registering)
        composable<NavRoutes.Home> {
            HomeScreen(
                viewModel = viewModel,
                onNavigateToResume = {
                    navController.navigate(NavRoutes.DynamicResume)
                },
                onNavigateToUserList = {
                    navController.navigate(NavRoutes.UserList)
                },
                onNavigateToCounter = {
                    navController.navigate(NavRoutes.Counter)
                },
                onNavigateToLogin = {
                    navController.navigate(NavRoutes.Login) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }

        // Dynamic Resume Screen
        composable<NavRoutes.DynamicResume> {
            DynamicResumeScreen(
                viewModel = viewModel,
                onDeleted = {
                    navController.navigate(NavRoutes.Login) {
                        popUpTo(0) { inclusive = true }
                    }
                },
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        // User List Screen
        composable<NavRoutes.UserList> {
            UserListScreen(
                viewModel = viewModel,
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        // Counter Screen
        composable<NavRoutes.Counter> {
            CounterScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
